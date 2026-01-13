package praktikum.locators;

import org.openqa.selenium.By;

public class MainPageElements {

    // Кнопка «да, все привыкли»,  Cookies
    public static final By COOKIES_ACCEPT_BUTTON = By.id("rcc-confirm-button");

    // Кнопка «Заказать» в хедере
    public static final By ORDER_BUTTON_TOP =
            By.xpath("(//button[normalize-space()='Заказать'])[1]");

    // Кнопка «Заказать» внизу
    public static final By ORDER_BUTTON_BOTTOM =
            By.xpath("(//button[normalize-space()='Заказать'])[2]");


    // Список вопросов
    public static By faqQuestion(int index) {
        return By.id("accordion__heading-" + index);
    }

    // Список ответов
    public static By faqAnswer(int index) {
        return By.id("accordion__panel-" + index);
    }
}

