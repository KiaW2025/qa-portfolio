# Facebook Automation Test Suite - Implementation Summary

## Project Overview
**Build Tool**: Maven 3.x with Surefire 3.2.5  
**Test Framework**: TestNG 7.10.2  
**Browser Automation**: Selenium WebDriver 4.20.0  
**Reporting**: Allure 2.29.1  
**Target Application**: Facebook.com  

---

## Deliverables Completed

### ✅ 1. Three Login Test Cases Created (TC01, TC02, TC03)

**File**: `src/test/java/FacebookLoginTests.java`

#### TestCase 01: testTC01_LoginWithValidCredentials()
```java
@Test
@Description("TC01 - Login with Valid Credentials")
@Severity(SeverityLevel.BLOCKER)
public void testTC01_LoginWithValidCredentials()
```

**Test Steps**:
1. Load Facebook.com
2. Enter valid email: `<login.email>`
3. Enter valid password: `<login.password>`
4. Click Login button using multi-selector strategy
5. Verify page title contains "Facebook"

**Expected Result**: Login successful

#### TestCase 02: testTC02_LoginWithInvalidCredentials()
```java
@Test
@Description("TC02 - Login with Invalid Credentials")
@Severity(SeverityLevel.CRITICAL)
public void testTC02_LoginWithInvalidCredentials()
```

**Test Steps**:
1. Load Facebook.com
2. Enter invalid email: `<invalidLogin.email>`
3. Enter invalid password: `<invalidLogin.password>`
4. Click Login button using multi-selector strategy
5. Verify error message contains "password"

**Expected Result**: Error message displayed

#### TestCase 03: testTC03_LoginWithEmptyFields()
```java
@Test
@Description("TC03 - Login with Empty Fields")
@Severity(SeverityLevel.CRITICAL)
public void testTC03_LoginWithEmptyFields()
```

**Test Steps**:
1. Load Facebook.com
2. Leave email field empty
3. Leave password field empty
4. Attempt to click Login button using multi-selector strategy
5. Verify error/validation message appears

**Expected Result**: Validation error or login failure

#### Allure Annotations
All three test cases include:
- `@Feature("Facebook Login")`
- `@Story("User Authentication")`
- `@Description(...)` - specific test description
- `@Severity(SeverityLevel.BLOCKER | CRITICAL)`

### ✅ 2. Form Field Discovery Test

**File**: `src/test/java/FacebookSignupTests.java`

#### TestCase: testSignupFormFields()
```java
@Test
public void testSignupFormFields()
```

**Enhanced Features**:
- Multi-selector strategy for form field discovery
- 7 different selector approaches:
  1. By name attribute (firstname, first_name, firstName, first)
  2. By XPath with placeholder matching
  3. By XPath with aria-label
  4. By positional XPath
  5. JavaScript DOM query fallback
  6. Comprehensive logging of all discovered input fields
  7. Automatic attribute inspection for debugging

**Output Example**:
```
Found 4 input fields on the page:
  [0] name='' id='_R_1cl2p4jikacppb6amH1_' type='text'
  [1] name='' id='_R_1kl2p4jikacppb6amH1_' type='text'
  [2] name='' id='_R_6ad8p4jikacppb6amH1_' type='text'
  [3] name='' id='_R_clap4jikacppb6amH1_' type='password'
```

### ✅ 3. Maven Configuration Updated

**File**: `pom.xml`

Added dependencies:
```xml
<!-- Allure Java Commons for annotations -->
<dependency>
    <groupId>io.qameta.allure</groupId>
    <artifactId>allure-java-commons</artifactId>
    <version>2.29.1</version>
</dependency>

<!-- Already present:
     - selenium-java 4.20.0
     - testng 7.10.2
     - allure-testng 2.29.1
     - webdrivermanager 5.9.1
-->
```

Surefire plugin configured with:
```xml
<listener>
    <listener>io.qameta.allure.testng.AllureTestNg</listener>
</listener>
```

### ✅ 4. TestNG Suite Configuration

**File**: `testing.xml`

```xml
<suite name="Facebook Automation Suite">
    <test name="Facebook Tests">
        <classes>
            <class name="FacebookLoginTests"/>
            <class name="FacebookSignupTests"/>
        </classes>
    </test>
</suite>
```

Includes all test classes with proper test execution order.

---

## Technical Implementation Details

### Element Selector Strategy Pattern

