package com.example.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.microsoft.playwright.options.WaitUntilState;

public class LoginPage extends BasePage {
    // Selectors based on the actual MySLT portal
    private final String userIdInput = "Email or mobile number";
    private final String passwordInput = "Minimum 6 characters";
    private final String signInButton = "Sign In";
    private final String forgotPasswordLink = "Forgot Password ?";
    private final String registerLink = "Register";
    private final String errorMessage = ".text-danger, .alert-danger";
    
    public LoginPage(Page page) {
        super(page);
    }
    
    public void navigateTo(String url) {
        page.navigate(url, new Page.NavigateOptions()
            .setWaitUntil(WaitUntilState.COMMIT)
            .setTimeout(60000));
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(signInButton))
            .waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(180000));
        System.out.println("🌐 Navigated to: " + url);
        System.out.println("📄 Page Title: " + page.title());
        takeScreenshot("login_page_initial");
    }
    
    public void login(String userId, String password) {
        System.out.println("📧 Entering User ID...");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(userIdInput)).fill(userId);
        
        System.out.println("🔒 Entering Password...");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(passwordInput)).fill(password);
        
        System.out.println("🖱️ Clicking Sign In button...");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(signInButton)).click();
        
        waitForTimeout(5000);
        takeScreenshot("after_login");
    }
    
    public boolean isLoginPageDisplayed() {
        try {
            return page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(userIdInput)).isVisible() ||
                   page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(signInButton)).isVisible();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isErrorMessageDisplayed() {
        try {
            return page.locator(errorMessage).isVisible();
        } catch (Exception e) {
            return false;
        }
    }
    
    public String getErrorMessage() {
        try {
            return page.locator(errorMessage).textContent();
        } catch (Exception e) {
            return "No error message found";
        }
    }
    
    public String getPageTitle() {
        return page.title();
    }
    
    public void clickForgotPassword() {
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(forgotPasswordLink)).click();
        waitForTimeout(2000);
        takeScreenshot("forgot_password");
    }
    
    public void clickRegister() {
        page.getByRole(AriaRole.GENERIC, new Page.GetByRoleOptions().setName(registerLink)).click();
        waitForTimeout(2000);
        takeScreenshot("register_page");
    }
}