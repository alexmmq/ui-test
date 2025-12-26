package autotests.mobile.screens;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class FeedScreen extends BaseMobileScreen {

    private final By searchContainer = By.id("org.wikipedia:id/search_container");
    private final By searchHint = By.id("org.wikipedia:id/search_src_text");

    public FeedScreen(AndroidDriver driver) {
        super(driver);
    }

    public boolean isOpened() {
        return !driver.findElements(searchContainer).isEmpty();
    }

    public void openSearch() {
        waitClickable(searchContainer).click();
        waitVisible(searchHint);
    }
}

