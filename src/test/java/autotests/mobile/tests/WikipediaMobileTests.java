package autotests.mobile.tests;

import autotests.mobile.screens.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WikipediaMobileTests extends BaseMobileTest {

    @Test
    public void openApp_shouldShowFeed() {
        new OnboardingScreen(driver).skipIfPresent();
        FeedScreen feed = new FeedScreen(driver);
        Assert.assertTrue(feed.isOpened(), "Feed screen should be opened");
    }

    @Test
    public void searchAndOpenArticle_shouldHaveCorrectTitle() {
        new OnboardingScreen(driver).skipIfPresent();

        FeedScreen feed = new FeedScreen(driver);
        feed.openSearch();

        SearchScreen search = new SearchScreen(driver);
        search.type("Selenium");
        search.openFirstResult();

        ArticleScreen article = new ArticleScreen(driver);
        Assert.assertTrue(article.titleIsDisplayed(), "Article title should be displayed");
        Assert.assertTrue(article.getTitle().toLowerCase().contains("selenium"), "Title should contain 'Selenium'");
    }

    @Test
    public void openArticle_scrollDown_shouldStillBeInArticle() {
        new OnboardingScreen(driver).skipIfPresent();

        FeedScreen feed = new FeedScreen(driver);
        feed.openSearch();

        SearchScreen search = new SearchScreen(driver);
        search.type("Java");
        search.openFirstResult();

        ArticleScreen article = new ArticleScreen(driver);
        String before = article.getTitle();

        article.scrollDownOnce();
        Assert.assertEquals(article.getTitle(), before, "Title should remain the same after scrolling");
    }
}

