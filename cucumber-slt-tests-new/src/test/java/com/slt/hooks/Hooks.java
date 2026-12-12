package com.slt.hooks;

import drivers.DriverFactory;
import io.cucumber.java.AfterAll;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {
    
    @Before
    public void setUp() {
        DriverFactory.getDriver();
        System.out.println("Test execution started");
    }
    
    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            try {
                byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "screenshot_" + System.currentTimeMillis() + ".png");
                System.out.println("Screenshot attached for failed scenario: " + scenario.getName());
            } catch (Exception e) {
                System.out.println("Could not capture screenshot: " + e.getMessage());
            }
        }
        System.out.println("Test execution completed: " + scenario.getName());
    }

    @AfterAll
    public static void tearDownAll() {
        DriverFactory.quitDriver();
    }
}