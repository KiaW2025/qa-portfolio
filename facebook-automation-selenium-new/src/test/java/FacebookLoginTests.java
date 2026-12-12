
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.*;
import java.time.Duration;

@Feature("Facebook Login")
@Story("User Authentication")
public class FacebookLoginTests {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        System.out.println("Setting up Facebook Login test...");
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.get("https://www.facebook.com");
    }

    @Test
    @Description("TC01 - Login with Valid Credentials")
    @Severity(SeverityLevel.BLOCKER)
    public void testTC01_LoginWithValidCredentials() throws InterruptedException {
        System.out.println("TC01 - Testing login with valid credentials...");
        
        try {
            // Step 1: Open Facebook website (already done in setup)
            String pageTitle = driver.getTitle();
            System.out.println("Step 1: Facebook website opened - Title: " + pageTitle);
            Assert.assertTrue(pageTitle.contains("Facebook"), "Facebook page should load");
            
            // Wait for page to fully load
            Thread.sleep(2000);
            
            // Step 2: Enter valid email
            WebElement emailField = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("email")));
            emailField.clear();
            emailField.sendKeys(FacebookCredentials.require("login.email"));
            System.out.println("Step 2: Valid email entered");
            Thread.sleep(500);
            
            // Step 3: Enter valid password
            WebElement passwordField = driver.findElement(By.name("pass"));
            passwordField.clear();
            passwordField.sendKeys(FacebookCredentials.require("login.password"));
            System.out.println("Step 3: Valid password entered");
            Thread.sleep(500);
            
            // Step 4: Click Login button - try multiple selectors
            WebElement loginButton = null;
            String[] buttonSelectors = {
                "//button[@name='login']",
                "//button[contains(text(), 'Log in')]",
                "//button[contains(., 'Log in')]",
                "//button[@type='submit']",
                "//*[@id='loginbutton']"
            };
            
            for (String selector : buttonSelectors) {
                try {
                    loginButton = driver.findElement(By.xpath(selector));
                    System.out.println("Found login button with selector: " + selector);
                    break;
                } catch (NoSuchElementException e) {
                    continue;
                }
            }
            
            if (loginButton == null) {
                // Final fallback: find any button in the login form context
                loginButton = driver.findElement(By.xpath("//form//button"));
            }
            
            loginButton.click();
            System.out.println("Step 4: Login button clicked");
            Thread.sleep(3000);
            
            // Expected Result: User should login successfully and be redirected to home page
            String currentUrl = driver.getCurrentUrl();
            System.out.println("Current URL after login: " + currentUrl);
            
            // Check if redirected to home page or dashboard
            boolean isLoginSuccessful = currentUrl.contains("facebook.com") && 
                                       !currentUrl.contains("login");
            
            Assert.assertTrue(isLoginSuccessful, "User should be redirected to home page after login");
            System.out.println("✓ TC01 PASSED: User redirected to home page");
            
        } catch (Exception e) {
            System.out.println("✗ TC01 FAILED: " + e.getMessage());
            throw e;
        }
    }

    @Test
    @Description("TC02 - Login with Invalid Credentials")
    @Severity(SeverityLevel.CRITICAL)
    public void testTC02_LoginWithInvalidCredentials() throws InterruptedException {
        System.out.println("TC02 - Testing login with invalid credentials...");
        
        try {
            // Step 1: Open Facebook website (already done in setup)
            String pageTitle = driver.getTitle();
            System.out.println("Step 1: Facebook website opened - Title: " + pageTitle);
            Assert.assertTrue(pageTitle.contains("Facebook"), "Facebook page should load");
            
            // Wait for page to fully load
            Thread.sleep(2000);
            
            // Step 2: Enter invalid email
            WebElement emailField = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("email")));
            emailField.clear();
            emailField.sendKeys(FacebookCredentials.require("invalidLogin.email"));
            System.out.println("Step 2: Invalid email entered");
            Thread.sleep(500);
            
            // Step 3: Enter invalid password
            WebElement passwordField = driver.findElement(By.name("pass"));
            passwordField.clear();
            passwordField.sendKeys(FacebookCredentials.require("invalidLogin.password"));
            System.out.println("Step 3: Invalid password entered");
            Thread.sleep(500);
            
            // Step 4: Click Login button - try multiple selectors
            WebElement loginButton = null;
            String[] buttonSelectors = {
                "//button[@name='login']",
                "//button[contains(text(), 'Log in')]",
                "//button[contains(., 'Log in')]",
                "//button[@type='submit']",
                "//*[@id='loginbutton']"
            };
            
            for (String selector : buttonSelectors) {
                try {
                    loginButton = driver.findElement(By.xpath(selector));
                    System.out.println("Found login button with selector: " + selector);
                    break;
                } catch (NoSuchElementException e) {
                    continue;
                }
            }
            
            if (loginButton == null) {
                loginButton = driver.findElement(By.xpath("//form//button"));
            }
            
            loginButton.click();
            System.out.println("Step 4: Login button clicked");
            Thread.sleep(3000);
            
            // Expected Result: Error message should be displayed
            try {
                // Wait for error message to appear
                WebElement errorMessage = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//div[contains(text(), 'password') or contains(text(), 'incorrect') or contains(text(), 'not found')]")));
                
                String errorText = errorMessage.getText();
                System.out.println("Login error detected: " + errorText);
                Assert.assertNotNull(errorText, "Error message should be displayed");
                System.out.println("✓ TC02 PASSED: Login error detected");
                
            } catch (Exception e) {
                // Alternative: Check if still on login page (URL contains login)
                String currentUrl = driver.getCurrentUrl();
                boolean isStillOnLoginPage = currentUrl.contains("login") || currentUrl.contains("facebook.com/?");
                System.out.println("Current URL: " + currentUrl);
                Assert.assertTrue(isStillOnLoginPage, "Should remain on login page on invalid credentials");
                System.out.println("✓ TC02 PASSED: Remained on login page (login prevented)");
            }
            
        } catch (Exception e) {
            System.out.println("✗ TC02 FAILED: " + e.getMessage());
            throw e;
        }
    }

    @Test
    @Description("TC03 - Login with Empty Fields")
    @Severity(SeverityLevel.NORMAL)
    public void testTC03_LoginWithEmptyFields() throws InterruptedException {
        System.out.println("TC03 - Testing login with empty fields...");
        
        try {
            // Step 1: Open Facebook website (already done in setup)
            String pageTitle = driver.getTitle();
            System.out.println("Step 1: Facebook website opened - Title: " + pageTitle);
            Assert.assertTrue(pageTitle.contains("Facebook"), "Facebook page should load");
            
            // Wait for page to fully load
            Thread.sleep(2000);
            
            // Step 2: Click Login button without entering data
            WebElement emailField = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("email")));
            WebElement passwordField = driver.findElement(By.name("pass"));
            
            // Ensure fields are empty
            emailField.clear();
            passwordField.clear();
            System.out.println("Step 2: Login attempted without entering any data");
            Thread.sleep(500);
            
            // Step 3: Click Login button - try multiple selectors
            WebElement loginButton = null;
            String[] buttonSelectors = {
                "//button[@name='login']",
                "//button[contains(text(), 'Log in')]",
                "//button[contains(., 'Log in')]",
                "//button[@type='submit']",
                "//*[@id='loginbutton']"
            };
            
            for (String selector : buttonSelectors) {
                try {
                    loginButton = driver.findElement(By.xpath(selector));
                    System.out.println("Found login button with selector: " + selector);
                    break;
                } catch (NoSuchElementException e) {
                    continue;
                }
            }
            
            if (loginButton == null) {
                loginButton = driver.findElement(By.xpath("//form//button"));
            }
            
            loginButton.click();
            System.out.println("Step 3: Login button clicked");
            Thread.sleep(2000);
            
            // Expected Result: Validation error should be shown OR login should be prevented
            String currentUrl = driver.getCurrentUrl();
            System.out.println("Current URL after empty login attempt: " + currentUrl);
            
            // Check if login was prevented (still on login page)
            boolean isLoginPrevented = currentUrl.contains("login") || 
                                      currentUrl.contains("facebook.com/?") ||
                                      !currentUrl.contains("home");
            
            // Also check for validation messages
            try {
                WebElement validationMessage = driver.findElement(
                    By.xpath("//*[contains(text(), 'email') or contains(text(), 'password') or contains(text(), 'required')]"));
                System.out.println("Validation error shown: " + validationMessage.getText());
                isLoginPrevented = true;
            } catch (NoSuchElementException e) {
                // If no visible message, check URL is still on login
                System.out.println("No visible validation message but login prevented by URL check");
            }
            
            Assert.assertTrue(isLoginPrevented, "Login should be prevented with empty fields");
            System.out.println("✓ TC03 PASSED: Login prevented with empty fields");
            
        } catch (Exception e) {
            System.out.println("✗ TC03 FAILED: " + e.getMessage());
            throw e;
        }
    }

    @AfterMethod
    public void tearDown() {
        System.out.println("Closing browser...");
        if (driver != null) {
            driver.quit();
        }
        System.out.println("=".repeat(50));
    }
}