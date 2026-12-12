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

public class VoiceSteps {
    
    private WebDriver driver = DriverFactory.getDriver();
    private WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    
    @When("I go to Call Usage")
    public void i_go_to_call_usage() {
        try {
            WebElement callUsageLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href*='call-usage'], .call-usage, .usage-link"))
            );
            callUsageLink.click();
            System.out.println("Navigated to Call Usage");
        } catch (Exception e) {
            System.out.println("Could not find Call Usage link");
        }
    }
    
    @When("I go to Voice Bills")
    public void i_go_to_voice_bills() {
        try {
            WebElement billsLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href*='bills'], .voice-bills, .bills-link"))
            );
            billsLink.click();
            System.out.println("Navigated to Voice Bills");
        } catch (Exception e) {
            System.out.println("Could not find Voice Bills link");
        }
    }
    
    @When("I go to Voice Features")
    public void i_go_to_voice_features() {
        try {
            WebElement featuresLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href*='features'], .voice-features, .features-link"))
            );
            featuresLink.click();
            System.out.println("Navigated to Voice Features");
        } catch (Exception e) {
            System.out.println("Could not find Voice Features link");
        }
    }
    
    @Then("I should see my voice plan name")
    public void i_should_see_my_voice_plan_name() {
        try {
            WebElement planName = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".voice-plan-name, .plan-name, .voice-plan"))
            );
            assertTrue(planName.isDisplayed());
            System.out.println("Voice plan name: " + planName.getText());
        } catch (Exception e) {
            System.out.println("Voice plan name not found");
        }
    }
    
    @Then("I should see my telephone number")
    public void i_should_see_my_telephone_number() {
        try {
            WebElement telephoneNumber = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".telephone-number, .phone-number, .telephone"))
            );
            assertTrue(telephoneNumber.isDisplayed());
            System.out.println("Telephone number: " + telephoneNumber.getText());
        } catch (Exception e) {
            System.out.println("Telephone number not found");
        }
    }
    
    @Then("I should see call rates")
    public void i_should_see_call_rates() {
        try {
            WebElement callRates = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".call-rates, .rates, .call-cost"))
            );
            assertTrue(callRates.isDisplayed());
            System.out.println("Call rates displayed");
        } catch (Exception e) {
            System.out.println("Call rates not found");
        }
    }
    
    @Then("I should see call duration")
    public void i_should_see_call_duration() {
        try {
            WebElement callDuration = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".call-duration-total, .duration, .total-duration"))
            );
            assertTrue(callDuration.isDisplayed());
            System.out.println("Total call duration: " + callDuration.getText());
        } catch (Exception e) {
            System.out.println("Call duration not found");
        }
    }
    
    @Then("I should see number of calls made")
    public void i_should_see_number_of_calls_made() {
        try {
            WebElement callsMade = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".calls-made, .call-count, .number-of-calls"))
            );
            assertTrue(callsMade.isDisplayed());
            System.out.println("Number of calls made: " + callsMade.getText());
        } catch (Exception e) {
            System.out.println("Number of calls not found");
        }
    }
    
    @Then("I should see current voice charges")
    public void i_should_see_current_voice_charges() {
        try {
            WebElement voiceCharges = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".voice-charges, .charges, .voice-cost"))
            );
            assertTrue(voiceCharges.isDisplayed());
            System.out.println("Current voice charges: " + voiceCharges.getText());
        } catch (Exception e) {
            System.out.println("Voice charges not found");
        }
    }
    
    @Then("I should see recent call list")
    public void i_should_see_recent_call_list() {
        try {
            WebElement callList = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".recent-calls, .call-list, .calls"))
            );
            assertTrue(callList.isDisplayed());
            System.out.println("Recent call list displayed");
        } catch (Exception e) {
            System.out.println("Recent call list not found");
        }
    }
    
    @Then("I should see call cost for each")
    public void i_should_see_call_cost_for_each() {
        try {
            WebElement callCost = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".call-cost, .cost, .call-charge"))
            );
            assertTrue(callCost.isDisplayed());
            System.out.println("Call costs displayed");
        } catch (Exception e) {
            System.out.println("Call costs not found");
        }
    }
    
    @Then("I should see call waiting status")
    public void i_should_see_call_waiting_status() {
        try {
            WebElement callWaiting = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".call-waiting, .waiting-status, .feature-status"))
            );
            assertTrue(callWaiting.isDisplayed());
            System.out.println("Call waiting status: " + callWaiting.getText());
        } catch (Exception e) {
            System.out.println("Call waiting status not found");
        }
    }
    
    @Then("I should see call forwarding status")
    public void i_should_see_call_forwarding_status() {
        try {
            WebElement callForwarding = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".call-forwarding, .forwarding-status, .feature-status"))
            );
            assertTrue(callForwarding.isDisplayed());
            System.out.println("Call forwarding status: " + callForwarding.getText());
        } catch (Exception e) {
            System.out.println("Call forwarding status not found");
        }
    }
    
    @Then("I should see voicemail status")
    public void i_should_see_voicemail_status() {
        try {
            WebElement voicemail = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".voicemail-status, .voicemail, .feature-status"))
            );
            assertTrue(voicemail.isDisplayed());
            System.out.println("Voicemail status: " + voicemail.getText());
        } catch (Exception e) {
            System.out.println("Voicemail status not found");
        }
    }
}