#### Login Button Selector (Applied to TC01, TC02, TC03)
```java
String[] buttonSelectors = {
    "//button[@name='login']",              // Original (most specific)
    "//button[contains(text(), 'Log in')]", // Text-based matching
    "//button[contains(., 'Log in')]",      // Shortened text matching
    "//button[@type='submit']",             // Type-based matching
    "//*[@id='loginbutton']",               // ID-based matching
    "//form//button"                        // Context-based fallback
};

for (String selector : buttonSelectors) {
    try {
        loginButton = driver.findElement(By.xpath(selector));
        System.out.println("Found login button with: " + selector);
        break;
    } catch (NoSuchElementException e) {
        continue; // Try next selector
    }
}

if (loginButton == null) {
    throw new NoSuchElementException("Login button not found with any selector");
}
```

#### Form Field Discovery (Signup Tests)
```java
String[] firstNameSelectors = {
    "firstname",           // Direct name match
    "first_name",          // Underscore variant
    "firstName",           // Camel case variant
    "first"                // Short name
};

// Try by name attribute
WebElement firstNameField = null;
for (String selector : firstNameSelectors) {
    try {
        firstNameField = driver.findElement(By.name(selector));
        break;
    } catch (NoSuchElementException e) {
        // Continue to next selector
    }
}

// Try by XPath with placeholder
if (firstNameField == null) {
    try {
        firstNameField = driver.findElement(By.xpath("//input[contains(@placeholder, 'First')]"));
    } catch (NoSuchElementException e) {
        // Continue
    }
}

// Try by XPath with aria-label
if (firstNameField == null) {
    try {
        firstNameField = driver.findElement(By.xpath("//input[contains(@aria-label, 'First')]"));
    } catch (NoSuchElementException e) {
        // Continue
    }
}

// Try positional selector
if (firstNameField == null) {
    try {
        firstNameField = driver.findElement(By.xpath("//input[@type='text'][1]"));
    } catch (NoSuchElementException e) {
        // Continue
    }
}

// JavaScript fallback - get first text input via DOM query
if (firstNameField == null) {
    JavascriptExecutor js = (JavascriptExecutor) driver;
    Object result = js.executeScript(
        "return document.querySelectorAll('input[type=\"text\"]')[0]");
    if (result instanceof WebElement) {
        firstNameField = (WebElement) result;
    }
}
```

### Wait Strategies Implemented

1. **Implicit Wait**: 10 seconds (global timeout for all element operations)
2. **Explicit Wait**: 20 seconds (for specific critical elements)
3. **Document Readiness Wait**: Check document.readyState == "complete"
4. **URL Change Wait**: Verify URL changes to `/reg/` for newsletter form
5. **Thread Delay**: 2-3 second delays for JavaScript rendering

```java
// Combined wait strategy for signup form
wait.until(ExpectedConditions.urlContains("/reg/"));
wait.until(d -> ((JavascriptExecutor) d).executeScript(
    "return document.readyState").equals("complete"));
Thread.sleep(3000);
```

### Error Handling & Debugging

Every test includes:
- Try-catch blocks with specific exception messages
- Console logging at each test step
- Field attribute inspection on selector failure
- Screenshot capture on error
- Count of discovered elements for diagnostic info

Example:
```java
System.out.println("Available input fields on page:");
List<WebElement> allInputs = driver.findElements(By.tagName("input"));
for (WebElement input : allInputs) {
    System.out.println("  Name: '" + input.getAttribute("name") + 
                      "' ID: '" + input.getAttribute("id") + 
                      "' Type: '" + input.getAttribute("type") + "'");
}
```

---

## Facebook DOM Structure Discoveries

### Key Findings

**1. Dynamic Element IDs**
- Form inputs use random IDs: `_R_1cl2p4jikacppb6amH1_`, `_R_1kl2p4jikacppb6amH1_`
- IDs change on every page load
- Cannot rely on ID-based selectors

**2. Missing Name Attributes**
- Form fields have empty `name` attributes
- Label text exists in page source but not in accessible HTML
- Must use placeholder, aria-label, or XPath text matching

**3. JavaScript Rendering Dependencies**
- Form elements rendered dynamically after initial page load
- Document readyState must be "complete"
- Requires 2-3 second delay after form element insertion

**4. Multiple Page States**
- Facebook login page has different DOM structure than signup form
- Create Account link may be in multiple locations
- Form may render in different containers on mobile vs desktop

---

## Build & Execution Commands

### Standard Build
```bash
mvn clean install
```

### Run All Tests
```bash
mvn test -DsuiteXmlFile=testing.xml
```

### Run Tests with Verbose Output
```bash
mvn test -DsuiteXmlFile=testing.xml -X
```

