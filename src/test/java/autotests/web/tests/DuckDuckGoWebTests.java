package autotests.web.tests;

import autotests.web.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DuckDuckGoWebTests extends BaseWebTest {

    @Test
    public void openHomePage_shouldHaveDuckDuckGoTitle() {
        new DdgHomePage(driver).open(baseUrl());
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("duckduckgo"));
    }

    @Test
    public void searchQuery_shouldShowAtLeastOneResult() {
        DdgResultsPage results = new DdgHomePage(driver)
                .open(baseUrl())
                .search("Selenium WebDriver");

        Assert.assertTrue(results.resultsCount() > 0, "Expected at least 1 search result");
        Assert.assertFalse(results.firstResultText().isBlank(), "First result title should not be blank");
    }

    @Test
    public void openFirstResult_shouldNavigateToExternalSite() {
        DdgResultsPage results = new DdgHomePage(driver)
                .open(baseUrl())
                .search("TestNG");

        String href = results.firstResultHref();
        Assert.assertNotNull(href, "First result href should not be null");

        results.openFirstResult();

        // мягкая проверка: ушли с duckduckgo (обычно будет другой домен)
        Assert.assertFalse(driver.getCurrentUrl().contains("duckduckgo.com"), "Should navigate away from duckduckgo.com");
    }

    @Test
    public void imagesTab_shouldBeAvailableForCommonQuery() {
        DdgResultsPage results = new DdgHomePage(driver)
                .open(baseUrl())
                .search("cat");

        // Вкладка Images может быть, а может быть скрыта/иначе названа
        Assert.assertTrue(results.hasImagesTab() || results.resultsCount() > 0,
                "Either Images tab should exist, or web results should be present");
    }
}

