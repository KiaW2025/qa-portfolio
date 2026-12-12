// run-test.js
const { deviceName } = require('./local-test-data');
const { remote } = require('webdriverio');

async function runTest() {
    console.log('Starting test...');
    console.log('1. Connecting to Appium...');
    
    let driver;
    
    try {
        // Connect
        driver = await remote({
            capabilities: {
                platformName: 'Android',
                'appium:automationName': 'UiAutomator2',
                'appium:deviceName': deviceName('smoke'),
                'appium:appPackage': 'com.slt.selfcare',
                'appium:appActivity': 'com.slt.selfcare.SplashActivity',
                'appium:autoGrantPermissions': true,
                'appium:noReset': true
            },
            hostname: '127.0.0.1',
            port: 4723,
            path: '/'
        });
        
        console.log('2. Connected to device!');
        console.log('3. Waiting 5 seconds...');
        await driver.pause(5000);
        console.log('4. Test completed successfully!');
        
        await driver.deleteSession();
        console.log('5. Session closed');
        
    } catch (error) {
        console.error('Test failed:', error.message);
        console.log('\nTroubleshooting tips:');
        console.log('- Make sure Appium server is running (appium command)');
        console.log('- Check phone is connected (adb devices)');
        console.log('- Verify the app is installed');
        console.log('- Use Appium Inspector to find correct appActivity');
    }
}

runTest();