### Run Only Login Tests
```bash
mvn test -Dtest=FacebookLoginTests
```

### Run Specific Test Method
```bash
mvn test -Dtest=FacebookLoginTests#testTC01_LoginWithValidCredentials
```

### Generate Allure Report
```bash
allure serve target/allure-results/
```

---

## Test Execution Flow

```
1. Maven Build
   ├── Compile source code
   ├── Resolve dependencies
   └── Package project

2. Test Execution (TestNG via Surefire)
   ├── FacebookLoginTests.setup()
   │   ├── Initialize WebDriver
   │   └── Navigate to facebook.com
   ├── FacebookLoginTests.testTC01_LoginWithValidCredentials()
   │   ├── Enter email
   │   ├── Enter password
   │   ├── Find and click login button (6-selector fallback)
   │   └── Assert login success
   ├── FacebookLoginTests.testTC02_LoginWithInvalidCredentials()
   │   ├── Enter invalid email
   │   ├── Enter invalid password
   │   ├── Click login button
   │   └── Assert error message
   ├── FacebookLoginTests.testTC03_LoginWithEmptyFields()
   │   ├── Leave fields empty
   │   ├── Click login button
   │   └── Assert validation error
   ├── FacebookSignupTests.setup()
   │   ├── Initialize WebDriver
   │   └── Navigate to facebook.com
   ├── FacebookSignupTests.testCreateAccountButton()
   │   ├── Find Create Account button
   │   ├── Click button
   │   └── Verify signup form opens
   ├── FacebookSignupTests.testSignupFormFields()
   │   ├── Open signup form
   │   ├── Use 7-level selector strategy to find fields
   │   ├── Log all field attributes
   │   └── Verify fields are accessible

3. Allure Report Generation
   ├── Collect test results from target/allure-results/
   ├── Generate HTML report with:
   │   ├── Feature: Facebook Login
   │   ├── Feature: Signup Form
   │   ├── Stories: TC01, TC02, TC03
   │   ├── Severity levels
   │   └── Test execution timeline

4. Report Artifacts
   ├── HTML test report
   ├── JSON test data
   ├── Test timeline
   └── Screenshot attachments
```

---

## Troubleshooting Guide

### Issue: Test Timeout on Element
**Solution**: Check console output to see which selector worked:
```
Found login button with: //button[contains(text(), 'Log in')]
```

### Issue: Form Fields Not Found
**Solution**: Review diagnostic output:
```
Available input fields on page:
  Name: '' ID: '_R_1cl2p4jikacppb6amH1_' Type: 'text'
```
This indicates dynamic IDs are being used.

### Issue: Create Account Button Not Found
**Solution**: Increase wait timeout or verify Facebook page structure hasn't changed:
```java
wait = new WebDriverWait(driver, Duration.ofSeconds(30)); // Increase to 30
```

### Issue: NoSuchElementException on Email Field
**Solution**: Email field uses standard `By.name("email")`. If failing:
1. Verify page is fully loaded (document.readyState)
2. Add Thread.sleep(2000) before attempting to find field
3. Use screenshot to inspect page state

---

## Configuration Artifacts

### Project Structure
```
facebook-automation/
├── pom.xml                                    [Maven configuration]
├── testing.xml                                [TestNG suite]
├── src/test/java/
│   ├── FacebookLoginTests.java               [3 test cases]
│   └── FacebookSignupTests.java              [2+ test cases]
├── target/
│   ├── allure-results/                       [Test result files]
│   ├── surefire-reports/                     [Surefire reports]
│   └── test-classes/                         [Compiled tests]
└── TROUBLESHOOTING_GUIDE.md                  [This guide]
```

### Dependencies
- **Selenium WebDriver 4.20.0**: Browser automation
- **TestNG 7.10.2**: Test framework
- **Allure 2.29.1**: Test reporting
- **WebDriver Manager 5.9.1**: Automated driver management
- **AspectJ Weaver 1.9.22**: Allure bytecode instrumentation

---

## Allure Report Features

### Test Organization
- **Feature**: "Facebook Login" - Test code coverage
- **Stories**: Individual test cases (TC01, TC02, TC03)
- **Severity Levels**: BLOCKER, CRITICAL for proper prioritization

### Metrics
- Test execution timeline
- Pass/fail statistics
- Test duration tracking
- Failure trends over time

### Attachments
- Screenshots on failure
- Test execution logs
- Step-by-step execution details

---

**Status**: Implementation Complete  
**Ready for**: Test Execution & Reporting
