import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

public class MainActivityObjects {
    private AppiumDriver driver;

    @AndroidFindBy(id = "ru.netology.testing.uiautomator:id/textToBeChanged")
    @iOSXCUITFindBy(xpath = "селектор для отображения текста на IOS приложении")
    public MobileElement textToBeChanged;

    @AndroidFindBy(id = "ru.netology.testing.uiautomator:id/userInput")
    @iOSXCUITFindBy(xpath = "селектор для поля ввода текста на IOS приложении")
    public MobileElement inputField;

    @AndroidFindBy(id = "ru.netology.testing.uiautomator:id/buttonChange")
    @iOSXCUITFindBy(xpath = "селектор для кнопки смены текста на IOS приложении")
    public MobileElement btnChangeText;

    @AndroidFindBy(id = "ru.netology.testing.uiautomator:id/buttonActivity")
    @iOSXCUITFindBy(xpath = "селектор для кнопки Activity на IOS приложении")
    public MobileElement btnActivity;

    public MainActivityObjects(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(5)),this);
    }
}
