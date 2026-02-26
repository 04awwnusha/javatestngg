import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class katalon {

    private AppiumDriver driver1;
    private AppiumDriver driver2;

    @Test
    public void runTwoBrowsersOnLambda() throws Exception {


        String hub = "https://anushamtestmuai:LT_lB8vD3Dh50vYdC6tC3sExOOyvaqAnj8Ot73XsqugmMY7YB1@mobile-hub.lambdatest.com/wd/hub";

        /* -------------------- FIRST SESSION -------------------- */

        MutableCapabilities capabilities1 = new MutableCapabilities();
        Map<String, Object> ltOptions1 = new HashMap<>();

        ltOptions1.put("deviceName", "Galaxy S23");
        ltOptions1.put("platformVersion", "13");
        ltOptions1.put("platformName", "Android");
        ltOptions1.put("build", "Two Browser Build");
        ltOptions1.put("name", "Session-1");
        ltOptions1.put("isRealMobile", true);
        ltOptions1.put("autoGrantPermissions", true);

        capabilities1.setCapability("lt:options", ltOptions1);

        driver1 = new AppiumDriver(new URL(hub), capabilities1);
        WebDriverWait wait1 = new WebDriverWait(driver1, 20);

        driver1.get("https://uat1-pwa.1800flowers.dev/");

        /* -------------------- SECOND SESSION -------------------- */

        MutableCapabilities capabilities2 = new MutableCapabilities();
        Map<String, Object> ltOptions2 = new HashMap<>();

        ltOptions2.put("deviceName", "Pixel 7");
        ltOptions2.put("platformVersion", "13");
        ltOptions2.put("platformName", "Android");
        ltOptions2.put("build", "Two Browser Build");
        ltOptions2.put("name", "Session-2");
        ltOptions2.put("isRealMobile", true);
        ltOptions2.put("autoGrantPermissions", true);

        capabilities2.setCapability("lt:options", ltOptions2);

        driver2 = new AppiumDriver(new URL(hub), capabilities2);
        WebDriverWait wait2 = new WebDriverWait(driver2, 20);

        driver2.get("https://uat1-pwa.1800flowers.dev/");

        /* -------------------- WAIT FOR OBSERVATION -------------------- */
        Thread.sleep(60000);

        /* -------------------- QUIT BOTH SESSIONS -------------------- */
        driver1.quit();
        driver2.quit();
    }
}
