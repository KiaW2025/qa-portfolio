# MySLT Portal Automation

This software QA assignment demonstrates how to automate browser smoke tests for the [MySLT customer portal](https://myslt.slt.lk/). It uses Playwright for Java to open the portal in Chromium, TestNG to run the scenarios, and Maven Surefire to report results. The tests use the Page Object Model to keep browser interactions separate from test steps.

## What the suite covers

| Scenario | What it does |
| --- | --- |
| Sign-in attempt | Checks that the login page is visible, submits credentials from a local file, and logs whether it detected the dashboard. |
| Portal navigation | Visits the service pages by URL in the shared browser session. |
| Page checks | Revisits each service page, logs whether the resulting URL contains the MySLT domain, and captures a screenshot. |
| Invalid sign-in | Tries invalid credentials in a separate browser session and asserts that the login page is still displayed. |

The ten pages in scope are **Login, PEOTV, Broadband, Voice, Mobile, Digital Life, Bill, Complaints, New Services, and My Profile**.

The dashboard and service URL checks are logged observations. A passing run can still include a warning that the dashboard was missing or that a page left the expected domain.

## Run locally

You’ll need **JDK 25**, **Apache Maven**, a desktop environment for the visible Chromium window, network access to the MySLT portal, and a MySLT account you’re authorized to use for testing.

1. Open a terminal in the project root, where `pom.xml` is located.
2. Make sure your local MySLT configuration file, `myslt.local.properties`, is present in the project root. This should include the `userId` and the `password`.
3. Install the Playwright Chromium browser if it is missing, then run the suite.

   ```sh
   mvn exec:java "-Dexec.mainClass=com.microsoft.playwright.CLI" "-Dexec.args=install chromium"
   mvn clean test
   ```

## Results

- `target/reports/surefire.html` contains the Maven Surefire HTML report.
- `target/surefire-reports/` contains test results, including the TestNG HTML summary at `index.html`.
- `screenshots/` contains browser screenshots from the run. Screenshots and reports stay local because they can contain account information.

## Where to start in the code

- [MySLTLoginTest.java](src/test/java/com/example/tests/MySLTLoginTest.java) defines the four test scenarios and manages browser sessions.
- [LoginPage.java](src/main/java/com/example/pages/LoginPage.java) handles interactions with the sign-in form.
- [DashboardPage.java](src/main/java/com/example/pages/DashboardPage.java) handles navigation and dashboard checks.
- [BasePage.java](src/main/java/com/example/pages/BasePage.java) provides shared page helpers.
- [pom.xml](pom.xml) defines the dependencies and Maven test configuration.

