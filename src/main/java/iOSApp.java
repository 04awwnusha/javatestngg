import io.appium.java_client.AppiumDriver;
//import io.appium.java_client.MobileBy;
//import io.appium.java_client.MobileElement;
//import io.appium.java_client.android.AndroidElement;
//import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.MutableCapabilities;



import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;

import org.testng.annotations.Test;

public class iOSApp {

    String userName = "akocur"; //Add username hereakocur
    String accessKey = "LT_hDo7eI6dWOpBuRc3dk0l1mOuE6L4c0pT8oaZwEtZKG5uWrx"; //Add accessKey here LT_hDo7eI6dWOpBuRc3dk0l1mOuE6L4c0pT8oaZwEtZKG5uWrx
    String app_id = "lt://APP101606341765978895230460";    //Enter your LambdaTest App ID at the place of lt://proverbial-android
    String grid_url = "mobile-hub.lambdatest.com";

    AppiumDriver driver;

    @Test
    @org.testng.annotations.Parameters(value = {"device", "version", "platform"})
    public void iOSApp1(String device, String version, String platform) throws MalformedURLException, InterruptedException {

       // DesiredCapabilities capabilities;
        try {
          //  capabilities = new DesiredCapabilities();
////
//
//
//            Map<String, Object> location = new HashMap<>();
//            location.put("lat", 3.111919447041581);
//            location.put("long", 101.66814107598773);
//
//            capabilities.setCapability("location", location);
//
//// Logging preferences (recommended approach)
//            LoggingPreferences logs = new LoggingPreferences();
//            logs.enable(LogType.BROWSER, Level.ALL);
//            logs.enable(LogType.DRIVER, Level.ALL);
//            logs.enable(LogType.SERVER, Level.ALL);
//
//            capabilities.setCapability("goog:loggingPrefs", logs);
//
//            capabilities.setCapability("app", "lt://APP1016044271765963726369800");
//            capabilities.setCapability("appId", "lt://APP1016044271765963726369800");
//            capabilities.setCapability("appiumLogs", true);
//            capabilities.setCapability("appiumVersion", "2.2.1");
//            capabilities.setCapability("autoAcceptAlerts", false);
//            capabilities.setCapability("autoDismissAlerts", false);
//            capabilities.setCapability("automationName", "XCuiTest");
//            capabilities.setCapability("build", "batch 2");
//            capabilities.setCapability("commandTimeouts", "120000");
//            capabilities.setCapability("console", "true");
//            capabilities.setCapability("deviceName", "iPhone 12 Mini");
//            capabilities.setCapability("device_viewport", "360 x 780");
//            capabilities.setCapability("devicelog", true);
//            capabilities.setCapability("enableNetworkThrottling", false);
//            capabilities.setCapability("enableWebviewDetailsCollection", false);
//            capabilities.setCapability("ensureWebviewsHavePages", false);
//            capabilities.setCapability("extendedDebuging", true);
//            capabilities.setCapability("headless", false);
//            capabilities.setCapability("hubVersion", "v3.6.7-merger");
//            capabilities.setCapability("idleTimeout", 600);
//            capabilities.setCapability("isAppAutomate", true);
//            capabilities.setCapability("isRealMobile", true);
//
//            capabilities.setCapability("mode", "cloud");
//            capabilities.setCapability("name", "demo-script-005");
//            capabilities.setCapability("nativeWebScreenshot", true);
//            capabilities.setCapability("network", false);
//            capabilities.setCapability("newCommandTimeout", "0");
//            //capabilities.setCapability  ("otherAppId",[]),
//            capabilities.setCapability("performance", false);
//            capabilities.setCapability("platform", "ios");
//            capabilities.setCapability("platformName", "ios");
//            capabilities.setCapability("platformVersion", "15");
//            capabilities.setCapability("project", "projectName");
//            capabilities.setCapability("projectName", "projectName");
//            capabilities.setCapability("resolution", "1080 x 2340 px");
//            capabilities.setCapability("timezone", "Kuching");
//            capabilities.setCapability("tunnel", false);
//            capabilities.setCapability("tunnelIdentifier", "");
//            capabilities.setCapability("user", "***********");
//            capabilities.setCapability("userAgent", "appium/10.0.0 (selenium/4.38.0 (java windows))");
//            capabilities.setCapability("version", "");
//            capabilities.setCapability("video", true);
//            capabilities.setCapability("visual", true);
//            capabilities.setCapability("w3c", true);
            MutableCapabilities capabilities = new MutableCapabilities();

            /* ---------- Location ---------- */
            /* ---------- LT Options ---------- */
            Map<String, Object> ltOptions = new HashMap<>();

            /* Location */
//            Map<String, Object> location = new HashMap<>();
//            location.put("lat", 3.111919447041581);
//            location.put("long", 101.66814107598773);
//            ltOptions.put("location", location);



            /* LambdaTest Metadata */
           // ltOptions.put("user", "***********");
            ltOptions.put("build", "batch 2");
            ltOptions.put("name", "demo-script-005");
            ltOptions.put("project", "projectName");
            ltOptions.put("projectName", "projectName");

            ltOptions.put("isRealMobile", true);
           ltOptions.put("isAppAutomate", true);
//            ltOptions.put("device_viewport", "360 x 780");
//            ltOptions.put("resolution", "1080 x 2340 px");
//            ltOptions.put("timezone", "Kuching");
            ltOptions.put("idleTimeout", 600);
            ltOptions.put("tunnel", false);
//            ltOptions.put("tunnelIdentifier", "");
            ltOptions.put("network", false);
            ltOptions.put("performance", false);
            ltOptions.put("visual", true);
            ltOptions.put("video", true);
            ltOptions.put("console", true);
            ltOptions.put("devicelog", true);
            ltOptions.put("appiumLogs", true);
            ltOptions.put("deviceName", device);
            ltOptions.put("platformVersion", version);
            ltOptions.put("platformName", platform);
            ltOptions.put ("autoAcceptAlerts", true);
            ltOptions.put ("iosLiveInteraction", true);
            ltOptions.put ("enablePasscode", "true");
            ltOptions.put("app", "lt://APP101606341765978895230460");
//            ltOptions.put("extendedDebuging", true);
//            ltOptions.put("hubVersion", "v3.6.7-merger");
//            ltOptions.put("version", "");
//            ltOptions.put("userAgent",
//                    "appium/10.0.0 (selenium/4.38.0 (java windows))");
            ltOptions.put("appiumVersion", "2.2.1");

            /* Attach LT Options */
            capabilities.setCapability("LT:options", ltOptions);

            /* ---------- Appium Capabilities ---------- */
//            capabilities.setCapability("app", "lt://APP1016044271765963726369800");
         capabilities.setCapability("appium:automationName", "XCUITest");
//            capabilities.setCapability("appium:deviceName", "iPhone 12 Mini");
//            capabilities.setCapability("appium:platformVersion", "15");
//            capabilities.setCapability("appium:newCommandTimeout", 0);
//            capabilities.setCapability("appium:commandTimeouts", "120000");
//            capabilities.setCapability("appium:autoAcceptAlerts", false);
//            capabilities.setCapability("appium:autoDismissAlerts", false);
//            capabilities.setCapability("appium:nativeWebScreenshot", true);
//            capabilities.setCapability("appium:ensureWebviewsHavePages", false);
//            capabilities.setCapability("appium:enableWebviewDetailsCollection", false);
//            capabilities.setCapability("appium:headless", false);

            /* ---------- Standard W3C ---------- */
          //  capabilities.setCapability("platformName", "iOS");


            /* ---------- Explicit W3C Flag ---------- */
           //
            //
            // capabilities.setCapability("w3c", true);


            String hub = "https://" + userName + ":" + accessKey + "@" + grid_url + "/wd/hub";
            driver = new AppiumDriver(new URL(hub), capabilities);

            WebDriverWait wait = new WebDriverWait(driver, (30));

            // Click "Sign Up"
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@value=\"Sign Up\"]")
            )).click();

            // Click phone number field and enter value
//            @Nullable WebElement phoneField = wait.until(ExpectedConditions.elementToBeClickable(
//                    By.xpath("//*[@value='12 345 6789']")
//            ));
//            phoneField.click();
//            phoneField.sendKeys("199067342");

            // Click "Continue"
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@value='Continue']")
            )).click();

            // Click "Log in" button
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@name='Log in' and @type='XCUIElementTypeButton']")
            )).click();

            // Optional static wait (only if absolutely required)
            Thread.sleep(120000); // 120 seconds

            driver.quit();
        }catch(Exception e)

    {
        e.printStackTrace();
    }
}
    }

