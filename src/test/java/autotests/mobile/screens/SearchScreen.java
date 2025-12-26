package autotests.mobile.screens;


import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class SearchScreen extends BaseMobileScreen {

    private final By searchField = By.id("org.wikipedia:id/search_src_text");
    private final By firstResultTitle = By.id("org.wikipedia:id/page_list_item_title");

    public SearchScreen(AndroidDriver driver) {
        super(driver);
    }

    public void type(String text) {
        waitVisible(searchField).sendKeys(text);
    }

    public void openFirstResult() {
        waitClickable(firstResultTitle).click();
    }
}
