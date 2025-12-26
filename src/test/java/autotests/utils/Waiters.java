package autotests.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public final class Waiters {

    public static WebElement visible(WebDriver driver, By by, Duration timeout) {
        return new WebDriverWait(driver, timeout).until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    public static WebElement clickable(WebDriver driver, By by, Duration timeout) {
        return new WebDriverWait(driver, timeout).until(ExpectedConditions.elementToBeClickable(by));
    }

    public static boolean gone(WebDriver driver, By by, Duration timeout) {
        return new WebDriverWait(driver, timeout).until(ExpectedConditions.invisibilityOfElementLocated(by));
    }

    private Waiters() {}
}

