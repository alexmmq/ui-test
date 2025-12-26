package autotests.web.pages;

import org.openqa.selenium.WebDriver;
import java.time.Duration;

public abstract class BaseWebPage {
    protected final WebDriver driver;
    protected final Duration timeout = Duration.ofSeconds(12);

    protected BaseWebPage(WebDriver driver) {
        this.driver = driver;
    }
}

