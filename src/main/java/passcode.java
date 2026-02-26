//import io.appium.java_client.AppiumDriver;
//import io.appium.java_client.MobileBy;
//import org.openqa.selenium.MutableCapabilities;
//
//import java.net.MalformedURLException;
//import java.net.URL;
//import java.time.Duration;
//import java.util.Arrays;
//import java.util.HashMap;
//import java.util.Map;
//
//import org.openqa.selenium.interactions.Pause;
//import org.openqa.selenium.interactions.PointerInput;
//import org.openqa.selenium.interactions.Sequence;
//import org.testng.annotations.Parameters;
//import org.testng.annotations.Test;
//
//public class passcode {
//
//   // String app_id = "lt://APP10160311521769659590720514";
//    String app_id = "lt://APP1016055391770563208413812";
//   // String grid_url = "mobile-hub.lambdatest.com";
//
//    AppiumDriver driver;
//
//    @Test
//    @Parameters({"device", "version", "platform"})
//    public void iOSApp1(String device, String version, String platform)
//            throws MalformedURLException {
//
//        try {
//            MutableCapabilities capabilities = new MutableCapabilities();
//
//            Map<String, Object> ltOptions = new HashMap<>();
//            ltOptions.put("deviceName", device);
//            ltOptions.put("platformName", platform);
//            ltOptions.put("platformVersion", version);
//            ltOptions.put("isRealMobile", true);
//            ltOptions.put("app", app_id);
//            ltOptions.put("build", "Sample Test by Anusha");
//            ltOptions.put("name", "ManualEnrollmentTest");
//            ltOptions.put("w3c", true);
//          //  ltOptions.put  ("automationName", "UiAutomator2");
//           // ltOptions.put("idleTimeout", 900);
//           // ltOptions.put("appiumLogs", true);
//        //    ltOptions.put("appiumVersion", "2.2.1");
//           // ltOptions.put("autoAcceptAlerts", true);
//           // ltOptions.put("autoGrantPermissions", true);
//          //  ltOptions.put("console", false);
//            ltOptions.put("devicelog", true);
//           // ltOptions.put("enableNetworkThrottling", false);
//           // ltOptions.put("isAppAutomate", true);
//            ltOptions.put("network", false);
//            //ltOptions.put("tunnel", false);
//            ltOptions.put("video", true);
//            ltOptions.put("visual", false);
//            ltOptions.put("idleTimeout", 600);
//             ltOptions.put( "iosLiveInteraction", true);
//          //   ltOptions.put("uninstallBuildIfDifferentVersion", true);
//             //ltOptions.put("excludePlatformVersion", "17.6.1");
//          //  ltOptions.put("tunnel","true")  ;
//
//           // ltOptions.put(  "tunnelName", "344e2eef-30a3-4ec9-a536-fcd76fbb62ba");
//
//        //    capabilities.setCapability("deviceName", "Pixel 9 Pro XL");
//            ltOptions.put("appiumVersion", "2.2.1");
//            ltOptions.put("privateCloud", "true");
//            ltOptions.put("udid", "00008150-0016712C3640401C");
//           // capabilities.setCapability("platformVersion", "platform");
//            capabilities.setCapability("lt:options", ltOptions);
//            String hub = "https://anushamlambdatest:LT_kLflWTxb21WkWnphJnPSSm7wbZhR3CiBk8EtsCOYi9lDtc2@mobile-hub.lambdatest.com/wd/hub";
//
//
//            driver = new AppiumDriver(new URL(hub), capabilities);
//
//            Thread.sleep(120000);
//
////
//
////            Map<String, Object> args = new HashMap<>();
////            args.put("direction", "up");
////
////            driver.executeScript("mobile: swipe", args);
//
//
//
//
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
//
//
//
//
//
import org.openqa.selenium.Keys;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import io.appium.java_client.android.AndroidDriver;
//import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class passcode {

    String app_id = "lt://APP10160171061771838171379295";    //ios
  //String app_id = "stock";
    AppiumDriver driver;

    @Test
    @Parameters({"device", "version", "platform"})
    public void iOSApp1(String device, String version, String platform)
            throws MalformedURLException {

        MutableCapabilities capabilities = new MutableCapabilities();

        // LambdaTest Options
        Map<String, Object> ltOptions = new HashMap<>();
        ltOptions.put("deviceName", device);
        ltOptions.put("platformVersion", version);
        ltOptions.put("platformName", platform);
        ltOptions.put("isRealMobile", true);
        ltOptions.put("avoidAppLaunch", true);
        ltOptions.put("resignApp", true);
        ltOptions.put("build", "Sample Test by Anusha");
        ltOptions.put("name", "ManualEnrollmentTest");
      //  ltOptions.put("w3c", true);
//        ltOptions.put("devicelog", true);
//        ltOptions.put("network", false);
//        ltOptions.put("video", true);
//        ltOptions.put("video", true);
//      //  ltOptions.put("tunnel", true);
//        ltOptions.put("visual", false);
//        ltOptions.put("idleTimeout", 600);
//        ltOptions.put("iosLiveInteraction", true);
//      //  ltOptions.put("resignApp", false);
//        ltOptions.put("appiumVersion", "2.2.1");
//       // ltOptions.put("timeZone", "Europe/Madrid");
//        //ltOptions.put  ("autoAcceptAlerts",false);
//       // ltOptions.put ("autoDismissAlerts", false);

     // ltOptions.put("privateCloud", true);
//       //ltOptions.put("udid", "00008110-001C69260CD0201E");
//        //ltOptions.put("uninstallBuildIfDifferentVersion" , false);
//       //ltOptions.put("fullReset", false);
//        //ltOptions.put("noReset", true);
//       ltOptions.put ("autoGrantPermissions", true);
//               // ltOptions.put("noReset", false);
//                //ltOptions.put("udid", "RZCXB1X0ZZV");


        // LambdaTest Options
      //  HashMap<String, Object> ltOptions = new HashMap<>();

       // ltOptions.put("app", app_id);
        ltOptions.put("app", app_id);
        ltOptions.put("appiumVersion", "2.2.1");
        ltOptions.put("appiumLogs", true);
        ltOptions.put("autoAcceptAlerts", true);
        ltOptions.put("console", false);
        ltOptions.put("devicelog", false);
        ltOptions.put("enableNetworkThrottling", false);
        ltOptions.put("enableWebviewDetailsCollection", false);
        ltOptions.put("ensureWebviewsHavePages", false);
        ltOptions.put("extendedDebuging", true);
        ltOptions.put("headless", false);
        ltOptions.put("hubVersion", "v3.7.3-merger");
        ltOptions.put("isAppAutomate", true);
      //  ltOptions.put("isRealMobile", true);
        ltOptions.put("mode", "cloud");
        ltOptions.put("nativeWebScreenshot", true);
        ltOptions.put("network", false);
       // ltOptions.put("otherAppId", new ArrayList<>());
        ltOptions.put("performance", false);
      //  ltOptions.put("platform", "android");
     //  ltOptions.put("privateCloud", true);
       //ltOptions.put("udid", "RFCXA0LXH8J");
       // ltOptions.put("resolution", "1080 x 2340 px");
        ltOptions.put("tunnel", false);
        ltOptions.put("tunnelIdentifier", "");
        ltOptions.put("userAgent", "selenium/4.34.0 (java windows)");
        ltOptions.put("version", "");
        ltOptions.put("video", true);
        ltOptions.put("visual", false);
        ltOptions.put("w3c", true);
        ltOptions.put("idleTimeout", 600);
        ltOptions.put("queueTimeout", 600);
        ltOptions.put("uploadMedia", "lt://MEDIA4c2b8fb5d48540219c5035b8d3510d3c");
        //ltOptions.put("region","us-west-2");
      //  ltOptions.put("appActivity", "com.yesmidasapp.MainActivity");
       // ltOptions.put("appPackage", "in.irisbyyes.app.preprod");
       // ltOptions.put("noReset", true);
    //   ltOptions.put("autoGrantPermissions", true);


// Logging Preferences
        HashMap<String, String> loggingPrefs = new HashMap<>();
        loggingPrefs.put("browser", "ALL");
        loggingPrefs.put("driver", "ALL");
        loggingPrefs.put("server", "ALL");

        ltOptions.put("loggingPrefs", loggingPrefs);


        capabilities.setCapability("lt:options", ltOptions);

      // String hub = "https://rajeshsawantext:LT_p1VzkJCSmukUWDjNU1wexQzd6Rc4fjmJIwhOEjg6RIsDeWS@mobile-hub.lambdatest.com/wd/hub";
      // String hub = "https://anushamtestmuai:LT_lB8vD3Dh50vYdC6tC3sExOOyvaqAnj8Ot73XsqugmMY7YB1@mobile-hub.lambdatest.com/wd/hub";
        String hub = "http://anushamtestmuai:LT_lB8vD3Dh50vYdC6tC3sExOOyvaqAnj8Ot73XsqugmMY7YB1@localhost:9688/wd/hub";



        driver = new AppiumDriver(new URL(hub), capabilities);

      //  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        //driver.getCapabilities().getCapability("appVersion");



        try {
            //driver.activateApp("in.irisbyyes.app.preprod");

//            WebDriverWait wait = new WebDriverWait(driver, 20);
//
//            // 1. Navigate to URL
//            driver.get("https://uat1-pwa.1800flowers.dev/");
//
           Thread.sleep(180000);

            /* 1. Click on Header Button */
//            WebElement headerBtn = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            By.xpath("//*[@id='headerContent']/button/img")));
//            headerBtn.click();


//            WebElement headerBtn = wait.until(
//                   ExpectedConditions.elementToBeClickable(
//                           By.xpath("//*[@id=\"searchButton\"]/span/img")));
//            headerBtn.click();
//
//            /* 2. Click Search Box and Send Keys */
//            WebElement searchBox = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            By.xpath("//*[@id='SearchBox_mobile']")));
//            searchBox.click();
//            searchBox.sendKeys("90926S+ Keys.ENTER");
//
//
//            /* 3. Click Search Button */
//            WebElement searchBtn = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            By.xpath("//*[@id='btn-search']/span[1]")));
//            searchBtn.click();
//
//
//            /* 4. Scroll to Zip Code Field */
          // JavascriptExecutor js = (JavascriptExecutor) driver;
//            WebElement zipField = wait.until(
//                    ExpectedConditions.presenceOfElementLocated(
//                            By.xpath("//*[@id='add-zipcode-text-field']")));
//
//            js.executeScript("arguments[0].scrollIntoView(true);", zipField);
//
//            wait.until(ExpectedConditions.elementToBeClickable(zipField));
//            zipField.click();
//            zipField.sendKeys("11514");


            /* 5. Scroll to Full Calendar Button */
            // Wait until element is clickable
//            WebElement calendarBtn = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            By.xpath("//*[@id=\"btn-full-calendar\"]")));

//            WebElement calendarBtn = wait.until(
//                    ExpectedConditions.visibilityOfElementLocated(
//                            By.xpath("//*[@id=\"btn-full-calendar\"]")));
//
//            calendarBtn.click();
//
//
//            //   js.executeScript("arguments[0].scrollIntoView(true);", calendarBtn);
//
//           // wait.until(ExpectedConditions.elementToBeClickable(calendarBtn));
//            calendarBtn.click();
//
//
//            /* 6. Wait for 5 Minutes */
//            Thread.sleep(60000);






        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        driver.quit();
    }
}
