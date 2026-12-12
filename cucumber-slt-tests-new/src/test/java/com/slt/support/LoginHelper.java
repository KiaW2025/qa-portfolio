package com.slt.support;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Properties;

public final class LoginHelper {

    public static final String BASE_URL = "https://myslt.slt.lk/";
    public static final By USERNAME_INPUT = By.cssSelector("input[placeholder='Email or mobile number']");
    public static final By PASSWORD_INPUT = By.cssSelector("input[placeholder='Minimum 6 characters']");
    public static final By LOGIN_BUTTON = By.xpath("//button[normalize-space(.)='Sign In']");
    private static final Path CREDENTIALS_FILE = Path.of("test-credentials.properties");
    private static final Duration LOGIN_PAGE_TIMEOUT =
            Duration.ofSeconds(Long.getLong("myslt.login.timeout.seconds", 180L));
    private static final Duration LOGIN_RESPONSE_TIMEOUT = Duration.ofSeconds(90);
    private static final String TRANSIENT_LOGIN_ERROR =
            "Oops! something went wrong. Please try again shortly.";
    private static final By LOGIN_ERROR_DISMISS =
            By.cssSelector(".login-form .alertView .actionButton button");
    public static final By PROFILE_BUTTON = By.cssSelector("nav img[alt='userLogo']");
    private static final By LOGOUT_BUTTON =
            By.xpath("//div[contains(@class,'items')]/div[contains(@class,'item') and normalize-space(.)='Logout']");

    private LoginHelper() {
    }

    public static void openLoginPage(WebDriver driver) {
        if (isLoggedIn(driver)) {
            logOut(driver);
        }

        if (!isLoginUrl(driver.getCurrentUrl())) {
            driver.get(BASE_URL);
        }

        try {
            new WebDriverWait(driver, LOGIN_PAGE_TIMEOUT)
                    .until(ExpectedConditions.visibilityOfElementLocated(USERNAME_INPUT));
        } catch (TimeoutException e) {
            throw new TimeoutException(
                    "MySLT login form did not render. Browser URL: " + driver.getCurrentUrl()
                            + ". Page title: " + driver.getTitle(), e);
        }
        if (loginError(driver) != null) {
            new WebDriverWait(driver, Duration.ofSeconds(15))
                    .until(ExpectedConditions.elementToBeClickable(LOGIN_ERROR_DISMISS)).click();
        }
    }

    public static void ensureLoggedIn(WebDriver driver) {
        if (isLoggedIn(driver)) {
            return;
        }

        loginWithValidCredentials(driver);
    }

    public static void loginWithValidCredentials(WebDriver driver) {
        String error = submitValidCredentials(driver);
        if (TRANSIENT_LOGIN_ERROR.equalsIgnoreCase(error)) {
            error = submitValidCredentials(driver);
        }
        requireDashboard(error);
    }

    private static String submitValidCredentials(WebDriver driver) {
        openLoginPage(driver);
        enterValidCredentials(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(LOGIN_BUTTON)).click();
        return waitForLoginResult(driver);
    }

    public static void waitForDashboard(WebDriver driver) {
        requireDashboard(waitForLoginResult(driver));
    }

    private static String waitForLoginResult(WebDriver driver) {
        return new WebDriverWait(driver, LOGIN_RESPONSE_TIMEOUT)
                .withMessage("MySLT did not show the dashboard after sign-in")
                .until(browser -> {
                    String error = loginError(browser);
                    if (error != null) {
                        return error;
                    }
                    return isLoggedIn(browser) ? "" : null;
                });
    }

    private static void requireDashboard(String error) {
        if (!error.isEmpty()) {
            throw new IllegalStateException("MySLT sign-in error: " + error);
        }
    }

    private static String loginError(WebDriver driver) {
        return (String) ((JavascriptExecutor) driver).executeScript(
                "const message = document.querySelector('.login-form .alertView .message');"
                        + "return message && message.getClientRects().length"
                        + " ? message.textContent.trim() || 'Error dialog displayed' : null;");
    }

    public static String validUsername() {
        return requiredCredential(loadCredentials(), "myslt.username");
    }

    public static void enterValidCredentials(WebDriver driver) {
        Properties credentials = loadCredentials();
        String username = requiredCredential(credentials, "myslt.username");
        String password = requiredCredential(credentials, "myslt.password");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement usernameField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(USERNAME_INPUT));
        clearLoginField(usernameField);
        usernameField.sendKeys(username);

        WebElement passwordField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(PASSWORD_INPUT));
        clearLoginField(passwordField);
        passwordField.sendKeys(password);
    }

    public static void clearLoginField(WebElement field) {
        // Send input events so the React form updates its state as well as the DOM.
        field.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
    }

    public static boolean isLoggedIn(WebDriver driver) {
        String currentUrl = driver.getCurrentUrl().toLowerCase(Locale.ROOT);
        if (currentUrl.contains("/boardband/")
                || currentUrl.contains("/bill/")
                || currentUrl.contains("/mobile")
                || currentUrl.contains("/peotv")
                || currentUrl.contains("/voice")
                || currentUrl.contains("/promotion")
                || currentUrl.contains("/complaint")) {
            return true;
        }

        return (Boolean) ((JavascriptExecutor) driver)
                .executeScript("return document.querySelectorAll('button.service-item').length > 0;");
    }

    private static void logOut(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(PROFILE_BUTTON)).click();
        wait.until(ExpectedConditions.elementToBeClickable(LOGOUT_BUTTON)).click();
        wait.until(d -> !isLoggedIn(d));
    }

    private static boolean isLoginUrl(String url) {
        String normalizedUrl = url.toLowerCase(Locale.ROOT);
        return normalizedUrl.equals(BASE_URL.toLowerCase(Locale.ROOT))
                || normalizedUrl.contains("/login")
                || normalizedUrl.contains("/signin");
    }

    private static Properties loadCredentials() {
        Properties credentials = new Properties();
        try (InputStream input = Files.newInputStream(CREDENTIALS_FILE)) {
            credentials.load(input);
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Could not read " + CREDENTIALS_FILE
                            + ". Copy test-credentials.properties.example to test-credentials.properties "
                            + "and enter your MySLT credentials.",
                    e);
        }
        return credentials;
    }

    private static String requiredCredential(Properties credentials, String name) {
        String value = credentials.getProperty(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Missing " + name + " in " + CREDENTIALS_FILE
                            + ". Add your MySLT credentials to that local file.");
        }
        return value;
    }
}
