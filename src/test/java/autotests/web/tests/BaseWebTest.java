package autotests.web.tests;

import autotests.config.TestConfig;
import autotests.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public abstract class BaseWebTest {
    protected WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = DriverFactory.createWebDriver();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    protected String baseUrl() {
        return TestConfig.get("web.baseUrl");
    }
}
