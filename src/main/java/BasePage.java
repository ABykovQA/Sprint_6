import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public abstract class BasePage {

    WebDriver driver;

    final String pageUrl = "https://qa-scooter.praktikum-services.ru/";


    public BasePage (WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void openBasePage() {
        driver.get(pageUrl);
    }
}
