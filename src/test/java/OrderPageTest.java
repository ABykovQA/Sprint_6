import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

class OrderPageTest {

    WebDriver driver;

    public static Object[][] orderData() {
        return new Object[][] {
                {"Алексей", "Алексеев", "Алексеевская 43", "Черкизовская", "79811111111", "01.10.2025", "трое суток", "чёрный жемчуг", "Заряди до 100%"},
                {"Димка", "Димкин", "Димовская 33", "Комсомольская", "89001234567", "11.12.2025", "шестеро суток", "серая безысходность", "люблю целую"}
        };
    }


    @BeforeEach
    void setUp() {
        WebDriverManager.firefoxdriver().setup();
        driver = new FirefoxDriver();
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    @ParameterizedTest
    @MethodSource("orderData")
    void setOrderInfoTest(String name, String secondName, String address, String station, String phoneNumber, String date, String rental, String colour, String comment) {
        StartPage startPage = new StartPage(driver);
        startPage.openBasePage();
        OrderPage orderPage = startPage.headerOrderButtonClick();
        orderPage.setOrderInfo(name, secondName, address, station, phoneNumber, date, rental, colour, comment);
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//div[@class='Order_ModalHeader__3FDaJ']")));
        assertEquals("Посмотреть статус", driver.findElement(By.xpath(".//button[text()='Посмотреть статус']")).getText());
    }
}