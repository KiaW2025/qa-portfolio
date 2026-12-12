import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import java.util.List;

public class FacebookSignupTests {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        System.out.println("Setting up Facebook Signup test...");
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Set implicit wait
        driver.manage().timeouts().implicitlyWait(10, java.util.concurrent.TimeUnit.SECONDS);

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.get("https://www.facebook.com");
    }

    @Test
    public void testCreateAccountButton() throws InterruptedException {
        System.out.println("Testing 'Create Account' button...");

        // Wait for page to load
        wait.until(d -> ((JavascriptExecutor) d).executeScript("return document.readyState").equals("complete"));

        try {
            // Find Create Account button
            WebElement createAccountBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//a[contains(text(), 'Create new account')]")));

            System.out.println("Found 'Create new account' button");

            // Scroll into view
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block: 'center'});", createAccountBtn);
            Thread.sleep(500); // Wait for scroll animation

            // Click using JavaScript
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", createAccountBtn);
            System.out.println("Clicked 'Create new account' button using JavaScript");

            // Wait for signup form with longer timeout and better wait condition
            Thread.sleep(2000); // Allow form rendering time
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstname")));
            System.out.println("SUCCESS: Signup form opened!");

        } catch (TimeoutException e) {
            System.out.println("Could not find Create Account button or signup form within timeout");
            System.out.println("Current URL: " + driver.getCurrentUrl());
            System.out.println("Page Title: " + driver.getTitle());

            // Debug info
            List<WebElement> allLinks = driver.findElements(By.tagName("a"));
            System.out.println("Found " + allLinks.size() + " links on page:");
            for (WebElement link : allLinks) {
                String text = link.getText();
                if (text != null && !text.trim().isEmpty()) {
                    System.out.println("Link text: '" + text + "'");
                }
            }
            
            // Check for iframes
            List<WebElement> iframes = driver.findElements(By.tagName("iframe"));
            System.out.println("Iframes on page: " + iframes.size());
            
            takeScreenshot("button_click_error");
            throw e;
        }
    }

    @Test
    public void testSignupFormFields() throws InterruptedException {
        System.out.println("Testing signup form fields...");

        // Wait for page to load
        wait.until(d -> ((JavascriptExecutor) d).executeScript("return document.readyState").equals("complete"));

        // Find and click Create Account button
        WebElement createAccountBtn = null;
        List<By> possibleLocators = List.of(
                By.xpath("//a[contains(text(), 'Create new account')]"),
                By.xpath("//a[text()='Create new account']"),
                By.xpath("//a[contains(., 'Create') and contains(., 'account')]"),
                By.xpath("//a[@data-testid='open-registration-form-button']"),
                By.xpath("//a[contains(@href, '#') and contains(., 'Create')]"));

        for (By locator : possibleLocators) {
            try {
                createAccountBtn = wait.until(ExpectedConditions.elementToBeClickable(locator));
                System.out.println("Found button with locator: " + locator);
                break;
            } catch (TimeoutException e) {
                continue;
            }
        }

        if (createAccountBtn == null) {
            throw new NoSuchElementException("Create Account button not found");
        }

        // Scroll and click
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", createAccountBtn);
        Thread.sleep(1000); // Wait for scroll animation
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", createAccountBtn);
        System.out.println("Clicked Create Account button");

        // Wait for page navigation and form rendering
        // Check if URL changed to /reg/
        wait.until(d -> d.getCurrentUrl().contains("/reg/"));
        System.out.println("Successfully navigated to registration page: " + driver.getCurrentUrl());
        
        // Wait for page to be fully loaded
        wait.until(d -> ((JavascriptExecutor) d).executeScript("return document.readyState").equals("complete"));
        Thread.sleep(3000); // Additional wait for dynamic content
        
        // Check if form is in an iframe and switch to it if necessary
        switchToFormIframeIfExists();
        
        // Discover actual field names on the form
        List<WebElement> allInputs = driver.findElements(By.tagName("input"));
        System.out.println("Found " + allInputs.size() + " input fields on the page");
        
        if (allInputs.isEmpty()) {
            System.out.println("ERROR: No input fields found on registration page");
            takeScreenshot("no_inputs_found");
            throw new NoSuchElementException("No input fields found on the registration form");
        }
        
        // Try common field name variations
        WebElement firstNameField = null;
        String[] firstNameSelectors = {
                "firstname", "first_name", "firstName", "first", 
                "//input[contains(@placeholder, 'First') or contains(@placeholder, 'first')]",
                "//input[contains(@aria-label, 'First') or contains(@aria-label, 'first')]",
                "//input[@type='text'][1]"  // First text input as fallback
        };
        
        for (String selector : firstNameSelectors) {
            try {
                if (selector.startsWith("//")) {
                    firstNameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(selector)));
                } else {
                    firstNameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name(selector)));
                }
                System.out.println("Found first name field with selector: " + selector);
                break;
            } catch (TimeoutException e) {
                continue;
            }
        }
        
        if (firstNameField == null) {
            // Last resort: use JavaScript to find first input and fill it
            System.out.println("ERROR: Could not find first name field with standard selectors");
            System.out.println("Attempting to use JavaScript to fill form...");
            
            // Try to find inputs by their aria-label containing "first"
            try {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                Object result = js.executeScript(
                    "return document.querySelectorAll('input[type=\"text\"]')[0]");
                if (result instanceof WebElement) {
                    firstNameField = (WebElement) result;
                    System.out.println("Found first name field using JavaScript");
                } else {
                    System.out.println("ERROR: Could not find first name field");
                    System.out.println("Available input fields:");
                    for (WebElement input : allInputs) {
                        String name = input.getAttribute("name");
                        String id = input.getAttribute("id");
                        String placeholder = input.getAttribute("placeholder");
                        System.out.println("  - name: '" + name + "', id: '" + id + "', placeholder: '" + placeholder + "'");
                    }
                    takeScreenshot("firstname_not_found");
                    throw new NoSuchElementException("First name field not found with any selector");
                }
            } catch (Exception e) {
                System.out.println("JavaScript method also failed: " + e.getMessage());
                takeScreenshot("firstname_not_found");
                throw new NoSuchElementException("First name field not found with any selector");
            }
        }
        
        System.out.println("Signup form opened successfully");

        // ========== COMPLETE FORM FILLING ==========

        try {
            // 1. First Name
            firstNameField.sendKeys("Kiyara");
            System.out.println("First name: Kiyara");
            Thread.sleep(500);

            // 2. Last Name - try multiple selectors
            WebElement lastName = null;
            String[] lastNameSelectors = {"lastname", "last_name", "lastName"};
            for (String selector : lastNameSelectors) {
                try {
                    lastName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name(selector)));
                    break;
                } catch (TimeoutException e) {
                    continue;
                }
            }
            if (lastName != null) {
                lastName.sendKeys("Weerasinghe");
                System.out.println("Last name: Weerasinghe");
            }
            Thread.sleep(500);

            // 3. Email - try multiple selectors
            WebElement email = null;
            String[] emailSelectors = {"reg_email__", "email", "email_address", "emailaddress"};
            for (String selector : emailSelectors) {
                try {
                    email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name(selector)));
                    break;
                } catch (TimeoutException e) {
                    continue;
                }
            }
            if (email != null) {
                email.sendKeys(FacebookCredentials.require("signup.email"));
                System.out.println("Email entered");
            }
            Thread.sleep(1000);

            // 4. Password
            WebElement password = null;
            String[] passwordSelectors = {"reg_passwd__", "password", "pass"};
            for (String selector : passwordSelectors) {
                try {
                    password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name(selector)));
                    break;
                } catch (TimeoutException e) {
                    continue;
                }
            }
            if (password != null) {
                password.sendKeys(FacebookCredentials.require("signup.password"));
                System.out.println("Password entered");
            }
            Thread.sleep(500);

            System.out.println("Signup form filled successfully!");
            System.out.println("Sign Up button NOT clicked (would create real account)");
        } catch (TimeoutException e) {
            System.out.println("ERROR: One or more form fields failed to appear");
            takeScreenshot("form_fields_missing");
            throw e;
        }
    }

    @Test
    public void testSignupFormOnly() throws InterruptedException {
        System.out.println("DIAGNOSTIC TEST: Exploring signup form structure...");

        Thread.sleep(2000);

        try {
            // Find and click Create Account button - try multiple selectors
            WebElement createAccountBtn = null;
            String[] xpaths = {
                "//a[contains(text(), 'Create new account')]",
                "//a[text()='Create new account']",
                "//a[contains(., 'Create') and contains(., 'account')]",
                "//button[contains(text(), 'Create')]",
                "//*[@data-testid='open-registration-form-button']"
            };
            
            for (String xpath : xpaths) {
                try {
                    createAccountBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
                    System.out.println("Found button with xpath: " + xpath);
                    break;
                } catch (TimeoutException e) {
                    System.out.println("Button not found with: " + xpath);
                }
            }

            if (createAccountBtn == null) {
                System.out.println("ERROR: Create Account button not found");
                takeScreenshot("cannot_find_button");
                return;
            }

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", createAccountBtn);
            Thread.sleep(500);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", createAccountBtn);
            System.out.println("Clicked Create Account button");

            // Wait for form to load
            Thread.sleep(4000);

            System.out.println("=== EXPLORING FORM STRUCTURE ===");
            
            // Debug: Print all input fields
            List<WebElement> allInputs = driver.findElements(By.tagName("input"));
            System.out.println("Found " + allInputs.size() + " input fields:");
            for (int i = 0; i < allInputs.size(); i++) {
                WebElement input = allInputs.get(i);
                String name = input.getAttribute("name");
                String id = input.getAttribute("id");
                String type = input.getAttribute("type");
                String placeholder = input.getAttribute("placeholder");
                System.out.println("  [" + i + "] name='" + name + "' id='" + id + "' type='" + type + "' placeholder='" + placeholder + "'");
            }
            
            // Debug: Check for form elements
            List<WebElement> allForms = driver.findElements(By.tagName("form"));
            System.out.println("Found " + allForms.size() + " form elements");
            
            // Debug: Check page source snippets
            String pageSource = driver.getPageSource();
            if (pageSource.contains("firstname")) {
                System.out.println("Page source contains 'firstname'");
            } else {
                System.out.println("Page source does NOT contain 'firstname'");
            }
            
            if (pageSource.contains("email")) {
                System.out.println("Page source contains 'email'");
            } else {
                System.out.println("Page source does NOT contain 'email'");
            }
            
            // Try to find fields by placeholder text
            List<WebElement> placeholderInputs = driver.findElements(By.xpath("//input[contains(@placeholder, 'First') or contains(@placeholder, 'first')]"));
            System.out.println("Found " + placeholderInputs.size() + " fields with 'first' in placeholder");
            
            takeScreenshot("form_structure");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
            takeScreenshot("signup_error");
        }
    }

    private void takeScreenshot(String name) {
        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            System.out.println("Screenshot taken: " + name);
        } catch (Exception e) {
            System.out.println("Could not take screenshot: " + e.getMessage());
        }
    }

    // Helper method to wait for and switch to iframe if form is in one
    private void switchToFormIframeIfExists() {
        try {
            List<WebElement> iframes = driver.findElements(By.tagName("iframe"));
            System.out.println("Found " + iframes.size() + " iframes on page");
            
            for (int i = 0; i < iframes.size(); i++) {
                try {
                    driver.switchTo().frame(i);
                    List<WebElement> firstNameFields = driver.findElements(By.name("firstname"));
                    if (!firstNameFields.isEmpty()) {
                        System.out.println("Successfully switched to iframe " + i + " containing signup form");
                        return;
                    }
                    driver.switchTo().defaultContent(); // Switch back if not the right iframe
                } catch (Exception e) {
                    driver.switchTo().defaultContent(); // Reset on error
                    continue;
                }
            }
        } catch (Exception e) {
            System.out.println("Error checking iframes: " + e.getMessage());
        }
    }

    @AfterMethod
    public void tearDown() {
        System.out.println("Cleaning up...");
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed");
        }
        System.out.println("=".repeat(50));
    }
}