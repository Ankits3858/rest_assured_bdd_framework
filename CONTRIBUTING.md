# Contributing to Content Generation API BDD Framework

Thank you for considering contributing to this project! This document outlines the process and guidelines for contributing.

## 🤝 How to Contribute

### Reporting Bugs

If you find a bug, please create an issue with:
- Clear description of the bug
- Steps to reproduce
- Expected vs actual behavior
- Screenshots if applicable
- Environment details (OS, Java version, etc.)

### Suggesting Enhancements

We welcome enhancement suggestions! Please include:
- Clear description of the enhancement
- Use cases and benefits
- Potential implementation approach
- Any relevant examples

### Pull Requests

1. **Fork the Repository**
   ```bash
   git clone https://github.com/Ankits3858/api-bdd-framework.git
   cd api-bdd-framework
   ```

2. **Create a Feature Branch**
   ```bash
   git checkout -b feature/your-feature-name
   ```

3. **Make Your Changes**
   - Follow the existing code style
   - Add appropriate tests
   - Update documentation if needed

4. **Commit Your Changes**
   ```bash
   git add .
   git commit -m "Add: Brief description of your changes"
   ```

5. **Push to Your Fork**
   ```bash
   git push origin feature/your-feature-name
   ```

6. **Create a Pull Request**
   - Go to the original repository
   - Click "New Pull Request"
   - Select your branch
   - Fill in the PR template

## 📝 Coding Standards

### Java Code Style

- Use **4 spaces** for indentation
- Use **camelCase** for variable and method names
- Use **PascalCase** for class names
- Add **JavaDoc** comments for public methods
- Keep methods focused and small (< 20 lines)
- Follow **SOLID** principles

### Example:
```java
/**
 * Validates the API response status code
 * 
 * @param response The API response object
 * @param expectedStatusCode The expected HTTP status code
 */
public static void validateStatusCode(Response response, int expectedStatusCode) {
    int actualStatusCode = response.getStatusCode();
    logger.info("Validating status code. Expected: " + expectedStatusCode + 
                ", Actual: " + actualStatusCode);
    Assert.assertEquals(actualStatusCode, expectedStatusCode, 
            "Status code validation failed");
}
```

### Feature File Guidelines

- Use **Gherkin** best practices
- Keep scenarios focused and independent
- Use **Given-When-Then** structure
- Add appropriate **tags** (@smoke, @regression, etc.)
- Use **Scenario Outline** for data-driven tests

### Example:
```gherkin
@youtube @smoke @positive
Scenario: Successfully generate YouTube video titles
  Given I have a valid request for YouTube titles
    | video_description | Test Description |
    | search_term      | Test Search      |
    | tone_of_voice    | excited          |
  When I send a POST request to "/v2/business/content/youtube-titles"
  Then the response status code should be 200
  And the response should be an array
```

## 🧪 Testing Guidelines

### Before Submitting PR

1. **Run All Tests**
   ```bash
   mvn clean test
   ```

2. **Check Code Coverage**
   ```bash
   mvn clean verify
   ```

3. **Fix Any Failures**
   - Ensure all tests pass
   - Fix any linting errors
   - Update tests if needed

### Writing Tests

- **Test positive scenarios** - Happy path cases
- **Test negative scenarios** - Error handling
- **Test edge cases** - Boundary conditions
- **Add assertions** - Verify expected behavior
- **Use meaningful names** - Describe what is being tested

## 📚 Documentation

### Update Documentation When:
- Adding new features
- Changing existing functionality
- Adding new configuration options
- Modifying API endpoints
- Changing project structure

### Documentation Files:
- `README.md` - Main project documentation
- `QUICKSTART.md` - Quick setup guide
- `INTERVIEW_GUIDE.md` - Interview preparation
- `CI_CD_GUIDE.md` - CI/CD integration
- Code comments and JavaDoc

## 🏗️ Project Structure

### Adding New Components

#### New API Endpoint
1. Create feature file in `src/test/resources/features/`
2. Add request POJO in `src/test/java/com/apitest/models/request/`
3. Create step definitions in `src/test/java/com/apitest/stepdefinitions/`
4. Add test data in `src/test/resources/testdata/`

#### New Utility Class
1. Add class in `src/test/java/com/apitest/utils/`
2. Follow existing naming conventions
3. Add proper documentation
4. Include example usage in comments

## 🔍 Code Review Process

