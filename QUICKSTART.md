# Quick Start Guide - Content Generation API BDD Framework

## 🎯 Quick Setup (5 Minutes)

### Step 1: Prerequisites Check
```bash
# Check Java version (should be 11+)
java -version

# Check Maven version (should be 3.8+)
mvn -version
```

### Step 2: Clone and Setup
```bash
# Clone the repository
git clone https://github.com/Ankits3858/api-bdd-framework.git
cd api-bdd-framework

# Install dependencies
mvn clean install -DskipTests
```

### Step 3: Configure API Key
Open `src/test/resources/config.properties` and update:
```properties
staging.api.key=YOUR_API_KEY_HERE
```

### Step 4: Run Your First Test
```bash
# Run smoke tests
mvn clean test -Dtest=SmokeTestRunner
```

## 🎨 View Reports

### Extent Report
Open: `test-output/reports/ExtentReport.html` in your browser

### Logs
Check: `logs/test-execution.log`

## 📝 Running Different Test Suites

```bash
# All tests
mvn clean test

# Smoke tests only
mvn clean test -Dcucumber.filter.tags="@smoke"

# YouTube tests only
mvn clean test -Dcucumber.filter.tags="@youtube"

# Specific environment
mvn clean test -Denvironment=production
```

## 🔧 IDE Setup

### IntelliJ IDEA
1. Open project: `File > Open > Select pom.xml`
2. Enable Maven auto-import
3. Install Cucumber plugin: `Settings > Plugins > Cucumber for Java`
4. Run tests from IDE or terminal

### Eclipse
1. Import as Maven project: `File > Import > Maven > Existing Maven Projects`
2. Install Cucumber plugin from Eclipse Marketplace
3. Right-click on TestRunner.java > Run As > TestNG Test

### VS Code
1. Install extensions:
   - Extension Pack for Java
   - Cucumber (Gherkin) Full Support
   - TestNG
2. Open folder in VS Code
3. Run tests from terminal

## 📚 Framework Structure Quick Reference

```
Key Directories:
├── src/test/java/com/apitest/
│   ├── config/           → Environment configuration
│   ├── models/           → Request/Response POJOs
│   ├── stepdefinitions/  → Cucumber step implementations
│   ├── utils/            → Reusable utilities
│   ├── runners/          → TestNG runners
│   ├── listeners/        → Test execution listeners
│   └── hooks/            → Cucumber hooks
└── src/test/resources/
    ├── features/         → BDD feature files
    └── config.properties → Configuration file
```

## 🚀 Next Steps

1. ✅ Explore feature files in `src/test/resources/features/`
2. ✅ Check step definitions in `src/test/java/com/apitest/stepdefinitions/`
3. ✅ Review utility classes in `src/test/java/com/apitest/utils/`
4. ✅ Customize `config.properties` for your environment
5. ✅ Run tests and review reports

## 💡 Common Issues & Solutions

### Issue: Java version mismatch
**Solution:** Update `pom.xml` maven.compiler.source and target to your Java version

### Issue: Dependencies not downloading
**Solution:** 
```bash
mvn clean install -U
```

### Issue: Tests not found
**Solution:** Rebuild project
```bash
mvn clean compile test-compile
```

## 📞 Need Help?

Contact: **Ankit Kumar**
- Email: ankit.a0523114022@gmail.com
- LinkedIn: [linkedin.com/in/ankit-kumar-58673221b](https://www.linkedin.com/in/ankit-kumar-58673221b/)
