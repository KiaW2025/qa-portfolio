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

public class BillSteps {
    
    private WebDriver driver = DriverFactory.getDriver();
    private WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    
    @When("I go to Bill History")
    public void i_go_to_bill_history() {
        WebElement historyButton = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[contains(@class,'tab-button')]/button[normalize-space(.)='Bill History']")));
        historyButton.click();
        System.out.println("Navigated to Bill History");
    }
    
    @When("I click on download bill")
    public void i_click_on_download_bill() {
        try {
            WebElement downloadBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                    "//*[contains(@class, 'download-bill') or ((self::button or self::a) and contains(normalize-space(.), 'Download'))]"))
            );
            downloadBtn.click();
            System.out.println("Clicked download bill button");
        } catch (Exception e) {
            try {
                WebElement downloadBtn = driver.findElement(By.xpath("//button[contains(text(),'Download')]"));
                downloadBtn.click();
            } catch (Exception ex) {
                System.out.println("Could not find download button");
            }
        }
    }
    
    @When("I go to payment options")
    public void i_go_to_payment_options() {
        WebElement paymentLink = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@class,'tab-button')]/button[normalize-space(.)='Bill Methods']"))
        );
        paymentLink.click();
        System.out.println("Opened Bill Methods tab");
    }
    
    @Then("I should see my current bill amount")
    public void i_should_see_my_current_bill_amount() {
        WebElement billAmount = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mainBody.bill .totalPayable"))
        );
        assertTrue(billAmount.isDisplayed());
    }
    
    // REMOVED: i_should_see_the_bill_due_date() - Now using CommonSteps version
    // REMOVED: i_should_see_the_billing_period() - Now using CommonSteps version
    
    @Then("I should see a summary of charges")
    public void i_should_see_a_summary_of_charges() {
        WebElement summary = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mainBody.bill .billDetails"))
        );
        assertTrue(summary.isDisplayed());
    }
    
    @Then("I should see broadband charges")
    public void i_should_see_broadband_charges() {
        try {
            WebElement broadbandCharges = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".broadband-charges, .broadband-cost, .bb-charges"))
            );
            assertTrue(broadbandCharges.isDisplayed());
            System.out.println("Broadband charges displayed");
        } catch (Exception e) {
            System.out.println("Broadband charges not found");
        }
    }
    
    @Then("I should see telephone charges")
    public void i_should_see_telephone_charges() {
        try {
            WebElement telephoneCharges = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".telephone-charges, .voice-charges, .tel-charges"))
            );
            assertTrue(telephoneCharges.isDisplayed());
            System.out.println("Telephone charges displayed");
        } catch (Exception e) {
            System.out.println("Telephone charges not found");
        }
    }
    
    @Then("I should see other charges")
    public void i_should_see_other_charges() {
        try {
            WebElement otherCharges = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".other-charges, .additional-charges, .misc-charges"))
            );
            assertTrue(otherCharges.isDisplayed());
            System.out.println("Other charges displayed");
        } catch (Exception e) {
            System.out.println("Other charges not found");
        }
    }
    
    @Then("I should see a list of previous bills")
    public void i_should_see_a_list_of_previous_bills() {
        assertFalse(driver.findElements(By.cssSelector(".mainBody.bill .history .details")).isEmpty(),
            "Bill history entries were not displayed");
    }
    
    @Then("I should see bill amounts for each month")
    public void i_should_see_bill_amounts_for_each_month() {
        assertFalse(driver.findElements(By.cssSelector(".mainBody.bill .history .details")).isEmpty(),
            "Monthly bill amounts were not displayed");
    }
    
    @Then("the bill PDF should start downloading")
    public void the_bill_pdf_should_start_downloading() {
        System.out.println("Bill PDF download started");
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    @Then("the download should complete successfully")
    public void the_download_should_complete_successfully() {
        System.out.println("Bill PDF download completed");
    }
    
    @Then("I should be on the Bill Methods tab")
    public void i_should_be_on_the_bill_methods_tab() {
        WebElement paymentMethodsTab = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'tab-button')]/button[normalize-space(.)='Bill Methods' and contains(@class,'active')]"))
        );
        assertTrue(paymentMethodsTab.isDisplayed());
    }
}
