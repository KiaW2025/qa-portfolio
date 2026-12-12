# QA Portfolio

This portfolio brings together nine hands-on software quality assurance assignments. They show how I approach browser compatibility, web and mobile UI automation, API validation, performance testing, and static code analysis. The portfolio also includes a sample manual test suite.

Each assignment is a standalone project with its own setup and entry point. Open a project below for its source files, coverage details, and available run instructions.

| Assignment | What it demonstrates |
| --- | --- |
| [Cross-browser testing with BrowserStack](cross-browser-test-new/README.md) | Uses Selenium WebDriver and TestNG to check that the MySLT **Sign In** button is visible and enabled in Chrome, Edge, and Firefox on Windows 11 through BrowserStack Automate. |
| [Behavior-driven testing with Cucumber](cucumber-slt-tests-new/README.md) | Uses Gherkin scenarios and Selenium step definitions to cover MySLT sign-in, billing, broadband, complaints, mobile, PEO TV, promotions, and voice services. |
| [Facebook automation with Selenium and Allure](facebook-automation-selenium-new/TEST_CASES_SUMMARY.md) | Automates Facebook sign-in with valid, invalid, and empty inputs using Selenium and TestNG, with Allure reporting for the login scenarios. The project also includes signup form checks. |
| [Performance testing with Apache JMeter](jmeter%20testing/README.md) | Contains two HTTP test plans that use thread groups to model traffic and extract values from login responses for follow-up requests. |
| [Android mobile testing with Appium](my-appium-project-new/README.md) | Uses Appium, UiAutomator2, and WebdriverIO to automate MySLT Android flows such as registration, sign-in, billing, and complaints, with screenshots from selected scenarios. |
| [Web automation with Playwright](playwright-slt-automation-new/README.md) | Uses Playwright for Java and the Page Object Model for Chromium smoke tests covering MySLT sign-in and service-page navigation, with screenshots of the pages visited. |
| [API testing with Postman](postman-api-testing-new/postman-crud/README.md) | Includes a Spring Boot user API backed by an in-memory H2 database. Demonstrates how to test create, read, update, and delete operations in Postman and verify HTTP responses and follow-up reads. |
| [API automation with REST Assured](rest-assured-project-new/README.md) | Uses REST Assured and TestNG to send GET, POST, PUT, and DELETE requests to JSONPlaceholder and check status codes and selected response fields. |
| [Static code analysis with SonarQube](sonarqube-project-new/README.md) | Uses SonarScanner to analyze sample Java code with intentional issues and shows how to review findings in SonarQube and VS Code. |

## Sample manual test suite

The sample manual test suite demonstrates how I document manual test cases, including test objectives, priorities, preconditions, test data, steps, and expected results. The suite also provides fields for recording test outcomes and pass/fail status.

## ZAP security testing sample

This sample documents a ZAP scan of the Testfire demo application. ZAP reported 10 alert types across three risk levels.

| Risk | Alert types |
| --- | ---: |
| High | 0 |
| Medium | 4 |
| Low | 4 |
| Informational | 2 |


