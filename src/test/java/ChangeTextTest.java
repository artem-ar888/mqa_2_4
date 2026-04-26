import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

public class ChangeTextTest {
    enum Platform {Android, IOS}

    Platform platform = Platform.Android;
    private AppiumDriver driver;
    private MainActivityObjects mainActivityObjects;
    private  ShowTextActivityObjects showTextActivityObjects;

    private URL getUrl() {
        try {
            return new URL("http://127.0.0.1:4723");
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @BeforeEach
    public void setUp() {
        DesiredCapabilities desiredCapabilities = new DesiredCapabilities();
        desiredCapabilities.setCapability("appium:ensureWebviewsHavePages", true);
        desiredCapabilities.setCapability("appium:nativeWebScreenshot", true);
        desiredCapabilities.setCapability("appium:newCommandTimeout", 3600);
        desiredCapabilities.setCapability("appium:connectHardwareKeyboard", true);
        if (platform == Platform.Android) {
            desiredCapabilities.setCapability("platformName", "android");
            desiredCapabilities.setCapability("appium:deviceName", "someName");
            desiredCapabilities.setCapability("appium:appPackage", "ru.netology.testing.uiautomator");
            desiredCapabilities.setCapability("appium:appActivity", ".MainActivity");
            desiredCapabilities.setCapability("appium:automationName", "uiautomator2");
            driver = new AndroidDriver(getUrl(), desiredCapabilities);
        } else if (platform == Platform.IOS) {
            desiredCapabilities.setCapability("platformName", "IOS");
            desiredCapabilities.setCapability("platformVersion", "11.0");
            desiredCapabilities.setCapability("appium:deviceName", "iphone 11");
            desiredCapabilities.setCapability("appium:bundleId", "ru.netology.testing.uiautomator");
            desiredCapabilities.setCapability("appium:automationName", "XCUITest");
            driver = new IOSDriver(getUrl(), desiredCapabilities);
        }
        mainActivityObjects = new MainActivityObjects(driver);
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void testChangeTextToEmpty() {
        mainActivityObjects.textToBeChanged.isDisplayed();
        String expectedText = mainActivityObjects.textToBeChanged.getText();

        mainActivityObjects.btnChangeText.isDisplayed();
        mainActivityObjects.btnChangeText.click();

        mainActivityObjects.textToBeChanged.isDisplayed();
        Assertions.assertEquals(expectedText, mainActivityObjects.textToBeChanged.getText());
    }

    @Test
    public void testOpenTextInNewActivity() {
        String textToSet = "Netology";

        mainActivityObjects.inputField.isDisplayed();
        mainActivityObjects.inputField.sendKeys(textToSet);

        mainActivityObjects.btnActivity.isDisplayed();
        mainActivityObjects.btnActivity.click();

        showTextActivityObjects = new ShowTextActivityObjects(driver);
        Assertions.assertEquals(textToSet, showTextActivityObjects.text.getText());
    }
}
