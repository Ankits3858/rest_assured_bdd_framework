# CI/CD Integration Guide

## 🚀 GitHub Actions Integration

Create `.github/workflows/maven-test.yml`:

```yaml
name: API Test Automation

on:
  push:
    branches: [ main, develop ]
  pull_request:
    branches: [ main ]
  schedule:
    - cron: '0 0 * * *'  # Run daily at midnight

jobs:
  test:
    runs-on: ubuntu-latest
    
    strategy:
      matrix:
        environment: [staging, production]
    
    steps:
    - uses: actions/checkout@v3
    
    - name: Set up JDK 11
      uses: actions/setup-java@v3
      with:
        java-version: '11'
        distribution: 'temurin'
        cache: maven
    
    - name: Run Tests
      run: mvn clean test -Denvironment=${{ matrix.environment }}
      env:
        STAGING_API_KEY: ${{ secrets.STAGING_API_KEY }}
        PRODUCTION_API_KEY: ${{ secrets.PRODUCTION_API_KEY }}
    
    - name: Generate Allure Report
      if: always()
      run: mvn allure:report
    
    - name: Upload Test Reports
      if: always()
      uses: actions/upload-artifact@v3
      with:
        name: test-reports-${{ matrix.environment }}
        path: |
          test-output/reports/
          allure-report/
          logs/
    
    - name: Publish Test Results
      if: always()
      uses: EnricoMi/publish-unit-test-result-action@v2
      with:
        files: test-output/reports/*.xml
```

### Setting up GitHub Secrets

1. Go to Repository Settings → Secrets → Actions
2. Add the following secrets:
   - `STAGING_API_KEY`
   - `PRODUCTION_API_KEY`

## 🔧 Jenkins Integration

Create `Jenkinsfile`:

```groovy
pipeline {
    agent any
    
    tools {
        maven 'Maven 3.8'
        jdk 'JDK 11'
    }
    
    parameters {
        choice(name: 'ENVIRONMENT', choices: ['staging', 'production'], description: 'Select environment')
        choice(name: 'TEST_SUITE', choices: ['smoke', 'regression', 'all'], description: 'Select test suite')
    }
    
    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        
        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }
        
        stage('Run Tests') {
            steps {
                script {
                    def testRunner = params.TEST_SUITE == 'smoke' ? 'SmokeTestRunner' : 
                                    params.TEST_SUITE == 'regression' ? 'RegressionTestRunner' : 'TestRunner'
                    
                    sh """
                        mvn test -Dtest=${testRunner} \
                        -Denvironment=${params.ENVIRONMENT}
                    """
                }
            }
        }
        
        stage('Generate Reports') {
            steps {
                sh 'mvn allure:report'
            }
        }
    }
    
    post {
        always {
            // Publish TestNG Results
            publishHTML([
                allowMissing: false,
                alwaysLinkToLastBuild: true,
                keepAll: true,
                reportDir: 'test-output/reports',
                reportFiles: 'ExtentReport.html',
                reportName: 'Extent Report'
            ])
            
            // Publish Allure Report
            allure([
                includeProperties: false,
                jdk: '',
                properties: [],
                reportBuildPolicy: 'ALWAYS',
                results: [[path: 'allure-results']]
            ])
            
            // Archive artifacts
            archiveArtifacts artifacts: 'test-output/**/*', allowEmptyArchive: true
            archiveArtifacts artifacts: 'logs/**/*', allowEmptyArchive: true
        }
        
        success {
            emailext(
                subject: "✅ API Tests Passed - ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                body: "All tests passed successfully!",
                to: "ankit.a0523114022@gmail.com"
            )
        }
        
        failure {
            emailext(
                subject: "❌ API Tests Failed - ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                body: "Some tests failed. Please check the report.",
                to: "ankit.a0523114022@gmail.com"
            )
        }
    }
}
```

### Jenkins Configuration

1. Install required plugins:
   - Maven Integration
   - Allure Jenkins Plugin
   - HTML Publisher
   - Email Extension Plugin

2. Configure Jenkins:
   - Manage Jenkins → Global Tool Configuration
   - Add Maven 3.8+ installation
   - Add JDK 11 installation

3. Create Jenkins Job:
   - New Item → Pipeline
   - Configure SCM with your Git repository
   - Set Pipeline script from SCM

## 🐳 Docker Integration

Create `Dockerfile`:

```dockerfile
FROM maven:3.8-openjdk-11-slim

# Set working directory
WORKDIR /app

# Copy project files
COPY pom.xml .
COPY src ./src

# Download dependencies
RUN mvn dependency:go-offline

# Run tests
CMD ["mvn", "clean", "test"]
```

Create `docker-compose.yml`:

```yaml
version: '3.8'

services:
  api-tests:
    build: .
    environment:
      - ENVIRONMENT=staging
      - STAGING_API_KEY=${STAGING_API_KEY}
    volumes:
      - ./test-output:/app/test-output
      - ./logs:/app/logs
    networks:
      - test-network

networks:
  test-network:
    driver: bridge
```

