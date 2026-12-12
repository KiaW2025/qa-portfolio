# MySLT Cross-Browser Sign-In Button Test

This Java UI test checks that the **Sign In** button on the [MySLT homepage](https://myslt.slt.lk/) is visible and enabled in Chrome, Edge, and Firefox. Selenium WebDriver controls the browsers remotely through BrowserStack Automate, and TestNG runs the same check in each browser.

## Browser coverage

| Browsers | Version | Operating system |
| --- | --- | --- |
| Chrome, Edge, and Firefox | Latest available on BrowserStack | Windows 11 |

## How the test works

1. Maven Surefire loads the TestNG suite. TestNG passes the browser name, browser version, operating system, and OS version to the same Java test class for each configuration.
2. The test setup uses those parameters to start a Selenium `RemoteWebDriver` session on BrowserStack Automate.
3. The test opens the MySLT homepage, maximizes the browser window, and logs the page title. It locates the **Sign In** button by its text and asserts that it is displayed and enabled.
4. TestNG runs the teardown method to close the remote browser session.

The check ends before clicking the button or submitting a login.

## Project files

| File | Role |
| --- | --- |
| [`pom.xml`](pom.xml) | Defines the Java 11 build, Selenium and TestNG dependencies, and Maven Surefire configuration. |
| [`testng.xml`](testng.xml) | Defines the three browser configurations that share the same test. |
| [`LoginButtonTest.java`](src/test/java/com/browserstack/LoginButtonTest.java) | Starts the remote session, checks the button, and closes the session. |