### What We Look For:
- ✅ Code follows project standards
- ✅ Tests are included and passing
- ✅ Documentation is updated
- ✅ No unnecessary dependencies
- ✅ Proper error handling
- ✅ Logging is appropriate
- ✅ Code is well-commented

### Review Timeline:
- Initial review within 2-3 days
- Feedback provided on areas to improve
- Final review after changes
- Merge when approved

## 🚀 Release Process

### Version Numbering
We follow [Semantic Versioning](https://semver.org/):
- **MAJOR.MINOR.PATCH**
- **MAJOR**: Breaking changes
- **MINOR**: New features (backward compatible)
- **PATCH**: Bug fixes

### Release Checklist:
- [ ] All tests passing
- [ ] Documentation updated
- [ ] CHANGELOG updated
- [ ] Version bumped in pom.xml
- [ ] Git tag created
- [ ] Release notes written

## 🎯 Areas for Contribution

### Current Needs:
1. **More Test Scenarios**
   - Additional API endpoints
   - Edge case testing
   - Performance testing

2. **Enhanced Reporting**
   - Custom report templates
   - Dashboard integrations
   - Metrics tracking

3. **Framework Enhancements**
   - Data providers
   - Test data management
   - Parallel execution optimization

4. **Documentation**
   - More examples
   - Video tutorials
   - Best practices guide

5. **CI/CD**
   - GitLab CI integration
   - Bitbucket Pipelines
   - Travis CI

## 💡 Getting Help

### Questions?
- Create a GitHub issue with the `question` label
- Email: ankit.a0523114022@gmail.com
- LinkedIn: [Ankit Kumar](https://www.linkedin.com/in/ankit-kumar-58673221b/)

### Resources:
- [Rest Assured Documentation](https://rest-assured.io/)
- [Cucumber Documentation](https://cucumber.io/docs/cucumber/)
- [TestNG Documentation](https://testng.org/doc/)
- [Maven Guide](https://maven.apache.org/guides/)

## 📜 Code of Conduct

### Our Pledge
We are committed to providing a welcoming and inspiring community for all. Please be respectful and professional in all interactions.

### Expected Behavior:
- ✅ Be respectful and inclusive
- ✅ Provide constructive feedback
- ✅ Accept criticism gracefully
- ✅ Focus on what's best for the community

### Unacceptable Behavior:
- ❌ Harassment or discrimination
- ❌ Trolling or insulting comments
- ❌ Personal attacks
- ❌ Unprofessional conduct

## 🏆 Recognition

Contributors will be:
- Added to CONTRIBUTORS.md
- Mentioned in release notes
- Credited in documentation
- Given appropriate recognition

## 📊 Contribution Workflow

```
1. Fork Repository
   ↓
2. Create Feature Branch
   ↓
3. Make Changes
   ↓
4. Write/Update Tests
   ↓
5. Update Documentation
   ↓
6. Commit Changes
   ↓
7. Push to Fork
   ↓
8. Create Pull Request
   ↓
9. Code Review
   ↓
10. Merge to Main
```

## 📝 Commit Message Guidelines

### Format:
```
Type: Brief description

Detailed explanation (if needed)

Fixes #issue_number
```

### Types:
- **Add**: New feature or test
- **Fix**: Bug fix
- **Update**: Update existing feature
- **Refactor**: Code refactoring
- **Docs**: Documentation changes
- **Test**: Test-related changes
- **Build**: Build system changes

### Examples:
```bash
Add: YouTube shorts API test scenarios

Fix: Response validation for null values

Update: README with new installation steps

Refactor: RestAssuredUtil for better reusability
```

## 🎓 Learning Resources

### For New Contributors:
1. [Java Tutorial](https://docs.oracle.com/javase/tutorial/)
2. [REST API Testing Guide](https://www.guru99.com/testing-rest-api-manually.html)
3. [BDD with Cucumber](https://cucumber.io/docs/bdd/)
4. [Maven in 5 Minutes](https://maven.apache.org/guides/getting-started/maven-in-five-minutes.html)

## 🙏 Thank You!

Every contribution, no matter how small, is valuable and appreciated. Thank you for helping improve this project!

---

**Maintainer:** Ankit Kumar  
**Email:** ankit.a0523114022@gmail.com  
**LinkedIn:** [linkedin.com/in/ankit-kumar-58673221b](https://www.linkedin.com/in/ankit-kumar-58673221b/)  
**GitHub:** [github.com/Ankits3858](https://github.com/Ankits3858)
