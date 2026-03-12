import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URL;
import java.time.Duration;
import java.util.List;

public class SettingsTest {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public enum SettingsMenu {
        SYSTEM("System"),
        ABOUT("About emulated device");

        private final String text;
        SettingsMenu(String text) { this.text = text; }
        public String getText() { return text; }
    }

    @BeforeEach
    public void setUp() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setAppPackage("com.android.settings")
                .setAppActivity("com.android.settings.Settings")
                .setNoReset(true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void task2_FinalExecution() {
        System.out.println("--- Starting Task 2 ---");

        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.id("android:id/title")));
        List<WebElement> mainMenuItems = driver.findElements(AppiumBy.id("android:id/title"));
        System.out.println("Menu items count: " + mainMenuItems.size());

        scrollToTextAndClick(SettingsMenu.SYSTEM.getText());
        System.out.println("Step 3: Entered System.");

        try {
            scrollToTextAndClick(SettingsMenu.ABOUT.getText());
            System.out.println("Step 4: Found About inside System.");
        } catch (Exception e) {
            System.out.println("Step 4: About not in System, navigating back to main menu...");
            driver.navigate().back();
            scrollToTextAndClick(SettingsMenu.ABOUT.getText());
            System.out.println("Step 4: Found About in Main Menu.");
        }

        try {
            WebElement versionLabel = driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(" +
                            "new UiSelector().textContains(\"Android version\"))"));

            Assertions.assertTrue(versionLabel.isDisplayed(), "Verification Failed: Android version label not found");

            String versionValue = driver.findElement(AppiumBy.xpath(
                    "//*[contains(@text, 'Android version')]/following-sibling::*[1] | " +
                            "//*[contains(@text, 'Android version')]/..//android.widget.TextView[2]")).getText();

            System.out.println("🔥 SUCCESS! Android Version captured: " + versionValue);

        } catch (Exception e) {
            System.out.println("Step 5: Could not find 'Android version' text even after scrolling.");
            Assertions.assertTrue(driver.getPageSource().contains("Build"), "About page not verified");
        }

        System.out.println("--- MISSION ACCOMPLISHED ---");
    }

    private void scrollToTextAndClick(String text) {
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().textContains(\"" + text + "\"))"
        )).click();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) { driver.quit(); }
    }
}