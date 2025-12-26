package autotests.web.pages;

import autotests.utils.Waiters;
import org.openqa.selenium.*;

public class DdgHomePage extends BaseWebPage {

    // На главной DuckDuckGo часто встречается этот id :contentReference[oaicite:4]{index=4}
    private final By searchInputPrimary = By.id("search_form_input_homepage");
    private final By searchInputFallback = By.name("q");
    private final By searchButtonPrimary = By.id("search_button_homepage");
    private final By searchButtonFallback = By.cssSelector("button[type='submit']");

    public DdgHomePage(WebDriver driver) {
        super(driver);
    }

    public DdgHomePage open(String baseUrl) {
        driver.get(baseUrl);
        waitSearchBox();
        return this;
    }

    private WebElement waitSearchBox() {
        if (!driver.findElements(searchInputPrimary).isEmpty()) {
            return Waiters.visible(driver, searchInputPrimary, timeout);
        }
        return Waiters.visible(driver, searchInputFallback, timeout);
    }

    public DdgResultsPage search(String query) {
        WebElement input = waitSearchBox();
        input.clear();
        input.sendKeys(query);

        if (!driver.findElements(searchButtonPrimary).isEmpty()) {
            Waiters.clickable(driver, searchButtonPrimary, timeout).click();
        } else if (!driver.findElements(searchButtonFallback).isEmpty()) {
            Waiters.clickable(driver, searchButtonFallback, timeout).click();
        } else {
            input.sendKeys(Keys.ENTER);
        }
        return new DdgResultsPage(driver);
    }
}

