package praktikum;

import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import praktikum.pageobject.MainPagePO;
import praktikum.pageobject.OrderPagePO;
import praktikum.pageobject.RentPagePO;
import praktikum.pageobject.OrderSuccessPopupPO;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
// Позитивный заказ самоката
public class OrderTests {

    @RegisterExtension
    DriverExtension driverExtension = new DriverExtension();
    // Кнопки заказа
    enum EntryPoint { TOP, BOTTOM }
    // Тестовые данные
    static class OrderData {
        final String name, surname, address, metro, phone;
        final String date, rentPeriod, colorId, comment;

        OrderData(String name, String surname, String address, String metro, String phone,
                  String date, String rentPeriod, String colorId, String comment) {
            this.name = name;
            this.surname = surname;
            this.address = address;
            this.metro = metro;
            this.phone = phone;
            this.date = date;
            this.rentPeriod = rentPeriod;
            this.colorId = colorId;
            this.comment = comment;
        }
    }
    // Параметризированная проверка
    @ParameterizedTest
    @MethodSource("orderCases")
    void orderFlowPositive(EntryPoint entryPoint, OrderData data) {
        WebDriver driver = driverExtension.getDriver();
        // Главная страница + cookies
        MainPagePO mainPage = new MainPagePO(driver);
        mainPage.open();
        mainPage.acceptCookiesIfPresent();

        if (entryPoint == EntryPoint.TOP) {
            mainPage.clickOrderTop();
        } else {
            mainPage.clickOrderBottom();
        }
        // Для кого самокат
        OrderPagePO orderPage = new OrderPagePO(driver);
        orderPage.waitForOpen();
        orderPage.fillCustomer(data.name, data.surname, data.address, data.metro, data.phone);
        orderPage.clickNext();
        // Про аренду
        RentPagePO rentPage = new RentPagePO(driver);
        rentPage.setDate(data.date);
        rentPage.setRentPeriod(data.rentPeriod);
        rentPage.setColor(data.colorId);
        rentPage.setComment(data.comment);
        rentPage.submitOrder();
        // Попап успешного заказа
        OrderSuccessPopupPO popup = new OrderSuccessPopupPO(driver);
        String text = popup.getSuccessText();

        assertTrue(text.contains("Заказ оформлен"),
                "Ожидали подтверждение оформления заказа, получили: " + text);
    }
    // наборы данных для сценариев
    static Stream<Arguments> orderCases() {
        String tomorrow = LocalDate.now().plusDays(1).format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
        String dayAfter = LocalDate.now().plusDays(2).format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));

        OrderData set1 = new OrderData(
                "Иван", "Петров", "Москва, Тверская 1", "Тверская", "+79990000001",
                tomorrow, "сутки", "black", "Позвонить за 30 минут"
        );
        OrderData set2 = new OrderData(
                "Анна", "Иванова", "Москва, Арбат 10", "Арбатская", "+79990000002",
                dayAfter, "двое суток", "grey", "Оставить у охраны"
        );

        return Stream.of(
                Arguments.of(EntryPoint.TOP, set1),
                Arguments.of(EntryPoint.BOTTOM, set1),
                Arguments.of(EntryPoint.TOP, set2),
                Arguments.of(EntryPoint.BOTTOM, set2)
        );
    }
}
