package com.slt.stepDefinitions;

import com.slt.support.LoginHelper;
import drivers.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.*;

public class LoginSteps {
    
    private WebDriver driver = DriverFactory.getDriver();
    private WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    
    @Given("I am on the MySLT login page")
    public void i_am_on_the_myslt_login_page() {
        LoginHelper.openLoginPage(driver);
        System.out.println("Navigated to MySLT login page");
    }
    
    @Given("I am logged into MySLT portal")
    public void i_am_logged_into_myslt_portal() {
        LoginHelper.ensureLoggedIn(driver);
        assertTrue(LoginHelper.isLoggedIn(driver), "Expected to be logged into MySLT");
        System.out.println("User is already logged in");
    }
    
    @When("I enter valid username and password")
    public void i_enter_valid_username_and_password() {
        LoginHelper.enterValidCredentials(driver);
        System.out.println("Entered valid credentials");
    }
    
    @When("I enter invalid username and password")
    public void i_enter_invalid_username_and_password() {
        WebElement usernameField = wait.until(
            ExpectedConditions.elementToBeClickable(LoginHelper.USERNAME_INPUT)
        );
        LoginHelper.clearLoginField(usernameField);
        usernameField.sendKeys("invaliduser@gmail.com");

        WebElement passwordField = wait.until(ExpectedConditions.elementToBeClickable(
            LoginHelper.PASSWORD_INPUT));
        LoginHelper.clearLoginField(passwordField);
        passwordField.sendKeys("invalidpassword");

        System.out.println("Entered invalid credentials");
    }
    
    @When("I leave username empty and enter password")
    public void i_leave_username_empty_and_enter_password() {
        WebElement usernameField = wait.until(
            ExpectedConditions.elementToBeClickable(LoginHelper.USERNAME_INPUT)
        );
        LoginHelper.clearLoginField(usernameField);

        WebElement passwordField = wait.until(ExpectedConditions.elementToBeClickable(
            LoginHelper.PASSWORD_INPUT));
        LoginHelper.clearLoginField(passwordField);
        passwordField.sendKeys("test_password");

        System.out.println("Left username empty, entered password");
    }
    
    @When("I enter username and leave password empty")
    public void i_enter_username_and_leave_password_empty() {
        WebElement usernameField = wait.until(
            ExpectedConditions.elementToBeClickable(LoginHelper.USERNAME_INPUT)
        );
        LoginHelper.clearLoginField(usernameField);
        usernameField.sendKeys(LoginHelper.validUsername());

        WebElement passwordField = wait.until(ExpectedConditions.elementToBeClickable(
            LoginHelper.PASSWORD_INPUT));
        LoginHelper.clearLoginField(passwordField);

        System.out.println("Entered username, left password empty");
    }
    
    @When("I click the login button")
    public void i_click_the_login_button() {
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(
            LoginHelper.LOGIN_BUTTON));
        loginButton.click();
        System.out.println("Clicked login button");
    }
    
    @Then("I should see the dashboard page")
    public void i_should_see_the_dashboard_page() {
        LoginHelper.waitForDashboard(driver);
        System.out.println("Dashboard page loaded successfully");
    }
    
    // REMOVED: i_should_see_my_account_information() - Now using CommonSteps version
    
    @Then("I should see an error message")
    public void i_should_see_an_error_message() {
        By errorDialog = By.cssSelector(".login-form .alertView");
        new WebDriverWait(driver, Duration.ofSeconds(90)).until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath(
                "//div[contains(@class,'login-form')]//div[@class='alertView']//div[@class='message' and normalize-space(.)]"))
        );
        wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector(".login-form .alertView .actionButton button"))).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(errorDialog));
    }
    
    @Then("I should remain on the login page")
    public void i_should_remain_on_the_login_page() {
        assertTrue(driver.getCurrentUrl().contains("login") || 
                  driver.getCurrentUrl().equals("https://myslt.slt.lk/") ||
                  driver.getCurrentUrl().contains("signin"));
        System.out.println("Still on login page");
    }
    
    @Then("I should see a validation error for username")
    public void i_should_see_a_validation_error_for_username() {
        WebElement validationError = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath(
                "//div[contains(@class, 'input-container') and .//input[@placeholder='Email or mobile number']]//span[contains(@class, 'error-message')]"))
        );
        System.out.println("Username validation error displayed");
    }
    
    @Then("I should see a validation error for password")
    public void i_should_see_a_validation_error_for_password() {
        WebElement validationError = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath(
                "//div[contains(@class, 'input-container') and .//input[@placeholder='Minimum 6 characters']]//span[contains(@class, 'error-message')]"))
        );
        System.out.println("Password validation error displayed");
    }
}
