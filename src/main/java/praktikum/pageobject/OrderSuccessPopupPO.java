package praktikum.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import praktikum.EnvConfig;

import java.time.Duration;
// Ждем попап и даем доступ к тексту
public class OrderSuccessPopupPO {
    private final WebDriver driver;
    private final WebDriverWait wait;
    // Локатор заголовка модального окна успешного заказа
    private final By successHeader =
            By.xpath("//div[contains(@class,'Order_ModalHeader') and contains(.,'Заказ оформлен')]");
    // Ждем заголовок попапа
    public OrderSuccessPopupPO(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(EnvConfig.EXPLICIT_WAIT));
    }
    // Возврщаем текст
    public String getSuccessText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successHeader)).getText();
    }
}