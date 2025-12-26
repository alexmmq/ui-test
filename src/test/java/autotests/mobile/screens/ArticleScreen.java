package autotests.mobile.screens;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

import java.util.HashMap;

public class ArticleScreen extends BaseMobileScreen {

    private final By title = By.id("org.wikipedia:id/view_page_title_text");

    public ArticleScreen(AndroidDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return waitVisible(title).getText().trim();
    }

    public boolean titleIsDisplayed() {
        return !driver.findElements(title).isEmpty();
    }

    public void scrollDownOnce() {
        HashMap<String, Object> args = new HashMap<>();
        args.put("left", 100);
        args.put("top", 300);
        args.put("width", 800);
        args.put("height", 1200);
        args.put("direction", "down");
        args.put("percent", 0.75);
        driver.executeScript("mobile: scrollGesture", args);
    }
}

