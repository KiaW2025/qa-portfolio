# MySLT Android Appium Tests

This QA project automates nine MySLT Android app screens with Appium, UiAutomator2, WebdriverIO, Mocha, and Chai. 
## Assignment coverage

The main suite, `test.js`, follows the nine scenarios.

| # | Scenario | What the script exercises |
| --- | --- | --- |
| 1 | Register | Opens registration and fills and submits the form when the input fields are available. |
| 2 | Login | Checks that the login controls are visible, enters local test account details, and taps Login. |
| 3 | Storage | Opens Digital Life, selects Storage, and checks for a Storage page marker. |
| 4 | Hot Devices | Opens Hot Devices using the available UI locator. |
| 5 | Fibre Connection Request | Selects Fibre under New and taps Buy Now to open the request flow. |
| 6 | Kaspersky | Opens the Kaspersky option from Digital Life. |
| 7 | Bill | Opens the Bill area from the app navigation. |
| 8 | PEO TV | Scrolls to find the PEO TV section and opens its details. |
| 9 | Complaints | Finds and opens the Complaints page. |

The tests use Android resource IDs and, where implemented, accessibility descriptions or visible text as fallback locators. Several scenarios capture the resulting screen as evidence. The login assertions check the controls before submission.

## Prerequisites

- Node.js 22.12 or later in the Node 22 LTS line and npm 10 or later.
- Java JDK 17 with `JAVA_HOME` configured.
- Android SDK and Platform-Tools with `ANDROID_HOME` configured and `adb` on your PATH.
- A physical Android phone with MySLT installed, developer options and USB debugging enabled, and the host authorized. Confirm that it appears as `device` in `adb devices`.
- An Appium server with a compatible UiAutomator2 driver. Appium Inspector is optional for looking up Android UI locators.

## Set up and run

1. Install the project dependencies from the repository root.

   ```powershell
   npm ci --legacy-peer-deps
   ```

   The lockfile includes Appium 2 and UiAutomator2 7, whose peer dependency requires Appium 3. The install flag preserves the existing lockfile. The tests connect to a separately started server. If you are setting one up for UiAutomator2 7, use the matching Appium 3 server.

   ```powershell
   npm install -g appium@3
   appium driver install uiautomator2@7.2.3
   appium driver list --installed
   ```

2. If you do not already have `appium.local.json`, copy [the blank template](appium.local.example.json) to that filename in the repository root. Fill in the device setting and the `mocha` values locally using an authorized test account. The main suite uses `devices.mocha`, the smoke script uses `devices.smoke`, and the separate WebdriverIO suite uses `devices.wdio` and the `wdio` values.

   ```powershell
   Copy-Item appium.local.example.json appium.local.json
   ```

3. With the phone connected, start Appium in a terminal and leave it running. The project connects to `http://127.0.0.1:4723/`.

   ```powershell
   adb devices
   appium --address 127.0.0.1 --port 4723
   ```

4. Run the tests from a second terminal at the repository root.

   ```powershell
   node run-test.js
   npm test
   ```

   `node run-test.js` checks that Appium can create and close a MySLT session. `npm test` runs the nine report scenarios. To load the suite without connecting to a device, run `npm test -- --dry-run`.

   To select one scenario, use a portion of its Mocha test title.

   ```powershell
   npm run test:single -- "02. Login Page"
   ```

   The app retains its state between sessions. For an individual screen test that requires sign-in, prepare the app in the required state before running it.

## Project files

| File | Purpose |
| --- | --- |
| [`test.js`](test.js) | Main Mocha suite for the nine report scenarios. |
| [`run-test.js`](run-test.js) | Appium connection smoke check. |
| [`wdio.conf.js`](wdio.conf.js) | Configuration for the separate WebdriverIO runner. |
| [`test/specs/myslt.spec.js`](test/specs/myslt.spec.js) | Separate suite that includes profile updates, payment, sign-out, and service requests. Run it with `npx wdio run ./wdio.conf.js` against an authorized test environment. It can submit forms and click Pay. |
| [`local-test-data.js`](local-test-data.js) | Loads device settings and test data from the local configuration. |
| [`appium.local.example.json`](appium.local.example.json) | Blank template for local settings. |

## Screenshots and private data

Both suites save screenshots to `screenshots/`. The main suite uses numbered filenames for the report scenarios and can save additional diagnostic images during navigation. The project do not display or log any private data, but the screenshots may contain sensitive information. 