Run with Docker:

```bash
# Build image
docker build -t api-bdd-framework .

# Run tests
docker run -e ENVIRONMENT=staging api-bdd-framework

# With docker-compose
docker-compose up
```

## 📊 Azure DevOps Integration

Create `azure-pipelines.yml`:

```yaml
trigger:
  - main
  - develop

pool:
  vmImage: 'ubuntu-latest'

variables:
  - name: mavenVersion
    value: '3.8.6'
  - name: jdkVersion
    value: '11'

stages:
  - stage: Test
    displayName: 'Run API Tests'
    jobs:
      - job: SmokeTests
        displayName: 'Smoke Test Suite'
        steps:
          - task: Maven@3
            inputs:
              mavenPomFile: 'pom.xml'
              goals: 'clean test'
              options: '-Dtest=SmokeTestRunner -Denvironment=staging'
              publishJUnitResults: true
              testResultsFiles: '**/TEST-*.xml'
              javaHomeOption: 'JDKVersion'
              jdkVersionOption: $(jdkVersion)
              mavenVersionOption: 'Default'
          
          - task: PublishTestResults@2
            inputs:
              testResultsFormat: 'JUnit'
              testResultsFiles: '**/TEST-*.xml'
              failTaskOnFailedTests: true
          
          - task: PublishHtmlReport@1
            inputs:
              reportDir: 'test-output/reports/ExtentReport.html'
              tabName: 'Test Report'

      - job: RegressionTests
        displayName: 'Regression Test Suite'
        dependsOn: SmokeTests
        steps:
          - task: Maven@3
            inputs:
              mavenPomFile: 'pom.xml'
              goals: 'clean test'
              options: '-Dtest=RegressionTestRunner -Denvironment=staging'
              publishJUnitResults: true
```

## 🔔 Slack Notification Integration

Add to `pom.xml`:

```xml
<dependency>
    <groupId>com.slack.api</groupId>
    <artifactId>slack-api-client</artifactId>
    <version>1.29.2</version>
</dependency>
```

Create `SlackNotifier.java`:

```java
package com.apitest.utils;

import com.slack.api.Slack;
import com.slack.api.methods.response.chat.ChatPostMessageResponse;

public class SlackNotifier {
    private static final String SLACK_TOKEN = System.getenv("SLACK_TOKEN");
    private static final String CHANNEL = "#test-automation";
    
    public static void sendTestResults(int passed, int failed, int total) {
        try {
            Slack slack = Slack.getInstance();
            String message = String.format(
                "🚀 *API Test Results*\n" +
                "Total: %d | ✅ Passed: %d | ❌ Failed: %d",
                total, passed, failed
            );
            
            ChatPostMessageResponse response = slack.methods(SLACK_TOKEN)
                .chatPostMessage(req -> req
                    .channel(CHANNEL)
                    .text(message)
                );
                
            if (response.isOk()) {
                System.out.println("Slack notification sent successfully");
            }
        } catch (Exception e) {
            System.err.println("Failed to send Slack notification: " + e.getMessage());
        }
    }
}
```

## 📈 Monitoring & Dashboards

### Grafana Integration

Create dashboard to monitor:
- Test execution trends
- Pass/Fail rates
- Response times
- API availability

### SonarQube Integration

Add to `pom.xml`:

```xml
<plugin>
    <groupId>org.sonarsource.scanner.maven</groupId>
    <artifactId>sonar-maven-plugin</artifactId>
    <version>3.9.1.2184</version>
</plugin>
```

Run analysis:

```bash
mvn clean verify sonar:sonar \
  -Dsonar.projectKey=api-bdd-framework \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.login=your_token
```

## 🎯 Best Practices

1. **Run smoke tests on every commit**
2. **Run full regression suite nightly**
3. **Use environment-specific configurations**
4. **Store secrets securely (never in code)**
5. **Archive test reports as artifacts**
6. **Send notifications on test failures**
7. **Monitor test execution trends**
8. **Keep CI pipeline fast (<10 minutes)**

## 📝 Environment Variables

Set these in your CI/CD platform:

```bash
ENVIRONMENT=staging
STAGING_API_KEY=your_key
PRODUCTION_API_KEY=your_key
SLACK_TOKEN=your_token
```

## 🔍 Troubleshooting CI/CD

### Tests fail in CI but pass locally
- Check environment variables
- Verify API key permissions
- Check network connectivity
- Review CI logs for errors

### Reports not generating
- Ensure output directories exist
- Check file permissions
- Verify Maven plugins are configured
- Check disk space

### Slow pipeline execution
- Use Maven dependency caching
- Run tests in parallel
- Optimize test data
- Use Docker layer caching

---

**Author:** Ankit Kumar  
**Contact:** ankit.a0523114022@gmail.com  
**LinkedIn:** [linkedin.com/in/ankit-kumar-58673221b](https://www.linkedin.com/in/ankit-kumar-58673221b/)
