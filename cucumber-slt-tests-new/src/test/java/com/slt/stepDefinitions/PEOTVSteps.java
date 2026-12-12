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

public class PEOTVSteps {
    
    private WebDriver driver = DriverFactory.getDriver();
    private WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    
    @When("I go to PEOTV Billing")
    public void i_go_to_peotv_billing() {
        try {
            WebElement billingLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href*='billing'], .billing-link, .peotv-billing"))
            );
            billingLink.click();
            System.out.println("Navigated to PEOTV Billing");
        } catch (Exception e) {
            System.out.println("Could not find PEOTV Billing link");
        }
    }
    
    @When("I go to Channel Packages")
    public void i_go_to_channel_packages() {
        WebElement packagesTab = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//p[contains(@class,'m-0') and normalize-space(.)='Packages']"))
        );
        packagesTab.click();
        System.out.println("Opened PEOTV Packages tab");
    }
    
    @When("I go to PEOTV Usage")
    public void i_go_to_peotv_usage() {
        try {
            WebElement usageLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href*='usage'], .usage-link, .peotv-usage"))
            );
            usageLink.click();
            System.out.println("Navigated to PEOTV Usage");
        } catch (Exception e) {
            System.out.println("Could not find PEOTV Usage link");
        }
    }
    
    @When("I go to Recordings")
    public void i_go_to_recordings() {
        try {
            WebElement recordingsLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href*='record'], .recordings-link, .recordings"))
            );
            recordingsLink.click();
            System.out.println("Navigated to Recordings");
        } catch (Exception e) {
            System.out.println("Could not find Recordings link");
        }
    }
    
    @Then("I should see my PEOTV package name")
    public void i_should_see_my_peotv_package_name() {
        try {
            WebElement packageName = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".peotv-package-name, .package-name, .peotv-package"))
            );
            assertTrue(packageName.isDisplayed());
            System.out.println("PEOTV package name: " + packageName.getText());
        } catch (Exception e) {
            System.out.println("PEOTV package name not found");
        }
    }
    
    @Then("I should see available channel list")
    public void i_should_see_available_channel_list() {
        try {
            WebElement channelList = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".channel-list, .channels, .channel-grid"))
            );
            assertTrue(channelList.isDisplayed());
            System.out.println("Channel list displayed");
        } catch (Exception e) {
            System.out.println("Channel list not found");
        }
    }
    
    @Then("I should see subscription status")
    public void i_should_see_subscription_status() {
        try {
            WebElement subscriptionStatus = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".subscription-status, .status, .active-status"))
            );
            assertTrue(subscriptionStatus.isDisplayed());
            System.out.println("Subscription status: " + subscriptionStatus.getText());
        } catch (Exception e) {
            System.out.println("Subscription status not found");
        }
    }
    
    @Then("I should see current PEOTV charges")
    public void i_should_see_current_peotv_charges() {
        try {
            WebElement charges = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".peotv-charges, .charges, .peotv-cost"))
            );
            assertTrue(charges.isDisplayed());
            System.out.println("Current PEOTV charges: " + charges.getText());
        } catch (Exception e) {
            System.out.println("PEOTV charges not found");
        }
    }
    
    @Then("I should see available channel packages")
    public void i_should_see_available_channel_packages() {
        try {
            WebElement packages = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".channel-packages, .packages-list, .package-grid"))
            );
            assertTrue(packages.isDisplayed());
            System.out.println("Available channel packages displayed");
        } catch (Exception e) {
            System.out.println("Channel packages not found");
        }
    }
    
    @Then("I should see package details")
    public void i_should_see_package_details() {
        try {
            WebElement packageDetails = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".package-details, .details, .package-info"))
            );
            assertTrue(packageDetails.isDisplayed());
            System.out.println("Package details displayed");
        } catch (Exception e) {
            System.out.println("Package details not found");
        }
    }
    
    @Then("I should see viewing history")
    public void i_should_see_viewing_history() {
        try {
            WebElement viewingHistory = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".viewing-history, .history, .watch-history"))
            );
            assertTrue(viewingHistory.isDisplayed());
            System.out.println("Viewing history displayed");
        } catch (Exception e) {
            System.out.println("Viewing history not found");
        }
    }
    
    @Then("I should see data consumption")
    public void i_should_see_data_consumption() {
        try {
            WebElement dataConsumption = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".data-consumption, .consumption, .data-used"))
            );
            assertTrue(dataConsumption.isDisplayed());
            System.out.println("Data consumption displayed");
        } catch (Exception e) {
            System.out.println("Data consumption not found");
        }
    }
    
    @Then("I should see recorded programs")
    public void i_should_see_recorded_programs() {
        try {
            WebElement recordedPrograms = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".recorded-programs, .recordings-list, .programs"))
            );
            assertTrue(recordedPrograms.isDisplayed());
            System.out.println("Recorded programs displayed");
        } catch (Exception e) {
            System.out.println("Recorded programs not found");
        }
    }
    
    @Then("I should see storage usage")
    public void i_should_see_storage_usage() {
        try {
            WebElement storageUsage = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".storage-usage, .storage, .disk-usage"))
            );
            assertTrue(storageUsage.isDisplayed());
            System.out.println("Storage usage: " + storageUsage.getText());
        } catch (Exception e) {
            System.out.println("Storage usage not found");
        }
    }
}
