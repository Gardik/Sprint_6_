package praktikum.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import praktikum.EnvConfig;

import java.time.Duration;
// заполняем форму заказа
public class OrderPagePO {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By headerCustomer = By.xpath("//div[contains(@class,'Order_Header') and contains(.,'Для кого самокат')]");
    private final By nameInput     = By.xpath("//input[@placeholder='* Имя']");
    private final By surnameInput  = By.xpath("//input[@placeholder='* Фамилия']");
    private final By addressInput  = By.xpath("//input[contains(@placeholder,'Адрес')]");
    private final By metroInput    = By.xpath("//input[@placeholder='* Станция метро']");
    private final By phoneInput    = By.xpath("//input[contains(@placeholder,'Телефон')]");
    private final By nextButton    = By.xpath("//button[contains(@class,'Button_Button') and normalize-space(text())='Далее']");


    private final By metroFirstOption = By.cssSelector(".select-search__select .select-search__row");

    public OrderPagePO(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(EnvConfig.EXPLICIT_WAIT));
    }
    // Ожидание открытия заказа
    public void waitForOpen() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(headerCustomer));
    }
    // заполнение первого шага заказа
    public void fillCustomer(String name, String surname, String address, String metro, String phone) {
        waitForOpen();

        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput)).sendKeys(name);
        wait.until(ExpectedConditions.visibilityOfElementLocated(surnameInput)).sendKeys(surname);
        wait.until(ExpectedConditions.visibilityOfElementLocated(addressInput)).sendKeys(address);

        WebElement metroField = wait.until(ExpectedConditions.elementToBeClickable(metroInput));
        metroField.click();
        metroField.sendKeys(metro);

        wait.until(ExpectedConditions.visibilityOfElementLocated(metroFirstOption)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(phoneInput)).sendKeys(phone);
    }
    // нажимаем кнопку далее
    public void clickNext() {
        wait.until(ExpectedConditions.elementToBeClickable(nextButton)).click();
    }
}
