// test/specs/myslt.spec.js
const { testValue } = require('../../local-test-data');
// Complete Test Suite for MySLT App - 9 Pages

describe('MySLT App - Complete Test Suite (9 Pages)', () => {
    
    // This runs before each test - makes sure app is open
    beforeEach(async () => {
        await driver.activateApp('com.slt.selfcare');
        await driver.pause(3000);
        console.log('✅ App launched successfully');
    });

    // Helper function to take screenshots
    async function takeScreenshot(name) {
        const screenshot = await driver.takeScreenshot();
        const fs = require('fs');
        const path = require('path');
        const screenshotPath = path.join(__dirname, '../../screenshots', `${name}.png`);
        
        // Create screenshots folder if it doesn't exist
        const screenshotsDir = path.join(__dirname, '../../screenshots');
        if (!fs.existsSync(screenshotsDir)) {
            fs.mkdirSync(screenshotsDir, { recursive: true });
        }
        
        fs.writeFileSync(screenshotPath, screenshot, 'base64');
        console.log(`📸 Screenshot saved: screenshots/${name}.png`);
    }

    // ============================================
    // TEST 01: Register Page (PDF Page 12)
    // ============================================
    it('01. Register Page - Test registration flow', async () => {
        console.log('📍 Testing Register Page...');
        
        // Look for Register link/button
        const registerLink = await driver.$('id:com.slt.selfcare:id/register_link');
        if (await registerLink.isExisting()) {
            await registerLink.click();
            console.log('Clicked Register link');
        }
        
        await driver.pause(2000);
        
        // IMPORTANT: Replace these IDs with your actual resource-ids from Appium Inspector
        const fullNameField = await driver.$('id:com.slt.selfcare:id/full_name');
        const mobileNumberField = await driver.$('id:com.slt.selfcare:id/mobile_number');
        const emailField = await driver.$('id:com.slt.selfcare:id/email');
        const registerButton = await driver.$('id:com.slt.selfcare:id/register_button');
        
        if (await fullNameField.isExisting()) {
            await fullNameField.setValue(testValue('wdio', 'registration', 'fullName'));
            await mobileNumberField.setValue(testValue('wdio', 'registration', 'mobileNumber'));
            await emailField.setValue(testValue('wdio', 'registration', 'email'));
            console.log('Registration form filled');
            await registerButton.click();
            console.log('Register button clicked');
        }
        
        await takeScreenshot('01-register-page');
        console.log('✅ Test 01 (Register Page) completed');
    });

    // ============================================
    // TEST 02: Login Page (PDF Page 13)
    // ============================================
    it('02. Login Page - Test login functionality', async () => {
        console.log('📍 Testing Login Page...');
        
        // IMPORTANT: Replace these IDs with your actual resource-ids from Appium Inspector
        const usernameField = await driver.$('id:com.slt.selfcare:id/et_userName');
        const passwordField = await driver.$('id:com.slt.selfcare:id/et_password');
        const loginButton = await driver.$('id:com.slt.selfcare:id/btn_login');
        
        // Check if elements exist
        const isUsernameDisplayed = await usernameField.isDisplayed();
        const isPasswordDisplayed = await passwordField.isDisplayed();
        const isLoginDisplayed = await loginButton.isDisplayed();
        
        console.log(`Username field visible: ${isUsernameDisplayed}`);
        console.log(`Password field visible: ${isPasswordDisplayed}`);
        console.log(`Login button visible: ${isLoginDisplayed}`);
        
        // Enter credentials
        await usernameField.setValue(testValue('wdio', 'login', 'username'));
        await passwordField.setValue(testValue('wdio', 'login', 'password'));
        console.log('Credentials entered');
        
        // Click login
        await loginButton.click();
        await driver.pause(3000);
        console.log('Login button clicked');
        
        await takeScreenshot('02-login-success');
        console.log('✅ Test 02 (Login Page) completed');
    });

    // ============================================
    // TEST 03: Navigate to Storage Page (PDF Page 14)
    // ============================================
    it('03. Navigate to Storage Page', async () => {
        console.log('📍 Testing Storage Page navigation...');
        
        // IMPORTANT: Replace these IDs with your actual resource-ids
        const storageIcon = await driver.$('id:com.slt.selfcare:id/storage_icon');
        
        if (await storageIcon.isExisting()) {
            await storageIcon.click();
            await driver.pause(2000);
            console.log('Storage icon clicked');
        }
        
        // Verify storage page loaded
        const storageHeader = await driver.$('id:com.slt.selfcare:id/storage_header');
        const isStoragePage = await storageHeader.isDisplayed();
        console.log(`Storage page loaded: ${isStoragePage}`);
        
        await takeScreenshot('03-storage-page');
        console.log('✅ Test 03 (Storage Page) completed');
    });

    // ============================================
    // TEST 04: Profile Update Test (PDF Page 15)
    // ============================================
    it('04. Profile Update Test', async () => {
        console.log('📍 Testing Profile Update...');
        
        // IMPORTANT: Replace these IDs with your actual resource-ids
        const profileIcon = await driver.$('id:com.slt.selfcare:id/profile_icon');
        await profileIcon.click();
        await driver.pause(2000);
        console.log('Profile icon clicked');
        
        const editButton = await driver.$('id:com.slt.selfcare:id/edit_profile_button');
        await editButton.click();
        await driver.pause(1000);
        console.log('Edit button clicked');
        
        // Update profile fields
        const firstNameField = await driver.$('id:com.slt.selfcare:id/first_name');
        const lastNameField = await driver.$('id:com.slt.selfcare:id/last_name');
        
        await firstNameField.clearValue();
        await firstNameField.setValue(testValue('wdio', 'profile', 'firstName'));
        await lastNameField.clearValue();
        await lastNameField.setValue(testValue('wdio', 'profile', 'lastName'));
        console.log('Profile details updated');
        
        const saveButton = await driver.$('id:com.slt.selfcare:id/save_button');
        await saveButton.click();
        await driver.pause(2000);
        console.log('Save button clicked');
        
        await takeScreenshot('04-profile-updated');
        console.log('✅ Test 04 (Profile Update) completed');
    });

    // ============================================
    // TEST 05: Connection Request Page (PDF Page 16)
    // ============================================
    it('05. Connection Request Page', async () => {
        console.log('📍 Testing Connection Request Page...');
        
        // IMPORTANT: Replace these IDs with your actual resource-ids
        const connectionRequestMenu = await driver.$('id:com.slt.selfcare:id/connection_request_menu');
        await connectionRequestMenu.click();
        await driver.pause(2000);
        console.log('Connection Request menu clicked');
        
        const recipientNumber = await driver.$('id:com.slt.selfcare:id/recipient_number');
        const submitButton = await driver.$('id:com.slt.selfcare:id/submit_request');
        
        await recipientNumber.setValue(testValue('wdio', 'connectionRequest', 'recipientNumber'));
        console.log('Recipient number entered');
        
        await submitButton.click();
        await driver.pause(2000);
        console.log('Submit button clicked');
        
        await takeScreenshot('05-connection-request');
        console.log('✅ Test 05 (Connection Request Page) completed');
    });

    // ============================================
    // TEST 06: Payment Page (PDF Page 17)
    // ============================================
    it('06. Navigate Payment Page & Fill Payment Details', async () => {
        console.log('📍 Testing Payment Page...');
        
        // IMPORTANT: Replace these IDs with your actual resource-ids
        const paymentMenu = await driver.$('id:com.slt.selfcare:id/payment_menu');
        await paymentMenu.click();
        await driver.pause(2000);
        console.log('Payment menu clicked');
        
        const amountField = await driver.$('id:com.slt.selfcare:id/amount');
        const cardNumberField = await driver.$('id:com.slt.selfcare:id/card_number');
        const expiryField = await driver.$('id:com.slt.selfcare:id/expiry_date');
        const cvvField = await driver.$('id:com.slt.selfcare:id/cvv');
        const payButton = await driver.$('id:com.slt.selfcare:id/pay_button');
        
        await amountField.setValue('500');
        await cardNumberField.setValue(testValue('wdio', 'payment', 'cardNumber'));
        await expiryField.setValue(testValue('wdio', 'payment', 'expiry'));
        await cvvField.setValue(testValue('wdio', 'payment', 'cvv'));
        console.log('Payment details filled');
        
        await payButton.click();
        await driver.pause(3000);
        console.log('Pay button clicked');
        
        await takeScreenshot('06-payment-page');
        console.log('✅ Test 06 (Payment Page) completed');
    });

    // ============================================
    // TEST 07: Sign Out Page Test (PDF Page 18)
    // ============================================
    it('07. Sign Out Page Test', async () => {
        console.log('📍 Testing Sign Out...');
        
        // IMPORTANT: Replace these IDs with your actual resource-ids
        const menuDrawer = await driver.$('id:com.slt.selfcare:id/menu_drawer');
        await menuDrawer.click();
        await driver.pause(1000);
        console.log('Menu drawer opened');
        
        const signOutOption = await driver.$('id:com.slt.selfcare:id/sign_out_option');
        await signOutOption.click();
        await driver.pause(1000);
        console.log('Sign Out option clicked');
        
        // Handle confirmation dialog
        const confirmSignOut = await driver.$('id:android:id/button1');
        if (await confirmSignOut.isExisting()) {
            await confirmSignOut.click();
            console.log('Confirmed sign out');
        }
        
        await takeScreenshot('07-signout');
        console.log('✅ Test 07 (Sign Out) completed');
    });

    // ============================================
    // TEST 08: 4G LTE New Service Request (PDF Page 19)
    // ============================================
    it('08. 4G LTE New Service Request', async () => {
        console.log('📍 Testing 4G LTE Service Request...');
        
        // IMPORTANT: Replace these IDs with your actual resource-ids
        const servicesMenu = await driver.$('id:com.slt.selfcare:id/services_menu');
        await servicesMenu.click();
        await driver.pause(2000);
        console.log('Services menu clicked');
        
        const lte4GOption = await driver.$('id:com.slt.selfcare:id/lte_4g_option');
        await lte4GOption.click();
        await driver.pause(1000);
        console.log('4G LTE option selected');
        
        const firstName = await driver.$('id:com.slt.selfcare:id/first_name');
        const lastName = await driver.$('id:com.slt.selfcare:id/last_name');
        const mobileNumber = await driver.$('id:com.slt.selfcare:id/mobile_number');
        const nicField = await driver.$('id:com.slt.selfcare:id/nic');
        const submitRequest = await driver.$('id:com.slt.selfcare:id/submit_request');
        
        await firstName.setValue(testValue('wdio', 'lteRequest', 'firstName'));
        await lastName.setValue(testValue('wdio', 'lteRequest', 'lastName'));
        await mobileNumber.setValue(testValue('wdio', 'lteRequest', 'mobileNumber'));
        await nicField.setValue(testValue('wdio', 'lteRequest', 'nic'));
        console.log('4G LTE service request form filled');
        
        await submitRequest.click();
        await driver.pause(2000);
        console.log('Submit request clicked');
        
        await takeScreenshot('08-4g-lte-request');
        console.log('✅ Test 08 (4G LTE Service Request) completed');
    });

    // ============================================
    // TEST 09: Megaline New Service Request (PDF Page 20)
    // ============================================
    it('09. Megaline New Service Request', async () => {
        console.log('📍 Testing Megaline Service Request...');
        
        // IMPORTANT: Replace these IDs with your actual resource-ids
        const servicesMenu = await driver.$('id:com.slt.selfcare:id/services_menu');
        await servicesMenu.click();
        await driver.pause(2000);
        console.log('Services menu clicked');
        
        const megalineOption = await driver.$('id:com.slt.selfcare:id/megaline_option');
        await megalineOption.click();
        await driver.pause(1000);
        console.log('Megaline option selected');
        
        const megalineRadioButton = await driver.$('id:com.slt.selfcare:id/megaline_radio');
        if (await megalineRadioButton.isExisting()) {
            await megalineRadioButton.click();
            console.log('Megaline Radio Button found and clicked');
        }
        
        const firstName = await driver.$('id:com.slt.selfcare:id/first_name');
        const lastName = await driver.$('id:com.slt.selfcare:id/last_name');
        const mobileNumber = await driver.$('id:com.slt.selfcare:id/mobile_number');
        const nicField = await driver.$('id:com.slt.selfcare:id/nic');
        const submitRequest = await driver.$('id:com.slt.selfcare:id/submit_request');
        
        await firstName.setValue(testValue('wdio', 'megalineRequest', 'firstName'));
        await lastName.setValue(testValue('wdio', 'megalineRequest', 'lastName'));
        await mobileNumber.setValue(testValue('wdio', 'megalineRequest', 'mobileNumber'));
        await nicField.setValue(testValue('wdio', 'megalineRequest', 'nic'));
        console.log('Megaline service request form filled');
        
        await submitRequest.click();
        await driver.pause(2000);
        console.log('Submit request clicked');
        
        await takeScreenshot('09-megaline-request');
        console.log('✅ Test 09 (Megaline Service Request) completed');
    });
});