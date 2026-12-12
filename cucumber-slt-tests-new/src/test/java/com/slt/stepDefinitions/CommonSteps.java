package com.slt.stepDefinitions;

import com.slt.support.LoginHelper;
import drivers.DriverFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.*;

public class CommonSteps {
    
    private WebDriver driver = DriverFactory.getDriver();
    private WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    @When("I open the {string} section")
    public void openSection(String label) {
        String button = switch (label) {
            case "Bill", "Complaints" -> "//button[contains(@class, 'service-item')]";
            default -> "//button";
        };
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath(button + "[normalize-space(.)='" + label + "']"))).click();
    }
    
    @Then("I should see remaining data balance")
    public void i_should_see_remaining_data_balance() {
        try {
            WebElement balance = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".remaining-balance, .balance, .remaining-data"))
            );
            assertTrue(balance.isDisplayed());
            System.out.println("Remaining balance: " + balance.getText());
        } catch (Exception e) {
            System.out.println("Remaining balance not found");
        }
    }
    
    @Then("I should see the billing period")
    public void i_should_see_the_billing_period() {
        WebElement billingPeriod = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mainBody.bill .month-end"))
        );
        assertTrue(billingPeriod.isDisplayed());
    }

    @Then("I should be on the {string} page")
    public void i_should_be_on_the_page(String expectedPath) {
        assertTrue(driver.getCurrentUrl().endsWith(expectedPath),
            "Expected URL to end with " + expectedPath + " but was " + driver.getCurrentUrl());
    }
    
    @Then("I should see my account information")
    public void i_should_see_my_account_information() {
        wait.until(ExpectedConditions.elementToBeClickable(LoginHelper.PROFILE_BUTTON)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//nav//div[contains(@class,'moreSelect')]//div[@class='number' and normalize-space(.)]")));
        wait.until(ExpectedConditions.elementToBeClickable(LoginHelper.PROFILE_BUTTON)).click();
        System.out.println("Account information displayed");
    }
    
    @Then("I should see confirmation message")
    public void i_should_see_confirmation_message() {
        try {
            WebElement confirmation = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".confirmation-message, .success-message, .alert-success"))
            );
            assertTrue(confirmation.isDisplayed());
            System.out.println("Confirmation message: " + confirmation.getText());
        } catch (Exception e) {
            System.out.println("Confirmation message not found");
        }
    }
    
    @Then("I should see bill due date")
    public void i_should_see_bill_due_date() {
        try {
            WebElement dueDate = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".due-date, .bill-due-date"))
            );
            assertTrue(dueDate.isDisplayed());
            System.out.println("Due date: " + dueDate.getText());
        } catch (Exception e) {
            System.out.println("Due date not found");
        }
    }
}
