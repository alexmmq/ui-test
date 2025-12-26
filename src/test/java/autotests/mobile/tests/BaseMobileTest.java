package autotests.mobile.tests;

import autotests.config.TestConfig;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.options.BaseOptions;
import org.testng.annotations.*;

import java.net.URL;
import java.time.Duration;

public abstract class BaseMobileTest {

    protected AndroidDriver driver;

    @BeforeClass
    public void setUp() throws Exception {
        String serverUrl = TestConfig.get("appium.serverUrl");

        BaseOptions options = new BaseOptions()
                .amend("platformName", TestConfig.get("android.platformName"))
                .amend("automationName", TestConfig.get("android.automationName"))
                .amend("deviceName", TestConfig.get("android.deviceName"))
                .amend("newCommandTimeout", 120)
                .amend("autoGrantPermissions", true)
                .amend("appPackage", TestConfig.get("wiki.appPackage"))
                .amend("appActivity", TestConfig.get("wiki.appActivity"));

        String platformVersion = TestConfig.getOrNull("android.platformVersion");
        if (platformVersion != null && !platformVersion.isBlank()) {
            options = options.amend("platformVersion", platformVersion);
        }

        driver = new AndroidDriver(new URL(serverUrl), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
