import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

public class ShowTextActivityObjects {
    private AppiumDriver driver;

    @AndroidFindBy(id = "ru.netology.testing.uiautomator:id/text")
    @iOSXCUITFindBy(xpath = "селектор для отображения текста на IOS приложении")
    public MobileElement text;

    public ShowTextActivityObjects(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(5)),this);
    }
}
