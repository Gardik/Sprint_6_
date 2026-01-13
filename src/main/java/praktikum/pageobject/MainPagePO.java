package praktikum.pageobject;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import praktikum.EnvConfig;
import praktikum.locators.MainPageElements;

import java.time.Duration;

public class MainPagePO {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public MainPagePO(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(EnvConfig.EXPLICIT_WAIT));
    }
    // открываем главную страницу
    public void open() {
        driver.get(EnvConfig.BASE_URL);
    }

    // принимаем куки
    public void acceptCookiesIfPresent() {
        if (driver.findElements(MainPageElements.COOKIES_ACCEPT_BUTTON).isEmpty()) return;

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(MainPageElements.COOKIES_ACCEPT_BUTTON));
        try {
            btn.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        }
        wait.until(ExpectedConditions.invisibilityOfElementLocated(MainPageElements.COOKIES_ACCEPT_BUTTON));
    }
    // верхняя кнопка заказа
    public void clickOrderTop() {
        acceptCookiesIfPresent();
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(MainPageElements.ORDER_BUTTON_TOP));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
        btn.click();
    }
    // нижняя кнопка заказа
    public void clickOrderBottom() {
        acceptCookiesIfPresent();
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(MainPageElements.ORDER_BUTTON_BOTTOM));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
        btn.click();
    }
    // скролл
    public void scrollToFaq() {
        WebElement q0 = wait.until(ExpectedConditions.presenceOfElementLocated(MainPageElements.faqQuestion(0)));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", q0);
    }
    // открываем вопросы о важнном
    public void openFaqItem(int index) {
        WebElement q = wait.until(ExpectedConditions.elementToBeClickable(MainPageElements.faqQuestion(index)));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", q);
        q.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(MainPageElements.faqAnswer(index)));
    }

    // Вопросы о важном
    public String getFaqQuestionText(int index) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(MainPageElements.faqQuestion(index))).getText();
    }

    // Ответы о важном
    public String getFaqAnswerText(int index) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(MainPageElements.faqAnswer(index))).getText();
    }
}