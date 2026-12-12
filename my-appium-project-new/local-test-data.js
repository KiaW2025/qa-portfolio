const fs = require('node:fs');
const path = require('node:path');

const configPath = path.join(__dirname, 'appium.local.json');
const localData = fs.existsSync(configPath) ? require(configPath) : {};

function deviceName(runner) {
    return localData.devices?.[runner] || 'Android';
}

function testValue(suite, section, field) {
    const value = localData[suite]?.[section]?.[field];
    if (typeof value !== 'string' || value.length === 0) {
        throw new Error('Set ' + [suite, section, field].join('.') +
            ' in appium.local.json using appium.local.example.json as a template.');
    }
    return value;
}

module.exports = { deviceName, testValue };
