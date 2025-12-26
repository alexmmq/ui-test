package autotests.mobile.screens;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class OnboardingScreen extends BaseMobileScreen {

    private final By skipButton = By.id("org.wikipedia:id/fragment_onboarding_skip_button");

    public OnboardingScreen(AndroidDriver driver) {
        super(driver);
    }

    public void skipIfPresent() {
        if (!driver.findElements(skipButton).isEmpty()) {
            waitClickable(skipButton).click();
        }
    }
}

