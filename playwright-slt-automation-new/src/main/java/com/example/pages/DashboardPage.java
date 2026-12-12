package com.example.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;

public class DashboardPage extends BasePage {
    // All 10 page URLs
    public static final String LOGIN_URL = "https://myslt.slt.lk/";
    public static final String PEOTV_URL = "https://myslt.slt.lk/peoTV";
    public static final String BROADBAND_URL = "https://myslt.slt.lk/boardBand/summary";
    public static final String VOICE_URL = "https://myslt.slt.lk/voice";
    public static final String MOBILE_URL = "https://myslt.slt.lk/mobile";
    public static final String DIGITAL_LIFE_URL = "https://myslt.slt.lk/digitalLife";
    public static final String BILL_URL = "https://myslt.slt.lk/bill/0";
    public static final String COMPLAINTS_URL = "https://myslt.slt.lk/complaints";
    public static final String NEW_SERVICES_URL = "https://myslt.slt.lk/newService/new/fiber";
    public static final String MY_PROFILE_URL = "https://myslt.slt.lk/myProfile";
    
    // Navigation links for dashboard (alternative to direct URL navigation)
    private final String peoTvLink = "a[href*='peoTV']";
    private final String broadbandLink = "a[href*='boardBand']";
    private final String voiceLink = "a[href*='voice']";
    private final String mobileLink = "a[href*='mobile']";
    private final String digitalLifeLink = "a[href*='digitalLife']";
    private final String billLink = "a[href*='bill']";
    private final String complaintsLink = "a[href*='complaints']";
    private final String newServicesLink = "a[href*='newService']";
    private final String profileLink = "a[href*='myProfile']";
    private final String logoutButton = "button:has-text('Logout'), a:has-text('Logout')";
    
    // Dashboard verification elements
    private final String dashboardContainer = ".container, .dashboard-container";
    private final String welcomeMessage = ".welcome-message, .user-greeting";
    
    public DashboardPage(Page page) {
        super(page);
    }
    
    // Method to navigate directly to any page by URL
    public void navigateToPage(String url, String pageName) {
        System.out.println("📍 Navigating to " + pageName + "...");
        super.navigateTo(url);
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        waitForTimeout(2000);
        takeScreenshot(pageName.toLowerCase().replace(" ", "_"));
        System.out.println("✅ " + pageName + " page loaded");
        System.out.println("   📄 URL: " + page.url());
        System.out.println("   📄 Title: " + page.title());
    }
    
    // Individual navigation methods using direct URLs
    public void navigateToPEOTV() {
        navigateToPage(PEOTV_URL, "PEOTV");
    }
    
    public void navigateToBroadband() {
        navigateToPage(BROADBAND_URL, "Broadband");
    }
    
    public void navigateToVoice() {
        navigateToPage(VOICE_URL, "Voice");
    }
    
    public void navigateToMobile() {
        navigateToPage(MOBILE_URL, "Mobile");
    }
    
    public void navigateToDigitalLife() {
        navigateToPage(DIGITAL_LIFE_URL, "Digital Life");
    }
    
    public void navigateToBill() {
        navigateToPage(BILL_URL, "Bill");
    }
    
    public void navigateToComplaints() {
        navigateToPage(COMPLAINTS_URL, "Complaints");
    }
    
    public void navigateToNewServices() {
        navigateToPage(NEW_SERVICES_URL, "New Services");
    }
    
    public void navigateToProfile() {
        navigateToPage(MY_PROFILE_URL, "My Profile");
    }
    
    public void logout() {
        System.out.println("🚪 Logging out...");
        try {
            click(logoutButton);
        } catch (Exception e) {
            // Try alternative logout methods
            page.locator("a[href*='logout'], button[onclick*='logout']").click();
        }
        waitForTimeout(2000);
        takeScreenshot("after_logout");
    }
    
    public boolean isDashboardDisplayed() {
        try {
            return page.locator(profileLink).isVisible() || 
                   page.locator(welcomeMessage).isVisible() ||
                   page.locator(dashboardContainer).isVisible();
        } catch (Exception e) {
            return false;
        }
    }
    
    public String getWelcomeMessage() {
        try {
            return page.locator(welcomeMessage).textContent();
        } catch (Exception e) {
            return "Welcome message not found";
        }
    }
    
    public void verifyPageLoaded() {
        page.waitForLoadState();
        System.out.println("✅ Page loaded: " + page.url());
    }
    
    // Navigate through all 10 pages using direct URLs
    public void navigateToAllPages() {
        System.out.println("\n🚀 ==========================================");
        System.out.println("   NAVIGATING THROUGH ALL 10 PAGES");
        System.out.println("   Using direct URL navigation");
        System.out.println("==========================================\n");
        
        navigateToPEOTV();
        navigateToBroadband();
        navigateToVoice();
        navigateToMobile();
        navigateToDigitalLife();
        navigateToBill();
        navigateToComplaints();
        navigateToNewServices();
        navigateToProfile();
        
        System.out.println("\n✅ ==========================================");
        System.out.println("   ALL 10 PAGES NAVIGATED SUCCESSFULLY!");
        System.out.println("   📸 Screenshots saved in 'screenshots' folder");
        System.out.println("==========================================");
    }
}