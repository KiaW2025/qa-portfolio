package com.example.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.microsoft.playwright.options.WaitUntilState;
import java.nio.file.Paths;

public class BasePage {
    protected Page page;
    
    public BasePage(Page page) {
        this.page = page;
    }
    
    protected Locator findElement(String selector) {
        return page.locator(selector);
    }
    
    protected void click(String selector) {
        page.locator(selector).click();
    }
    
    protected void fill(String selector, String value) {
        page.locator(selector).fill(value);
    }

    protected void navigateTo(String url) {
        page.navigate(url, new Page.NavigateOptions()
            .setWaitUntil(WaitUntilState.DOMCONTENTLOADED)
            .setTimeout(60000));
    }
    
    protected String getText(String selector) {
        return page.locator(selector).textContent();
    }
    
    protected void waitForElement(String selector) {
        page.waitForSelector(selector, new Page.WaitForSelectorOptions()
            .setState(WaitForSelectorState.VISIBLE));
    }
    
    protected void waitForTimeout(int milliseconds) {
        page.waitForTimeout(milliseconds);
    }
    
    protected void takeScreenshot(String name) {
        try {
            page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("screenshots/" + name + ".png"))
                .setTimeout(60000));
            System.out.println("📸 Screenshot saved: " + name + ".png");
        } catch (Exception e) {
            System.out.println("❌ Failed to take screenshot: " + e.getMessage());
        }
    }
}