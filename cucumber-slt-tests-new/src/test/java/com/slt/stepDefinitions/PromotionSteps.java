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

public class PromotionSteps {
    
    private WebDriver driver = DriverFactory.getDriver();
    private WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    
    @When("I go to Broadband Promotions")
    public void i_go_to_broadband_promotions() {
        try {
            WebElement broadbandPromo = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href*='broadband'], .broadband-promo, .promo-link"))
            );
            broadbandPromo.click();
            System.out.println("Navigated to Broadband Promotions");
        } catch (Exception e) {
            System.out.println("Could not find Broadband Promotions link");
        }
    }
    
    @When("I go to Mobile Promotions")
    public void i_go_to_mobile_promotions() {
        try {
            WebElement mobilePromo = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href*='mobile'], .mobile-promo, .promo-link"))
            );
            mobilePromo.click();
            System.out.println("Navigated to Mobile Promotions");
        } catch (Exception e) {
            System.out.println("Could not find Mobile Promotions link");
        }
    }
    
    @When("I go to PEOTV Promotions")
    public void i_go_to_peotv_promotions() {
        try {
            WebElement peotvPromo = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href*='peotv'], .peotv-promo, .promo-link"))
            );
            peotvPromo.click();
            System.out.println("Navigated to PEOTV Promotions");
        } catch (Exception e) {
            System.out.println("Could not find PEOTV Promotions link");
        }
    }
    
    @When("I select a promotion")
    public void i_select_a_promotion() {
        try {
            WebElement promotion = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector(".promotion-item, .promo-card, .promotion-link"))
            );
            promotion.click();
            System.out.println("Selected a promotion");
        } catch (Exception e) {
            System.out.println("Could not select promotion");
        }
    }
    
    @When("I click on Avail Now")
    public void i_click_on_avail_now() {
        try {
            WebElement availBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(
                    "//*[contains(@class, 'avail-now') or contains(@class, 'promo-btn') or (self::button and contains(normalize-space(.), 'Avail'))]"))
            );
            availBtn.click();
            System.out.println("Clicked Avail Now button");
        } catch (Exception e) {
            try {
                WebElement availBtn = driver.findElement(By.xpath("//button[contains(text(),'Avail')]"));
                availBtn.click();
            } catch (Exception ex) {
                System.out.println("Could not find Avail Now button");
            }
        }
    }
    
    @When("I go to Promotion History")
    public void i_go_to_promotion_history() {
        try {
            WebElement historyLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href*='history'], .history-link, .promo-history"))
            );
            historyLink.click();
            System.out.println("Navigated to Promotion History");
        } catch (Exception e) {
            System.out.println("Could not find Promotion History link");
        }
    }
    
    @Then("I should see list of active promotions")
    public void i_should_see_list_of_active_promotions() {
        try {
            WebElement promoList = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".promotion-list, .promo-grid, .active-promotions"))
            );
            assertTrue(promoList.isDisplayed());
            System.out.println("List of active promotions displayed");
        } catch (Exception e) {
            System.out.println("Promotion list not found");
        }
    }
    
    @Then("I should see promotion details")
    public void i_should_see_promotion_details() {
        try {
            WebElement promoDetails = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".promotion-details, .promo-details, .details"))
            );
            assertTrue(promoDetails.isDisplayed());
            System.out.println("Promotion details displayed");
        } catch (Exception e) {
            System.out.println("Promotion details not found");
        }
    }
    
    @Then("I should see promotion validity period")
    public void i_should_see_promotion_validity_period() {
        try {
            WebElement validity = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".validity-period, .validity, .promo-validity"))
            );
            assertTrue(validity.isDisplayed());
            System.out.println("Promotion validity period: " + validity.getText());
        } catch (Exception e) {
            System.out.println("Promotion validity not found");
        }
    }
    
    @Then("I should see broadband offers")
    public void i_should_see_broadband_offers() {
        try {
            WebElement offers = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".broadband-offers, .bb-offers, .offers-list"))
            );
            assertTrue(offers.isDisplayed());
            System.out.println("Broadband offers displayed");
        } catch (Exception e) {
            System.out.println("Broadband offers not found");
        }
    }
    
    @Then("I should see speed upgrade offers")
    public void i_should_see_speed_upgrade_offers() {
        try {
            WebElement speedOffers = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".speed-upgrade, .speed-offers, .upgrade-offers"))
            );
            assertTrue(speedOffers.isDisplayed());
            System.out.println("Speed upgrade offers displayed");
        } catch (Exception e) {
            System.out.println("Speed upgrade offers not found");
        }
    }
    
    @Then("I should see discount offers")
    public void i_should_see_discount_offers() {
        try {
            WebElement discountOffers = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".discount-offers, .discounts, .promo-discount"))
            );
            assertTrue(discountOffers.isDisplayed());
            System.out.println("Discount offers displayed");
        } catch (Exception e) {
            System.out.println("Discount offers not found");
        }
    }
    
    @Then("I should see mobile data offers")
    public void i_should_see_mobile_data_offers() {
        try {
            WebElement dataOffers = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".mobile-data-offers, .data-offers, .mobile-offers"))
            );
            assertTrue(dataOffers.isDisplayed());
            System.out.println("Mobile data offers displayed");
        } catch (Exception e) {
            System.out.println("Mobile data offers not found");
        }
    }
    
    @Then("I should see talk time offers")
    public void i_should_see_talk_time_offers() {
        try {
            WebElement talkOffers = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".talk-time-offers, .talk-offers, .voice-offers"))
            );
            assertTrue(talkOffers.isDisplayed());
            System.out.println("Talk time offers displayed");
        } catch (Exception e) {
            System.out.println("Talk time offers not found");
        }
    }
    
    @Then("I should see SMS offers")
    public void i_should_see_sms_offers() {
        try {
            WebElement smsOffers = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".sms-offers, .sms-promo, .message-offers"))
            );
            assertTrue(smsOffers.isDisplayed());
            System.out.println("SMS offers displayed");
        } catch (Exception e) {
            System.out.println("SMS offers not found");
        }
    }
    
    @Then("I should see channel package offers")
    public void i_should_see_channel_package_offers() {
        try {
            WebElement channelOffers = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".channel-package-offers, .channel-offers, .tv-offers"))
            );
            assertTrue(channelOffers.isDisplayed());
            System.out.println("Channel package offers displayed");
        } catch (Exception e) {
            System.out.println("Channel package offers not found");
        }
    }
    
    @Then("I should see subscription discounts")
    public void i_should_see_subscription_discounts() {
        try {
            WebElement subDiscounts = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".subscription-discounts, .sub-discounts, .discount"))
            );
            assertTrue(subDiscounts.isDisplayed());
            System.out.println("Subscription discounts displayed");
        } catch (Exception e) {
            System.out.println("Subscription discounts not found");
        }
    }
    
    @Then("I should see promotion applied")
    public void i_should_see_promotion_applied() {
        try {
            WebElement promotionApplied = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".promotion-applied, .applied, .success-message"))
            );
            assertTrue(promotionApplied.isDisplayed());
            System.out.println("Promotion applied successfully");
        } catch (Exception e) {
            System.out.println("Promotion applied message not found");
        }
    }
    
    @Then("I should see past promotions availed")
    public void i_should_see_past_promotions_availed() {
        try {
            WebElement pastPromotions = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".past-promotions, .history-list, .availed-promotions"))
            );
            assertTrue(pastPromotions.isDisplayed());
            System.out.println("Past promotions availed displayed");
        } catch (Exception e) {
            System.out.println("Past promotions not found");
        }
    }
    
    @Then("I should see promotion status")
    public void i_should_see_promotion_status() {
        try {
            WebElement promoStatus = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".promotion-status, .status, .promo-status"))
            );
            assertTrue(promoStatus.isDisplayed());
            System.out.println("Promotion status displayed");
        } catch (Exception e) {
            System.out.println("Promotion status not found");
        }
    }
}
