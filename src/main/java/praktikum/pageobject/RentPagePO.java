package praktikum.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import praktikum.EnvConfig;

import java.time.Duration;
// заполнение второго шага аренды
public class RentPagePO {
    private final WebDriver driver;
    private final WebDriverWait wait;
    // Поле даты "Когда привезти самокат"
    private final By dateInput = By.xpath("//input[contains(@placeholder,'Когда привезти')]");
    // Выпадашка срока аренды
    private final By rentDropdown = By.className("Dropdown-control");
    // Комментарий
    private final By comment = By.xpath("//input[contains(@placeholder,'Комментарий')]");
    // Кнопка "Заказать"
    private final By orderBtn = By.xpath("(//button[normalize-space()='Заказать'])[last()]");
    // Подтверждение
    private final By confirmYes = By.xpath("//button[normalize-space()='Да']");

    public RentPagePO(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(EnvConfig.EXPLICIT_WAIT));
    }
    // Заполняем дату
    public void setDate(String date) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(dateInput)).click();
        driver.findElement(dateInput).sendKeys(date);
        driver.findElement(dateInput).sendKeys(Keys.ENTER);
    }
    //  Выбираем срок аренды
    public void setRentPeriod(String periodText) {
        wait.until(ExpectedConditions.elementToBeClickable(rentDropdown)).click();
        By option = By.xpath("//div[contains(@class,'Dropdown-option') and normalize-space()='" + periodText + "']");
        wait.until(ExpectedConditions.elementToBeClickable(option)).click();
    }
    // Выбираем цвет
    public void setColor(String colorId) {
        By checkbox = By.id(colorId);
        if (!driver.findElements(checkbox).isEmpty()) {
            driver.findElement(checkbox).click();
        }
    }
    // Ставим комментарий
    public void setComment(String text) {
        driver.findElement(comment).sendKeys(text);
    }
    // Подтверждение заказа
    public void submitOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(orderBtn)).click();
        wait.until(ExpectedConditions.elementToBeClickable(confirmYes)).click();
    }
}