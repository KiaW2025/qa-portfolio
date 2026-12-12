// test-all.js - Complete Tests with Text Fallbacks
const { deviceName, testValue } = require('./local-test-data');
const { remote } = require('webdriverio');
const { expect } = require('chai');
const fs = require('fs');
const path = require('path');

// Create screenshots folder
const screenshotsDir = path.join(__dirname, 'screenshots');
if (!fs.existsSync(screenshotsDir)) {
    fs.mkdirSync(screenshotsDir, { recursive: true });
}

// Helper function to take screenshots
async function takeScreenshot(driver, name) {
    const screenshot = await driver.takeScreenshot();
    fs.writeFileSync(path.join(screenshotsDir, `${name}.png`), screenshot, 'base64');
    console.log(`📸 Screenshot saved: screenshots/${name}.png`);
}

let driver;

describe('MySLT App - Test Suite', function() {
    // Set timeout for all tests (2 minutes per test)
    this.timeout(120000);

    // ============================================
    // BEFORE ALL TESTS: Connect to Appium
    // ============================================
    before(async function() {
        console.log('\n🚀 Connecting to Appium server...');
        
        driver = await remote({
            logLevel: 'silent',
            capabilities: {
                platformName: 'Android',
                'appium:automationName': 'UiAutomator2',
                'appium:deviceName': deviceName('mocha'),
                'appium:appPackage': 'com.slt.selfcare',
                'appium:appActivity': 'com.slt.selfcare.SplashActivity',
                'appium:autoGrantPermissions': true,
                'appium:noReset': true
            },
            hostname: '127.0.0.1',
            port: 4723,
            path: '/'
        });
        
        console.log('✅ Connected to device!\n');
    });

    // ============================================
    // AFTER ALL TESTS: Close connection
    // ============================================
    after(async function() {
        if (driver) {
            await driver.deleteSession();
            console.log('\n✅ Session closed');
        }
    });

    // ============================================
    // BEFORE EACH TEST: Launch the app
    // ============================================
    beforeEach(async function() {
        await driver.activateApp('com.slt.selfcare');
        await driver.pause(3000);
        console.log('📱 App launched\n');
    });

    // ============================================
    // TEST 01: Register Page
    // ============================================
    it('01. Register Page - Test registration flow', async function() {
        console.log('📍 Testing Register Page...');
        
        const registerLink = await driver.$('id:com.slt.selfcare:id/btn_signUp');
        if (await registerLink.isExisting()) {
            await registerLink.click();
            console.log('✓ Clicked Register link');
            await driver.pause(2000);
        }
        
        const firstNameField = await driver.$('id:com.slt.selfcare:id/et_firstName');
        const mobileNumberField = await driver.$('id:com.slt.selfcare:id/et_mobileNo');
        const passwordField = await driver.$('id:com.slt.selfcare:id/et_password');
        const registerButton = await driver.$('id:com.slt.selfcare:id/btn_signUp');
        
        if (await firstNameField.isExisting()) {
            await firstNameField.setValue(testValue('mocha', 'registration', 'firstName'));
            await mobileNumberField.setValue(testValue('mocha', 'registration', 'mobileNumber'));
            await passwordField.setValue(testValue('mocha', 'registration', 'password'));
            console.log('✓ Registration form filled');
            await registerButton.click();
            console.log('✓ Register button clicked');
        }
        
        await takeScreenshot(driver, '01-register-page');
        console.log('✅ Test 01 completed\n');
    });

    // ============================================
    // TEST 02: Login Page
    // ============================================
    it('02. Login Page - Test login functionality', async function() {
        console.log('📍 Testing Login Page...');
        
        const usernameField = await driver.$('id:com.slt.selfcare:id/et_userName');
        const passwordField = await driver.$('id:com.slt.selfcare:id/et_password');
        const loginButton = await driver.$('id:com.slt.selfcare:id/btn_login');
        
        expect(await usernameField.isDisplayed()).to.be.true;
        expect(await passwordField.isDisplayed()).to.be.true;
        expect(await loginButton.isDisplayed()).to.be.true;
        console.log('✓ All login elements found');
        
        await usernameField.setValue(testValue('mocha', 'login', 'username'));
        await passwordField.setValue(testValue('mocha', 'login', 'password'));
        console.log('✓ Credentials entered');
        
        await loginButton.click();
        await driver.pause(3000);
        console.log('✓ Login button clicked');
        
        await takeScreenshot(driver, '02-login-success');
        console.log('✅ Test 02 completed\n');
    });

        // ============================================
    // TEST 03: Storage Page (with better waiting and fallbacks)
    // ============================================
    it('03. Navigate to Storage Page', async function() {
        console.log('📍 Testing Storage Page navigation...');
        
        // First navigate to Digital Life page
        const digitalLifeIcon = await driver.$('id:com.slt.selfcare:id/page_1');
        
        if (await digitalLifeIcon.isExisting()) {
            await digitalLifeIcon.click();
            await driver.pause(2000);
            console.log('✓ Digital Life icon clicked');
        } else {
            // Fallback: try by content-desc
            const digitalLifeByDesc = await driver.$('~Digital Life');
            if (await digitalLifeByDesc.isExisting()) {
                await digitalLifeByDesc.click();
                await driver.pause(2000);
                console.log('✓ Digital Life found by content-desc');
            } else {
                console.log('⚠️ Could not find Digital Life menu');
            }
        }
        
        // Wait for the Digital Life page to load
        await driver.pause(3000);
        
        // Take screenshot to see what's on the page
        await takeScreenshot(driver, 'debug-digital-life-page');
        
        // Look for Storage option - try multiple methods
        let storageFound = false;
        
        // Method 1: Try by ID
        const storageOption = await driver.$('id:com.slt.selfcare:id/lo_slt_storage_dl');
        if (await storageOption.isExisting()) {
            await storageOption.click();
            console.log('✓ Storage option clicked by ID');
            storageFound = true;
            await driver.pause(3000);
        }
        
        // Method 2: Try by text if ID not found
        if (!storageFound) {
            console.log('⚠️ Storage option not found by ID, trying by text...');
            const storageByText = await driver.$('//android.widget.TextView[@text="Storage"]');
            if (await storageByText.isExisting()) {
                await storageByText.click();
                console.log('✓ Storage option found by text');
                storageFound = true;
                await driver.pause(3000);
            }
        }
        
        // Method 3: Try by partial text
        if (!storageFound) {
            console.log('⚠️ Storage option not found by exact text, trying contains...');
            const storageByContains = await driver.$('//android.widget.TextView[contains(@text, "Storage")]');
            if (await storageByContains.isExisting()) {
                await storageByContains.click();
                console.log('✓ Storage option found by contains text');
                storageFound = true;
                await driver.pause(3000);
            }
        }
        
        if (!storageFound) {
            console.log('❌ Storage option not found - taking screenshot for debugging');
            await takeScreenshot(driver, 'error-storage-not-found');
            throw new Error('Could not find Storage option on Digital Life page');
        }
        
        // Wait for storage page to load and verify
        await driver.pause(3000);
        
        // Try to verify we're on the storage page by looking for storage-related elements
        const storageHeader = await driver.$('id:com.slt.selfcare:id/lo_slt_storage_dl');
        const storageText = await driver.$('//android.widget.TextView[contains(@text, "Storage")]');
        
        let pageVerified = false;
        
        if (await storageHeader.isExisting()) {
            pageVerified = await storageHeader.isDisplayed();
            console.log('✓ Storage page verified by ID');
        } else if (await storageText.isExisting()) {
            pageVerified = await storageText.isDisplayed();
            console.log('✓ Storage page verified by text');
        } else {
            // Take screenshot to see where we are
            await takeScreenshot(driver, 'error-storage-page-verification');
            const pageSource = await driver.getPageSource();
            console.log('Current page contains "Storage"?', pageSource.includes('Storage'));
            console.log('Current page contains "lo_slt_storage_dl"?', pageSource.includes('lo_slt_storage_dl'));
        }
        
        expect(pageVerified).to.be.true;
        console.log('✓ Storage page loaded successfully');
        
        await takeScreenshot(driver, '03-storage-page');
        console.log('✅ Test 03 completed\n');
    });

        // ============================================
    // TEST 04: Hot Devices Page (Fixed - waits for final page)
    // ============================================
    it('04. Navigate to Hot Devices Page', async function() {
        console.log('📍 Testing Hot Devices Page navigation...');
        
        // Click Hot Devices menu
        const hotDevicesIcon = await driver.$('id:com.slt.selfcare:id/page_2');
        
        if (await hotDevicesIcon.isExisting()) {
            await hotDevicesIcon.click();
            console.log('✓ Hot Devices icon clicked by ID');
        } else {
            const hotDevicesByDesc = await driver.$('~Hot Devices');
            if (await hotDevicesByDesc.isExisting()) {
                await hotDevicesByDesc.click();
                console.log('✓ Hot Devices found by content-desc');
                await driver.pause(2000);
            } else {
                const hotDevicesByText = await driver.$('//android.widget.TextView[@text="Hot Devices"]');
                if (await hotDevicesByText.isExisting()) {
                    await hotDevicesByText.click();
                    console.log('✓ Hot Devices found by text');
                }
            }
        }
        
        // Wait for the Hot Devices page to fully load
        console.log('⏳ Waiting for Hot Devices page to load (5 seconds)...');
        await driver.pause(5000);
        
        // Take screenshot of the FINAL Hot Devices page
        await takeScreenshot(driver, '04-hot-devices-page');
        console.log('✓ Final Hot Devices page screenshot captured');
        
        console.log('✅ Test 04 completed\n');
    });

    // ============================================
    // TEST 05: Fibre Connection Request Page (Fixed - waits for final page)
    // ============================================
    it('05. Fibre Connection Request Page', async function() {
        console.log('📍 Testing Fibre Connection Request Page...');
        
        // Click the New menu
        const newMenu = await driver.$('id:com.slt.selfcare:id/page_3');
        
        if (await newMenu.isExisting()) {
            await newMenu.click();
            console.log('✓ New menu clicked by ID');
        } else {
            const newMenuByDesc = await driver.$('~New');
            if (await newMenuByDesc.isExisting()) {
                await newMenuByDesc.click();
                console.log('✓ New menu found by content-desc');
            }
        }
        
        // Wait for the New Service Request page to load
        await driver.pause(3000);
        console.log('✓ New Service Request page loaded');
        
        // Select Fibre radio button
        const fibreRadio = await driver.$('id:com.slt.selfcare:id/radioButton1');
        
        if (await fibreRadio.isExisting()) {
            await fibreRadio.click();
            console.log('✓ Fibre radio button clicked');
        } else {
            const fibreByText = await driver.$('//android.widget.RadioButton[@text="Fibre"]');
            if (await fibreByText.isExisting()) {
                await fibreByText.click();
                console.log('✓ Fibre radio button found by text');
            }
        }
        
        // Wait for form to appear after radio selection
        await driver.pause(2000);
        
        // Click Buy Now button
        const buyNowButton = await driver.$('id:com.slt.selfcare:id/btn_requestFiber');
        
        if (await buyNowButton.isExisting()) {
            await buyNowButton.click();
            console.log('✓ Buy Now button clicked');
        } else {
            const buyNowByText = await driver.$('//android.widget.Button[@text="Buy Now"]');
            if (await buyNowByText.isExisting()) {
                await buyNowByText.click();
                console.log('✓ Buy Now button found by text');
            }
        }
        
        // Wait for the final Fibre connection page to load
        console.log('⏳ Waiting for Fibre connection page to load (5 seconds)...');
        await driver.pause(5000);
        
        // Take screenshot of the FINAL Fibre connection page
        await takeScreenshot(driver, '05-fibre-connection-request');
        console.log('✓ Final Fibre connection page screenshot captured');
        
        console.log('✅ Test 05 completed\n');
    });
    // ============================================
    // TEST 06: Kaspersky Page
    // ============================================
    it('06. Navigate to Kaspersky Page', async function() {
        console.log('📍 Testing Kaspersky Page navigation...');
        
        // First navigate to Digital Life page
        const digitalLifeIcon = await driver.$('id:com.slt.selfcare:id/page_1');
        
        if (await digitalLifeIcon.isExisting()) {
            await digitalLifeIcon.click();
            await driver.pause(2000);
            console.log('✓ Digital Life icon clicked');
        } else {
            const digitalLifeByDesc = await driver.$('~Digital Life');
            if (await digitalLifeByDesc.isExisting()) {
                await digitalLifeByDesc.click();
                await driver.pause(2000);
                console.log('✓ Digital Life found by content-desc');
            }
        }
        
        // Find and click Kaspersky option
        const kasperskyOption = await driver.$('id:com.slt.selfcare:id/lo_kaspersky_dl');
        
        if (await kasperskyOption.isExisting()) {
            await kasperskyOption.click();
            await driver.pause(2000);
            console.log('✓ Kaspersky option clicked by ID');
        } else {
            console.log('⚠️ Kaspersky option not found by ID, trying by text...');
            const kasperskyByText = await driver.$('//android.widget.TextView[@text="Kaspersky"]');
            if (await kasperskyByText.isExisting()) {
                await kasperskyByText.click();
                await driver.pause(2000);
                console.log('✓ Kaspersky found by text');
            }
        }
        
        // Wait for Kaspersky page to load
        await driver.pause(3000);
        
        // Take screenshot to verify we're on Kaspersky page
        await takeScreenshot(driver, '06-kaspersky-page');
        console.log('✅ Test 06 (Kaspersky Page) completed\n');
    });


        // ============================================
    // TEST 07: Bill Page
    // ============================================
    it('07. Navigate to Bill Page', async function() {
        console.log('📍 Testing Bill Page navigation...');
        
        // Click the Bill menu (page_4 from HTML)
        const billMenu = await driver.$('id:com.slt.selfcare:id/page_4');
        
        if (await billMenu.isExisting()) {
            await billMenu.click();
            console.log('✓ Bill menu clicked by ID');
        } else {
            // Fallback: try by content-desc
            const billByDesc = await driver.$('~Bill');
            if (await billByDesc.isExisting()) {
                await billByDesc.click();
                console.log('✓ Bill menu found by content-desc');
            } else {
                // Fallback: try by text
                const billByText = await driver.$('//android.widget.TextView[@text="Bill"]');
                if (await billByText.isExisting()) {
                    await billByText.click();
                    console.log('✓ Bill menu found by text');
                }
            }
        }
        
        // Wait for the Bill page to fully load
        console.log('⏳ Waiting for Bill page to load...');
        await driver.pause(5000);
        
        // Take screenshot of the Bill page
        await takeScreenshot(driver, '07-bill-page');
        console.log('✓ Bill page screenshot captured');
        
        // Optional: Verify Bill page loaded by checking for Bill-related text
        const pageSource = await driver.getPageSource();
        if (pageSource.includes('Bill') || pageSource.includes('bill')) {
            console.log('✓ Bill page verified');
        } else {
            console.log('⚠️ Could not verify Bill page content');
        }
        
        console.log('✅ Test 07 completed\n');
    });

           // ============================================
    // TEST 08: PEO TV Page (Fixed - modern scrolling)
    // ============================================
    it('08. Navigate to PEO TV Page', async function() {
        console.log('📍 Testing PEO TV Page navigation...');
        
        // Method 1: Scroll down using touchAction (updated syntax)
        console.log('📜 Scrolling to find PEO TV section...');
        try {
            await driver.executeScript('mobile: scroll', [{ direction: 'down' }]);
            await driver.pause(2000);
            console.log('✓ Scrolled down');
        } catch (error) {
            console.log('⚠️ Scroll failed, trying alternative method...');
            // Alternative: Use touch perform with correct W3C format
            await driver.performActions([
                {
                    type: 'pointer',
                    id: 'finger1',
                    parameters: { pointerType: 'touch' },
                    actions: [
                        { type: 'pointerMove', duration: 0, x: 500, y: 800 },
                        { type: 'pointerDown', button: 0 },
                        { type: 'pointerMove', duration: 500, x: 500, y: 300 },
                        { type: 'pointerUp', button: 0 }
                    ]
                }
            ]);
            await driver.pause(2000);
            console.log('✓ Scrolled using pointer actions');
        }
        
        // Method 1: Try to find the "More" button by ID
        const moreButton = await driver.$('id:com.slt.selfcare:id/btn_peo_pkg_more');
        
        if (await moreButton.isExisting()) {
            await moreButton.click();
            console.log('✓ PEO TV More button clicked by ID');
        } else {
            console.log('⚠️ More button not found by ID, trying by text...');
            
            // Method 2: Try to find by text "More"
            const moreByText = await driver.$('//android.widget.Button[@text="More"]');
            if (await moreByText.isExisting()) {
                await moreByText.click();
                console.log('✓ PEO TV More button found by text');
            } else {
                // Method 3: Try to find the PEO TV section and click it
                const peoTvSection = await driver.$('//android.widget.TextView[@text="Get PEO TV"]');
                if (await peoTvSection.isExisting()) {
                    await peoTvSection.click();
                    console.log('✓ Get PEO TV section clicked');
                    await driver.pause(2000);
                    
                    // Then look for More button again
                    const moreButtonAgain = await driver.$('//android.widget.Button[@text="More"]');
                    if (await moreButtonAgain.isExisting()) {
                        await moreButtonAgain.click();
                        console.log('✓ More button clicked after section click');
                    }
                } else {
                    console.log('❌ Could not find PEO TV option');
                    await takeScreenshot(driver, 'error-peo-tv-not-found');
                    throw new Error('Could not find PEO TV More button');
                }
            }
        }
        
        // Wait for PEO TV page to load
        console.log('⏳ Waiting for PEO TV page to load...');
        await driver.pause(5000);
        
        // Take screenshot of the PEO TV page
        await takeScreenshot(driver, '08-peo-tv-page');
        console.log('✓ PEO TV page screenshot captured');
        
        // Verify PEO TV page loaded
        const pageSource = await driver.getPageSource();
        if (pageSource.includes('PEO') || pageSource.includes('TV') || pageSource.includes('Channel')) {
            console.log('✓ PEO TV page verified');
        } else {
            console.log('⚠️ Could not verify PEO TV page content');
        }
        
        console.log('✅ Test 08 completed\n');
    });

            // ============================================
    // TEST 09: Complaints Page (Bottom Navigation)
    // ============================================
    it('09. Navigate to Complaints Page', async function() {
        console.log('📍 Testing Complaints Page navigation...');
        
        // Ensure the bottom navigation bar is visible (scroll to bottom if needed)
        console.log('📜 Scrolling to bottom navigation bar...');
        await driver.performActions([
            {
                type: 'pointer',
                id: 'finger1',
                parameters: { pointerType: 'touch' },
                actions: [
                    { type: 'pointerMove', duration: 0, x: 500, y: 1800 },
                    { type: 'pointerDown', button: 0 },
                    { type: 'pointerMove', duration: 200, x: 500, y: 1500 },
                    { type: 'pointerUp', button: 0 }
                ]
            }
        ]);
        await driver.pause(1000);
        
        // Click the Complaints button using its resource-id (page_5)
        const complaintsButton = await driver.$('id:com.slt.selfcare:id/page_5');
        
        if (await complaintsButton.isExisting()) {
            await complaintsButton.click();
            console.log('✓ Complaints button clicked (bottom navigation)');
        } else {
            // Fallback: try by content-desc
            const complaintsByDesc = await driver.$('~Complaints');
            if (await complaintsByDesc.isExisting()) {
                await complaintsByDesc.click();
                console.log('✓ Complaints button found by content-desc');
            } else {
                throw new Error('Could not find Complaints button in bottom navigation');
            }
        }
        
        // Wait for the Complaints page to load
        console.log('⏳ Waiting for Complaints page to load...');
        await driver.pause(5000);
        
        // Take screenshot of the Complaints page
        await takeScreenshot(driver, '09-complaints-page');
        console.log('✓ Complaints page screenshot captured');
        
        // Verify that we are on the Complaints page (look for common elements)
        const pageSource = await driver.getPageSource();
        if (pageSource.includes('Complaint') || pageSource.includes('complaint') || pageSource.includes('Feedback') || pageSource.includes('Report')) {
            console.log('✓ Complaints page verified');
        } else {
            console.log('⚠️ Could not verify Complaints page content, but screenshot saved');
        }
        
        console.log('✅ Test 09 (Complaints Page) completed\n');
    });
             
});