import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage extends BasePage {

    public OrderPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = ".//div[@class='Order_Header__BZXOb']")
    private WebElement headerTest;

    @FindBy(xpath = ".//input[@placeholder='* Имя']")
    private WebElement inputName;
    
    @FindBy(xpath = ".//input[@placeholder='* Фамилия']")
    private WebElement inputSecondName;

    @FindBy(xpath = ".//input[@placeholder='* Адрес: куда привезти заказ']")
    private WebElement inputAddress;

    @FindBy(xpath = ".//input[@placeholder='* Станция метро']")
    private WebElement inputSubway;

    @FindBy(xpath = ".//input[@placeholder='* Телефон: на него позвонит курьер']")
    private WebElement inputPhoneNumber;

    @FindBy(xpath = ".//button[@class='Button_Button__ra12g Button_Middle__1CSJM']")
    private WebElement buttonNext;

    @FindBy(xpath = ".//input[@placeholder='* Когда привезти самокат']")
    private WebElement inputDeliveryDate;

    @FindBy(xpath = ".//div[@class='Dropdown-placeholder']")
    private WebElement rentalPeriod;

    @FindBy(xpath = ".//input[@placeholder='Комментарий для курьера']")
    private WebElement commentСourier;

    @FindBy(xpath = ".//div[@class='Order_Buttons__1xGrp']/button[text()='Заказать']")
    private WebElement buttonOrder;

    @FindBy(xpath = ".//button[text()='Посмотреть статус']")
    private WebElement buttonStatus;


    public String headerText() {
        return headerTest.getText();
    }

    public void setOrderInfo(String name, String secondName, String address, String station, String phoneNumber, String date, String rental, String colour, String comment) {
        inputName.sendKeys(name);
        inputSecondName.sendKeys(secondName);
        inputAddress.sendKeys(address);
        inputSubway.click();
        driver.findElement(By.xpath(".//div[text()='"+station+"']")).click();
        inputPhoneNumber.sendKeys(phoneNumber);
        buttonNext.click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//div[text()='Про аренду']")));
        inputDeliveryDate.sendKeys(date);
        headerTest.click();
        rentalPeriod.click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//div[@class='Dropdown-menu']")));
        driver.findElement(By.xpath(".//div[text()='"+rental+"']")).click();
        driver.findElement(By.xpath(".//label[text()='"+colour+"']")).click();
        commentСourier.sendKeys(comment);
        buttonOrder.click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//div[text()='Хотите оформить заказ?']")));
        driver.findElement(By.xpath(".//button[text()='Да']")).click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//div[@class='Order_ModalHeader__3FDaJ']")));
    }

    public String getTextButtonStatus() {
       return buttonStatus.getText();
    }

}