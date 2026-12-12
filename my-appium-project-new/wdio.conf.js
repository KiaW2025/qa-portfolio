// wdio.conf.js
const { deviceName } = require('./local-test-data');
exports.config = {
    framework: 'mocha',
    mochaOpts: {
        timeout: 60000,
        ui: 'bdd'
    },
    
    specs: ['./test/specs/**/*.js'],
    
    waitforTimeout: 10000,
    connectionRetryTimeout: 120000,
    connectionRetryCount: 3,
    
    reporters: ['spec'],
    
    // IMPORTANT: Disable TypeScript auto-loading
    autoCompileOpts: {
        autoCompile: false
    },
    
    services: [],
    
    capabilities: [{
        platformName: 'Android',
        'appium:automationName': 'UiAutomator2',
        'appium:deviceName': deviceName('wdio'),
        'appium:appPackage': 'com.slt.selfcare',
        'appium:appActivity': 'com.slt.selfcare.SplashActivity',
        'appium:autoGrantPermissions': true,
        'appium:noReset': true
    }],
    
    logLevel: 'silent',
    hostname: '127.0.0.1',
    port: 4723,
    path: '/'
};