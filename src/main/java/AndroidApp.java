//import io.appium.java_client.AppiumDriver;
//import io.appium.java_client.MobileBy;
//import io.appium.java_client.MobileElement;
//import io.appium.java_client.android.AndroidElement;
//import org.openqa.selenium.remote.DesiredCapabilities;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.annotations.Test;
//
//import java.net.URL;
//import java.util.List;
//
//public class AndroidApp {
//
//    String userName = "anushamlambdatest";//Add username here
//    String accessKey = "LT_kLflWTxb21WkWnphJnPSSm7wbZhR3CiBk8EtsCOYi9lDtc2"; //Add accessKey here
//    String app_id = "lt://APP1016044271765963726369800";
//   // String app_id = "lt://APP10160301691765279787657445";   //Enter your LambdaTest App ID at the place of lt://proverbial-android
//    String grid_url = "mobile-hub.lambdatest.com";
//
//    AppiumDriver driver;
//
//    @Test
//    @org.testng.annotations.Parameters(value = {"device", "version", "platform"})
//    public void AndroidApp1(String device, String version, String platform) {
//        try {
//            DesiredCapabilities capabilities = new DesiredCapabilities();
//            capabilities.setCapability("build", "Java TestNG");
//            capabilities.setCapability("name", platform + " " + device + " " + version);
//            capabilities.setCapability("deviceName", device);
//            capabilities.setCapability("platformVersion", version);
//            capabilities.setCapability("platformName", platform);
//            capabilities.setCapability("isRealMobile", true);
//
//            capabilities.setCapability("app", app_id); //Enter your app url
//            capabilities.setCapability("deviceOrientation", "PORTRAIT");
//            capabilities.setCapability("network", false);
//            capabilities.setCapability("visual", true);
//            capabilities.setCapability("devicelog", true);
//            capabilities.setCapability("appProfiling", true);
//            capabilities.setCapability("autoGrantPermissions", true);
//
//            //capabilities.setCapability("geoLocation", "HK");
//
//            String hub = "https://" + userName + ":" + accessKey + "@" + grid_url + "/wd/hub";
//            driver = new AppiumDriver(new URL(hub), capabilities);
//
//            WebDriverWait wait = new WebDriverWait(driver, 20);
//
//            // Click on the text box
//
//            Thread.sleep(120000); // 120 seconds
//
//            driver.quit();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//    }
//}
