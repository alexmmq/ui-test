package autotests.mobile.screens;


import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public abstract class BaseMobileScreen {
    protected final AndroidDriver driver;
    protected final Duration timeout = Duration.ofSeconds(15);

    protected BaseMobileScreen(AndroidDriver driver) {
        this.driver = driver;
    }

    protected WebElement waitVisible(By by) {
        return new WebDriverWait(driver, timeout).until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    protected WebElement waitClickable(By by) {
        return new WebDriverWait(driver, timeout).until(ExpectedConditions.elementToBeClickable(by));
    }
}

