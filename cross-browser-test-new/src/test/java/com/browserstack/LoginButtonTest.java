package com.browserstack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import java.io.IOException;
import java.io.Reader;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class LoginButtonTest {

    private WebDriver driver;
    private String browserName;
    
    private static final String HUB_URL = "https://hub-cloud.browserstack.com/wd/hub";

    @Parameters({ "browser", "browserVersion", "os", "osVersion" })
    @BeforeMethod
    public void setUp(String browser, String browserVersion, String os, String osVersion) throws IOException {
        
        this.browserName = browser;

        Properties credentials = new Properties();
        try (Reader reader = Files.newBufferedReader(Path.of("browserstack.local.properties"))) {
            credentials.load(reader);
        }
        String userName = credentials.getProperty("userName", "");
        String accessKey = credentials.getProperty("accessKey", "");
        if (userName.isBlank() || accessKey.isBlank()) {
            throw new IllegalStateException("Set userName and accessKey in browserstack.local.properties.");
        }
        
        // W3C-compliant capabilities using MutableCapabilities
        MutableCapabilities capabilities = new MutableCapabilities();

        // BrowserStack specific options
        Map<String, Object> bstackOptions = new HashMap<>();
        bstackOptions.put("userName", userName);
        bstackOptions.put("accessKey", accessKey);
        bstackOptions.put("os", os);
        bstackOptions.put("osVersion", osVersion);
        bstackOptions.put("browserVersion", browserVersion);
        bstackOptions.put("buildName", "Cross Browser Test Suite");
        bstackOptions.put("sessionName", "Sign In Button Test - " + browser);
        bstackOptions.put("projectName", "Demo Project");
        
        capabilities.setCapability("browserName", browser);
        capabilities.setCapability("bstack:options", bstackOptions);
        
        driver = new RemoteWebDriver(new URL(HUB_URL), capabilities);
    }

    @Test
    public void testLoginButtonClickable() {
        // Navigate to the website
        driver.get("https://myslt.slt.lk/");
        driver.manage().window().maximize();
        
        // Wait for page to load
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Print page title for debugging
        System.out.println("Page title on " + browserName + ": " + driver.getTitle());
        
        // Find the Sign In button (based on your HTML inspection)
        // The button has text "Sign In" and class "btn btn-primary"
        By signInButton = By.xpath("//button[contains(text(),'Sign In')]");
        
        // Verify button is displayed and enabled
        boolean isDisplayed = driver.findElement(signInButton).isDisplayed();
        boolean isEnabled = driver.findElement(signInButton).isEnabled();
        
        Assert.assertTrue(isDisplayed, "Sign In button is not visible on " + browserName);
        Assert.assertTrue(isEnabled, "Sign In button is not clickable on " + browserName);
        
        System.out.println("✅ Sign In button is clickable on " + browserName);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
