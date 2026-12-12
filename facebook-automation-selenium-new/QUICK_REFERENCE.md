# Quick Reference - Test Cases & Execution

## Test Cases Summary

### FacebookLoginTests.java (3 Test Cases)

| Test Case | Method | Purpose | Input | Expected |
|-----------|--------|---------|-------|----------|
| **TC01** | `testTC01_LoginWithValidCredentials()` | Verify login with valid credentials | Email: `<login.email>` Password: `<login.password>` | Login successful, title contains "Facebook" |
| **TC02** | `testTC02_LoginWithInvalidCredentials()` | Verify error with invalid credentials | Email: `<invalidLogin.email>` Password: `<invalidLogin.password>` | Error message displayed, text contains "password" |
| **TC03** | `testTC03_LoginWithEmptyFields()` | Verify validation with empty fields | Email: empty Password: empty | Validation error or login failure |

### FacebookSignupTests.java (2+ Test Cases)

| Test Case | Method | Purpose | Key Features |
|-----------|--------|---------|--------------|
| **Signup** | `testCreateAccountButton()` | Find & click "Create Account" button | XPath text matching, JavaScript click, form verification |
| **Form Fields** | `testSignupFormFields()` | Discover signup form input fields | 7-level selector fallback, dynamic ID handling, JavaScript DOM query |

---

## Run Test Commands (Quick Copy-Paste)

Run Maven from the project root. Tests that enter credentials read
`facebook-credentials.properties` from that directory. On a fresh checkout, create this file with these keys and fill in your local test values.
Use deliberately invalid values for the negative login test.

```properties
login.email=
login.password=
invalidLogin.email=
invalidLogin.password=
signup.email=
signup.password=
```

### Build Project
```bash
mvn clean install
```

### Run All Tests
```bash
mvn test -DsuiteXmlFile=testing.xml
```

### Run Only Login Tests (TC01, TC02, TC03)
```bash
mvn test -Dtest=FacebookLoginTests
```

### Run Only TC01
```bash
mvn test -Dtest=FacebookLoginTests#testTC01_LoginWithValidCredentials
```

### Run with Debug Output
```bash
mvn test -DsuiteXmlFile=testing.xml -X
```

### View Test Results
```bash
cat target/surefire-reports/TEST-TestSuite.txt
```

### Generate Allure Report (Interactive)
```bash
allure serve target/allure-results/
```

### Generate Static Allure Report
```bash
allure generate target/allure-results/ -o target/allure-report-static/
```

---

## Critical Element Selectors

### Login Page
**Email Field**: `By.name("email")` ✓ Works  
**Password Field**: `By.name("pass")` ✓ Works  
**Login Button**: Multiple selectors (6 fallbacks):
1. `//button[@name='login']` 
2. `//button[contains(text(), 'Log in')]` ← Usually works
3. `//button[contains(., 'Log in')]`
4. `//button[@type='submit']`
5. `//*[@id='loginbutton']`
6. `//form//button` ← Last resort

### Signup Form
**Create Account Link**: `//a[contains(text(), 'Create new account')]` ✓ Works  
**First Name Field**: Multiple selectors (7 options):
1. `By.name("firstname")`
2. `By.name("first_name")`
3. `By.name("firstName")`
4. `By.name("first")`
5. `//input[contains(@placeholder, 'First')]`
6. `//input[contains(@aria-label, 'First')]`
7. JavaScript DOM query: `document.querySelectorAll('input[type="text"]')[0]`

---

## Wait Strategy
```
Page Load → Implicit Wait (10s) → Explicit Wait (20s) → 
Document Ready Check → Thread Delay (2-3s)
```

---

## Test Output Indicators

### ✓ Success Indicators
```
Step 1: Facebook website opened - Title: Facebook – log in or sign up
Step 2: Valid email entered
Step 3: Valid password entered
Step 4: Login button clicked
Found login button with selector: //button[contains(text(), 'Log in')]
```

### ✗ Failure Indicators
```
TimeoutException: Timed out after 20 seconds waiting for
NoSuchElementException: Unable to locate element: {"method":"xpath"
Available input fields: 4
```

---

## File Locations

| File | Purpose | TestNG Class |
|------|---------|-------------|
| `src/test/java/FacebookLoginTests.java` | TC01, TC02, TC03 tests | `FacebookLoginTests` |
| `src/test/java/FacebookSignupTests.java` | Signup form tests | `FacebookSignupTests` |
| `pom.xml` | Build configuration | (Maven) |
| `testing.xml` | Test suite configuration | (TestNG) |
| `target/allure-results/` | Test result artifacts | (Generated) |
| `target/surefire-reports/` | Surefire reports | (Generated) |

---

## Key Properties

| Property | Value |
|----------|-------|
| **Implicit Wait** | 10 seconds |
| **Explicit Wait** | 20 seconds |
| **Browser** | Google Chrome |
| **Test Framework** | TestNG 7.10.2 |
| **Reporting** | Allure 2.29.1 |
| **Language** | Java (Java 17+) |
| **Build Tool** | Maven 3.x |

---

## Allure Report Navigation

After running:
```bash
allure serve target/allure-results/
```

Browse to: `http://localhost:4200`

**Dashboard Sections**:
- **Overview**: Total tests, pass rate, execution time
- **Features**: "Facebook Login", "Signup Form"
- **Stories**: Individual test cases
- **Suites**: Test execution order
- **Timeline**: Execution duration per test
- **Categories**: By test severity (BLOCKER, CRITICAL)

---

## Troubleshooting Quick Fixes

| Problem | Solution |
|---------|----------|
| Tests timeout finding element | Add more Thread.sleep() or increase wait timeout |
| "Unable to locate element" error | Element selector failed all 6 fallbacks; check console log |
| Test passes but no Allure report | Run: `mvn clean test` (note: clean deletes old results) |
| Allure report won't open | Ensure Java path is set: `echo %JAVA_HOME%` |
| Browser not found | Run: `mvn test` once to download ChromeDriver via WebDriverManager |

---

## Verification Checklist

After implementation, verify:
- [ ] `pom.xml` has `allure-java-commons` dependency
- [ ] `testing.xml` includes both test classes
- [ ] `FacebookLoginTests.java` has @Feature, @Story, @Description, @Severity annotations
- [ ] `FacebookSignupTests.java` has element discovery logic
- [ ] All test methods are public with `@Test` annotation
- [ ] Setup/Teardown methods marked with `@BeforeMethod` and `@AfterMethod`
- [ ] Tests can be compiled: `mvn test-compile`
- [ ] Tests can run: `mvn test -DsuiteXmlFile=testing.xml`
- [ ] Allure report generates: `target/allure-results/*.json` exists

---
 
**Status**: Ready for Use  
**Download this file**: Available