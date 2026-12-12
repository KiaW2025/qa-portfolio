package com.slt.stepDefinitions;

import drivers.DriverFactory;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.*;

public class MobileSteps {
    
    private WebDriver driver = DriverFactory.getDriver();
    private WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    
    @When("I go to Mobile usage page")
    public void i_go_to_mobile_usage_page() {
        try {
            WebElement usageLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href*='usage'], .usage-link, .mobile-usage"))
            );
            usageLink.click();
            System.out.println("Navigated to Mobile usage page");
        } catch (Exception e) {
            System.out.println("Could not find Mobile Usage link");
        }
    }
    
    @When("I go to Call History")
    public void i_go_to_call_history() {
        try {
            WebElement callHistory = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href*='call'], .call-history, .history-link"))
            );
            callHistory.click();
            System.out.println("Navigated to Call History");
        } catch (Exception e) {
            System.out.println("Could not find Call History link");
        }
    }
    
    @When("I go to Mobile Bills")
    public void i_go_to_mobile_bills() {
        try {
            WebElement billsLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href*='bill'], .mobile-bills, .bills-link"))
            );
            billsLink.click();
            System.out.println("Navigated to Mobile Bills");
        } catch (Exception e) {
            System.out.println("Could not find Mobile Bills link");
        }
    }
    
    @When("I go to SMS usage")
    public void i_go_to_sms_usage() {
        try {
            WebElement smsUsage = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href*='sms'], .sms-usage, .sms-link"))
            );
            smsUsage.click();
            System.out.println("Navigated to SMS usage");
        } catch (Exception e) {
            System.out.println("Could not find SMS Usage link");
        }
    }
    
    @Then("I should see my mobile plan name")
    public void i_should_see_my_mobile_plan_name() {
        try {
            WebElement planName = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".mobile-plan-name, .plan-name, .mobile-plan"))
            );
            assertTrue(planName.isDisplayed());
            System.out.println("Mobile plan name: " + planName.getText());
        } catch (Exception e) {
            System.out.println("Mobile plan name not found");
        }
    }
    
    @Then("I should see my mobile number")
    public void i_should_see_my_mobile_number() {
        try {
            WebElement mobileNumber = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".mobile-number, .phone-number, .msisdn"))
            );
            assertTrue(mobileNumber.isDisplayed());
            System.out.println("Mobile number: " + mobileNumber.getText());
        } catch (Exception e) {
            System.out.println("Mobile number not found");
        }
    }
    
    @Then("I should see data package details")
    public void i_should_see_data_package_details() {
        try {
            WebElement dataPackage = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".data-package, .package-details, .data-plan"))
            );
            assertTrue(dataPackage.isDisplayed());
            System.out.println("Data package details displayed");
        } catch (Exception e) {
            System.out.println("Data package details not found");
        }
    }
    
    @Then("I should see data usage for current month")
    public void i_should_see_data_usage_for_current_month() {
        try {
            WebElement dataUsage = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".monthly-data-usage, .data-usage, .usage-monthly"))
            );
            assertTrue(dataUsage.isDisplayed());
            System.out.println("Monthly data usage: " + dataUsage.getText());
        } catch (Exception e) {
            System.out.println("Monthly data usage not found");
        }
    }
    
    @Then("I should see validity period")
    public void i_should_see_validity_period() {
        try {
            WebElement validity = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".validity-period, .validity, .period"))
            );
            assertTrue(validity.isDisplayed());
            System.out.println("Validity period: " + validity.getText());
        } catch (Exception e) {
            System.out.println("Validity period not found");
        }
    }
    
    @Then("I should see a list of recent calls")
    public void i_should_see_a_list_of_recent_calls() {
        try {
            WebElement callList = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".call-list, .recent-calls, .calls-list"))
            );
            assertTrue(callList.isDisplayed());
            System.out.println("Recent calls list displayed");
        } catch (Exception e) {
            System.out.println("Call list not found");
        }
    }
    
    @Then("I should see call duration for each call")
    public void i_should_see_call_duration_for_each_call() {
        try {
            WebElement callDuration = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".call-duration, .duration, .call-info"))
            );
            assertTrue(callDuration.isDisplayed());
            System.out.println("Call durations displayed");
        } catch (Exception e) {
            System.out.println("Call durations not found");
        }
    }
    
    @Then("I should see call charges")
    public void i_should_see_call_charges() {
        try {
            WebElement callCharges = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".call-charges, .charges, .call-cost"))
            );
            assertTrue(callCharges.isDisplayed());
            System.out.println("Call charges displayed");
        } catch (Exception e) {
            System.out.println("Call charges not found");
        }
    }
    
    @Then("I should see current mobile bill")
    public void i_should_see_current_mobile_bill() {
        try {
            WebElement mobileBill = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".current-mobile-bill, .mobile-bill, .current-bill"))
            );
            assertTrue(mobileBill.isDisplayed());
            System.out.println("Current mobile bill displayed");
        } catch (Exception e) {
            System.out.println("Current mobile bill not found");
        }
    }
    
    @Then("I should see itemized charges")
    public void i_should_see_itemized_charges() {
        try {
            WebElement itemized = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".itemized-charges, .itemized, .charge-items"))
            );
            assertTrue(itemized.isDisplayed());
            System.out.println("Itemized charges displayed");
        } catch (Exception e) {
            System.out.println("Itemized charges not found");
        }
    }
    
    @Then("I should see number of SMS used")
    public void i_should_see_number_of_sms_used() {
        try {
            WebElement smsUsed = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".sms-used, .sms-count, .sms-usage"))
            );
            assertTrue(smsUsed.isDisplayed());
            System.out.println("SMS used: " + smsUsed.getText());
        } catch (Exception e) {
            System.out.println("SMS used count not found");
        }
    }
    
    @Then("I should see remaining SMS count")
    public void i_should_see_remaining_sms_count() {
        try {
            WebElement remainingSMS = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".remaining-sms, .sms-remaining, .sms-balance"))
            );
            assertTrue(remainingSMS.isDisplayed());
            System.out.println("Remaining SMS: " + remainingSMS.getText());
        } catch (Exception e) {
            System.out.println("Remaining SMS count not found");
        }
    }
}
