import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.net.URL;
import java.time.Duration;
import java.util.Arrays;

public class ClockTest {

    private AndroidDriver driver;

    @BeforeEach
    public void setUp() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setDeviceName("emulator-5554")
                .setAppPackage("com.google.android.deskclock")
                .setAppActivity("com.android.deskclock.DeskClock")
                .setAutomationName("UiAutomator2");

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }


    private void tapAt(double xPct, double yPct) {
        Dimension size = driver.manage().window().getSize();
        int x = (int) (size.width * xPct);
        int y = (int) (size.height * yPct);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(tap));
    }

    @Test
    public void testTimerTask() throws InterruptedException {

        driver.findElement(AppiumBy.accessibilityId("Timer")).click();
        Thread.sleep(2000);


        System.out.println("Tapping numbers via coordinates...");


        tapAt(0.25, 0.55);
        Thread.sleep(500);


        tapAt(0.5, 0.85);
        Thread.sleep(1000);


        System.out.println("Starting timer...");
        tapAt(0.5, 0.85);


        try {
            driver.findElement(AppiumBy.id("com.google.android.deskclock:id/fab")).click();
        } catch (Exception e) {

        }

        System.out.println("Waiting 30 seconds as requested...");
        Thread.sleep(30000);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}