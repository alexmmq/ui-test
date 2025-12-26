package autotests.web.pages;

import autotests.utils.Waiters;
import org.openqa.selenium.*;

import java.util.List;

public class DdgResultsPage extends BaseWebPage {

    // На результатах часто есть search_form_input :contentReference[oaicite:5]{index=5}
    private final By resultsSearchInput = By.id("search_form_input");
    private final By resultsSearchInputFallback = By.name("q");

    // Селектор по результатам :contentReference[oaicite:6]{index=6}
    private final By resultLinks = By.cssSelector(".result__title a");

    // “More Results” иногда присутствует
    private final By moreResults = By.cssSelector("a.result--more__btn, a.result--more__btn--ajax, a[aria-label*='More results']");

    // вкладки (Web/Images/News/Video) могут отличаться
    private final By imagesTab = By.cssSelector("a.zcm__link.js-zci-link--images, a[data-zci-link='images'], a[href*='ia=images']");

    public DdgResultsPage(WebDriver driver) {
        super(driver);
        waitLoaded();
    }

    private void waitLoaded() {
        if (!driver.findElements(resultsSearchInput).isEmpty()) {
            Waiters.visible(driver, resultsSearchInput, timeout);
        } else {
            Waiters.visible(driver, resultsSearchInputFallback, timeout);
        }
    }

    public int resultsCount() {
        List<WebElement> links = driver.findElements(resultLinks);
        return links.size();
    }

    public String firstResultText() {
        return driver.findElements(resultLinks).get(0).getText().trim();
    }

    public String firstResultHref() {
        return driver.findElements(resultLinks).get(0).getAttribute("href");
    }

    public void openFirstResult() {
        Waiters.clickable(driver, resultLinks, timeout).click();
    }

    public void clickMoreResultsIfPresent() {
        if (!driver.findElements(moreResults).isEmpty()) {
            driver.findElements(moreResults).get(0).click();
        }
    }

    public boolean hasImagesTab() {
        return !driver.findElements(imagesTab).isEmpty();
    }

    public void openImagesTabIfPresent() {
        if (hasImagesTab()) {
            driver.findElements(imagesTab).get(0).click();
        }
    }
}

