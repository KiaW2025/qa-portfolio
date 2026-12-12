# MySLT Cucumber tests

This project runs browser-based tests against the MySLT portal. The suite contains 17 scenarios covering sign-in, billing, broadband, complaints, mobile, PEO TV, promotions, and voice services.

## Scenario coverage

| Feature | Scenarios | Coverage |
| --- | ---: | --- |
| [bill.feature](src/test/resources/features/bill.feature) | 4 | View current bill, View bill summary, View bill history, View bill payment options |
| [broadband.feature](src/test/resources/features/broadband.feature) | 4 | View broadband plan details, Open broadband daily usage page, View broadband purchase history, Check broadband connection status |
| [complaint.feature](src/test/resources/features/complaint.feature) | 1 | Open complaints page |
| [login.feature](src/test/resources/features/login.feature) | 4 | Successful login with valid credentials, Login with invalid credentials, Login with empty username, Login with empty password |
| [mobile.feature](src/test/resources/features/mobile.feature) | 1 | Open mobile page |
| [peotv.feature](src/test/resources/features/peotv.feature) | 1 | Open PEOTV page |
| [promotion.feature](src/test/resources/features/promotion.feature) | 1 | Open promotions page |
| [voice.feature](src/test/resources/features/voice.feature) | 1 | Open voice page |

## Run the suite

Install JDK 21 or later, Maven, and Google Chrome. Run the commands below from the project root. Maven and WebDriverManager may need internet access to download dependencies and resolve ChromeDriver. Live tests also need access to the MySLT portal.

For a live run, copy `test-credentials.properties.example` to `test-credentials.properties` in the project root and configure your test account in that local file. 

```powershell
mvn clean test
```

To run one scenario by its exact name:

```powershell
mvn test '-Dcucumber.filter.name=^View current bill$'
```

To verify the Gherkin step definitions without opening Chrome, run `mvn test "-Dcucumber.execution.dry-run=true"`.

## How the tests work

| Location | Role |
| --- | --- |
| [Feature files](src/test/resources/features) | Describe each scenario and its expected outcome in Gherkin. Background steps handle shared setup within a feature. |
| [TestRunner.java](src/test/java/com/slt/runner/TestRunner.java) | Runs the features through the Cucumber JUnit Platform engine, locates step definitions and hooks, and configures reports. |
| [Step definitions](src/test/java/com/slt/stepDefinitions) | Turn Gherkin steps into Selenium actions and assertions. Feature-specific checks live in classes such as `BillSteps`. |
| [CommonSteps.java](src/test/java/com/slt/stepDefinitions/CommonSteps.java) | Implements shared steps such as opening a section and checking the billing period. |
| [LoginHelper.java](src/test/java/com/slt/support/LoginHelper.java) | Opens the login page, loads local account configuration, and signs in when a scenario requires an authenticated session. |
| [DriverFactory.java](src/test/java/drivers/DriverFactory.java) | Starts Chrome through Selenium and WebDriverManager and provides the shared browser session. |
| [Hooks.java](src/test/java/com/slt/hooks/Hooks.java) | Prepares the browser before each scenario, attaches a screenshot on failure, and closes Chrome after the suite. |

For example, in [bill.feature](src/test/resources/features/bill.feature), the shared navigation step opens the Bill section. The scenario then checks the current amount and billing period.


## Read the results

- Open `test-output/cucumber-reports/cucumber-report.html` for per-scenario and per-step results, including screenshots attached on failure. JSON and JUnit XML reports are generated in the same directory.
- Check `target/surefire-reports/com.slt.runner.TestRunner.txt` for Maven's test counts and stack traces.
- Use the Maven summary to distinguish a successful run from failures or errors.
