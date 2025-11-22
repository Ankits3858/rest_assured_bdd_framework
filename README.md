# 🚀 Content Generation API BDD Test Automation Framework

[![Java](https://img.shields.io/badge/Java-11-orange.svg)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.8+-blue.svg)](https://maven.apache.org/)
[![Rest Assured](https://img.shields.io/badge/Rest%20Assured-5.4.0-green.svg)](https://rest-assured.io/)
[![Cucumber](https://img.shields.io/badge/Cucumber-7.15.0-brightgreen.svg)](https://cucumber.io/)
[![TestNG](https://img.shields.io/badge/TestNG-7.9.0-red.svg)](https://testng.org/)

A comprehensive **BDD (Behavior-Driven Development)** API test automation framework for content generation APIs using Rest Assured, Cucumber, and TestNG. This framework demonstrates professional test automation practices suitable for enterprise-level projects and interview demonstrations.

## 👨‍💻 Author

**Ankit Kumar**
- 📧 Email: ankit.a0523114022@gmail.com
- 💼 LinkedIn: [linkedin.com/in/ankit-kumar-58673221b](https://www.linkedin.com/in/ankit-kumar-58673221b/)
- 🔗 GitHub: [github.com/Ankits3858](https://github.com/Ankits3858)

## 📋 Table of Contents

- [About the Framework](#about-the-framework)
- [Key Features](#key-features)
- [Technology Stack](#technology-stack)
- [Project Architecture](#project-architecture)
- [Installation & Setup](#installation--setup)
- [Running Tests](#running-tests)
- [Test Reports](#test-reports)
- [Configuration](#configuration)
- [BDD Features](#bdd-features)
- [Framework Highlights](#framework-highlights)
- [Best Practices Implemented](#best-practices-implemented)

## 📖 About the Framework

This framework is designed to test REST API endpoints for various content generation services including:
- 📹 YouTube Content (Titles, Descriptions, Intros, Hooks)
- 📱 Social Media Content (LinkedIn, Instagram, Twitter, TikTok)
- 📧 Email Marketing (Subject Lines, Cold Emails)
- 🛒 E-commerce (Amazon Product Descriptions, Titles, Features)

## ✨ Key Features

- ✅ **BDD Approach** - Cucumber with Gherkin syntax for business-readable test scenarios
- ✅ **Rest Assured** - Powerful REST API testing library
- ✅ **TestNG Integration** - Advanced test execution and parallel testing support
- ✅ **Multi-Environment Support** - Dev, Staging, Production configurations
- ✅ **Page Object Model (POM)** - Clean architecture with reusable components
- ✅ **Comprehensive Reporting** - ExtentReports and Allure reports
- ✅ **Logging Framework** - Log4j2 for detailed execution logs
- ✅ **Data-Driven Testing** - Parameterized scenarios and examples
- ✅ **Retry Mechanism** - Automatic retry for flaky tests
- ✅ **CI/CD Ready** - Maven-based build for Jenkins/GitHub Actions integration

## 🛠️ Technology Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 11 | Programming Language |
| Maven | 3.8+ | Build & Dependency Management |
| Rest Assured | 5.4.0 | API Testing Framework |
| Cucumber | 7.15.0 | BDD Framework |
| TestNG | 7.9.0 | Test Execution Framework |
| Jackson | 2.16.1 | JSON Processing |
| ExtentReports | 5.1.1 | HTML Reporting |
| Allure | 2.25.0 | Advanced Reporting |
| Log4j2 | 2.22.1 | Logging Framework |
| Lombok | 1.18.30 | Code Generation |

## 🏗️ Project Architecture

```
api-bdd-framework/
│
├── src/test/java/com/apitest/
│   ├── config/                      # Configuration management
│   │   ├── ConfigReader.java       # Property file reader
│   │   └── Environment.java        # Environment enum
│   │
│   ├── models/                      # POJO classes
│   │   ├── request/                # Request models
│   │   │   ├── YouTubeTitlesRequest.java
│   │   │   ├── LinkedInPostRequest.java
│   │   │   ├── EmailSubjectLinesRequest.java
│   │   │   └── AmazonProductRequest.java
│   │   └── response/               # Response models
│   │       ├── ContentResponse.java
│   │       └── ErrorResponse.java
│   │
│   ├── stepdefinitions/            # Cucumber step definitions
│   │   ├── CommonStepDefinitions.java
│   │   ├── YouTubeStepDefinitions.java
│   │   ├── SocialMediaStepDefinitions.java
│   │   ├── EmailStepDefinitions.java
│   │   └── EcommerceStepDefinitions.java
│   │
│   ├── utils/                       # Utility classes
│   │   ├── RestAssuredUtil.java    # API request handler
│   │   ├── ResponseValidator.java  # Response validation utilities
│   │   └── JsonUtil.java           # JSON processing utilities
│   │
│   ├── runners/                     # TestNG runners
│   │   ├── TestRunner.java         # Main test runner
│   │   ├── SmokeTestRunner.java    # Smoke test suite
│   │   └── RegressionTestRunner.java # Regression suite
│   │
│   ├── listeners/                   # TestNG listeners
│   │   ├── TestListener.java       # Test execution listener
│   │   ├── RetryAnalyzer.java      # Retry failed tests
│   │   └── RetryListener.java      # Retry annotation transformer
│   │
│   └── hooks/                       # Cucumber hooks
│       └── Hooks.java              # Before/After hooks
│
├── src/test/resources/
│   ├── features/                    # Cucumber feature files
│   │   ├── YouTubeContent.feature
│   │   ├── SocialMediaContent.feature
│   │   ├── EmailContent.feature
│   │   └── EcommerceContent.feature
│   │
│   ├── config.properties           # Environment configuration
│   ├── extent.properties           # ExtentReports configuration
│   ├── extent-config.xml          # ExtentReports theme
│   └── log4j2.xml                 # Logging configuration
│
├── pom.xml                         # Maven dependencies
├── testng.xml                      # TestNG suite configuration
└── README.md                       # Project documentation
```

## 🚀 Installation & Setup

### Prerequisites

- **Java JDK 11** or higher
- **Maven 3.8+**
- **Git**
- IDE (IntelliJ IDEA / Eclipse / VS Code)

### Clone the Repository

```bash
git clone https://github.com/Ankits3858/api-bdd-framework.git
cd api-bdd-framework
```

### Install Dependencies

```bash
mvn clean install -DskipTests
```

### Configure API Keys

Edit `src/test/resources/config.properties`:

```properties
# Update with your API keys
staging.api.key=your_staging_api_key
production.api.key=your_production_api_key
```

## ▶️ Running Tests

### Run All Tests

```bash
mvn clean test
```

### Run Specific Test Suite

```bash
# Smoke Tests
mvn clean test -Dtest=SmokeTestRunner

# Regression Tests
mvn clean test -Dtest=RegressionTestRunner
```

### Run with Specific Environment

```bash
# Run in Staging
mvn clean test -Denvironment=staging

# Run in Production
mvn clean test -Denvironment=production
```

### Run Specific Tags

```bash
# Run YouTube tests only
mvn clean test -Dcucumber.filter.tags="@youtube"

# Run positive scenarios
mvn clean test -Dcucumber.filter.tags="@positive"

# Run smoke OR regression
mvn clean test -Dcucumber.filter.tags="@smoke or @regression"
```

### Run with TestNG XML

```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

## 📊 Test Reports

### ExtentReports (HTML)

After test execution, open:
```
test-output/reports/ExtentReport.html
```

**Features:**
- Interactive HTML dashboard
- Test execution summary
- Pass/Fail statistics
- Response time analysis
- Detailed logs

### Allure Reports

Generate and view Allure reports:

```bash
# Generate report
mvn allure:report

# Serve report
mvn allure:serve
```

### Logs

Detailed logs are available at:
```
logs/test-execution.log
```

## ⚙️ Configuration

### Environment Configuration

Edit `src/test/resources/config.properties`:

```properties
# Select environment: staging, production, dev
environment=staging

# API Endpoints
staging.base.url=https://staging-api.example.com
production.base.url=https://api.example.com

# Timeouts (in milliseconds)
request.timeout=120000
connection.timeout=60000

# Retry Configuration
retry.count=1
retry.on.failure=true
```

### TestNG Configuration

Edit `testng.xml` to customize:
- Test suites
- Parallel execution
- Thread count
- Groups/Tags
- Listeners

## 🎯 BDD Features

### Feature File Example

```gherkin
@youtube @smoke @regression
Feature: YouTube Content Generation APIs

  @positive
  Scenario: Successfully generate YouTube video titles
    Given I have a valid request for YouTube titles
      | video_description | How To Spend Every Night - Elon Musk |
      | search_term      | Elon Musk about sleep                 |
      | tone_of_voice    | excited                               |
    When I send a POST request to "/v2/business/content/youtube-titles"
    Then the response status code should be 200
    And the response should be an array
    And each item in the response should have a "text" field
```

### Data-Driven Testing

```gherkin
Scenario Outline: Generate content with different tones
  Given I have a request with tone "<tone>"
  When I send a POST request to the endpoint
  Then the response status code should be 200
  
  Examples:
    | tone         |
    | excited      |
    | professional |
    | witty        |
```

## 🌟 Framework Highlights

### 1. **Reusable Components**
- Generic `RestAssuredUtil` for all API operations
- Common step definitions for shared scenarios
- Configurable request specifications

### 2. **Robust Validation**
- Response status code validation
- JSON schema validation
- Response time validation
- Custom validators for business logic

### 3. **Smart Retry Mechanism**
- Automatic retry for flaky tests
- Configurable retry count
- Detailed retry logs

### 4. **Multi-Environment**
- Easy switching between environments
- Environment-specific configurations
- Parameterized execution

### 5. **Comprehensive Logging**
- Request/Response logging
- Execution flow tracking
- Error stack traces
- Performance metrics

## 💡 Best Practices Implemented

✅ **SOLID Principles** - Clean, maintainable code architecture  
✅ **DRY (Don't Repeat Yourself)** - Reusable components and utilities  
✅ **Separation of Concerns** - Clear separation between layers  
✅ **Design Patterns** - Builder, Singleton, Factory patterns  
✅ **Exception Handling** - Proper error handling and reporting  
✅ **Code Documentation** - Clear comments and JavaDoc  
✅ **Version Control** - Git-friendly structure  
✅ **CI/CD Ready** - Maven-based for easy integration  

## 🎓 Learning Resources

This framework demonstrates:
- REST API automation with Rest Assured
- BDD implementation with Cucumber
- Test framework design patterns
- Enterprise-level automation practices
- Report generation and analysis
- Maven project management

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## 📄 License

This project is open source and available for educational and professional purposes.

## 📞 Contact

For any queries or collaboration:

**Ankit Kumar**
- 📧 Email: ankit.a0523114022@gmail.com
- 💼 LinkedIn: [linkedin.com/in/ankit-kumar-58673221b](https://www.linkedin.com/in/ankit-kumar-58673221b/)
- 🔗 GitHub: [github.com/Ankits3858](https://github.com/Ankits3858)

---

⭐ **If you find this project helpful, please give it a star!** ⭐
