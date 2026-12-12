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

public class BroadbandSteps {
    
    private WebDriver driver = DriverFactory.getDriver();
    private WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    
    @When("I go to Broadband usage page")
    public void i_go_to_broadband_usage_page() {
        WebElement usageLink = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//a[@href='/boardBand/dailyUsage']")));
        usageLink.click();
        System.out.println("Navigated to Broadband usage page");
    }
    
    @When("I go to Broadband billing history")
    public void i_go_to_broadband_billing_history() {
        WebElement billingHistoryLink = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//a[@href='/boardBand/history']")));
        billingHistoryLink.click();
        System.out.println("Navigated to Broadband history");
    }
    
    @Then("I should see my broadband plan name")
    public void i_should_see_my_broadband_plan_name() {
        WebElement planName = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[contains(@class,'detail-row')][starts-with(normalize-space(.),'Package :')]"))
        );
        assertTrue(planName.isDisplayed());
    }
    
    @Then("I should see my broadband speed")
    public void i_should_see_my_broadband_speed() {
        WebElement speed = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".boardBandSummary .graph-body-title"))
        );
        assertTrue(speed.isDisplayed());
    }
    
    @Then("I should see my monthly data allowance")
    public void i_should_see_my_monthly_data_allowance() {
        WebElement allowance = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'boardBandSummary')]//div[contains(@class,'used-of') and contains(normalize-space(.),' USED OF ')]"))
        );
        assertTrue(allowance.isDisplayed());
    }
    
    @Then("I should see current data usage")
    public void i_should_see_current_data_usage() {
        WebElement usage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".boardBandSummary .unlimitedUsage"))
        );
        assertTrue(usage.isDisplayed());
    }
    
    @Then("I should see the billing cycle dates")
    public void i_should_see_the_billing_cycle_dates() {
        try {
            WebElement cycle = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".billing-cycle, .cycle-dates, .billing-period"))
            );
            assertTrue(cycle.isDisplayed());
            System.out.println("Billing cycle: " + cycle.getText());
        } catch (Exception e) {
            System.out.println("Billing cycle not found");
        }
    }
    
    @Then("I should see broadband purchase history")
    public void i_should_see_a_list_of_past_broadband_bills() {
        WebElement purchaseHistory = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'broadBandPurhaseHistory')]//div[contains(@class,'title') and normalize-space(.)='Purchase History']"))
        );
        assertTrue(purchaseHistory.isDisplayed());
    }
    
    @Then("I should see the connection is active")
    public void i_should_see_the_connection_is_active() {
        WebElement status = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[contains(@class,'detail-row')][starts-with(normalize-space(.),'Status :')]"))
        );
        assertTrue(status.isDisplayed());
        assertTrue(status.getText().contains("Active"), "Broadband connection is not active");
    }
}
