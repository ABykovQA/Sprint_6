import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class StartPage extends BasePage {

    public StartPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    private String questionFAQ = ".//div[@id='accordion__heading-%d']";

    private String answerFAQ = ".//div[@id='accordion__panel-%d']";

    @FindBy(xpath = ".//button[@class='Button_Button__ra12g']")
    private WebElement headerOrderButton;

    @FindBy(xpath = ".//div[@class='Home_FinishButton__1_cWm']/button")
    private WebElement centralOrderButton;

    public String answerFAQText(int index) {
        WebElement question = driver.findElement(By.xpath(String.format(questionFAQ, index)));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", question);
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(String.format(questionFAQ, index))));
        question.click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(String.format(answerFAQ, index))));
        return driver.findElement(By.xpath(String.format(answerFAQ, index))).getText();
    }


    public OrderPage headerOrderButtonClick() {
        headerOrderButton.click();
        return new OrderPage(driver);
    }

    public OrderPage centralOrderButtonClick() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(centralOrderButton));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", centralOrderButton);
        centralOrderButton.click();
        return new OrderPage(driver);
    }
}