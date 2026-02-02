package tests;

import static org.junit.Assert.assertTrue;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.*;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.OrderPage;

import java.util.Arrays;
import java.util.Collection;

@RunWith(Parameterized.class)
public class OrderPageTest {

    private WebDriver driver;
    private OrderPage orderPage;

    // Параметры теста
    private final String testName;
    private final String buttonPosition;
    private final String name;
    private final String surname;
    private final String address;
    private final String metro;
    private final String phone;
    private final String deliveryDay;
    private final String rentalPeriod;
    private final String colour;
    private final String comment;

    public OrderPageTest(String testName, String buttonPosition, String name, String surname,
                         String address, String metro, String phone, String deliveryDay,
                         String rentalPeriod, String colour, String comment) {
        this.testName = testName;
        this.buttonPosition = buttonPosition;
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.metro = metro;
        this.phone = phone;
        this.deliveryDay = deliveryDay;
        this.rentalPeriod = rentalPeriod;
        this.colour = colour;
        this.comment = comment;
    }

    @Parameterized.Parameters(name = "{0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                // Набор 1: верхняя кнопка, чёрный жемчуг
                {"Заказ сверху → чёрный самокат", "top",
                        "Анна", "Иванова", "ул. Пушкина, 10", "Тверская", "+79991112233",
                        "15", "двое суток", "чёрный жемчуг", "Оставьте у двери"},

                // Набор 2: нижняя кнопка, серая безысходность
                {"Заказ снизу → серый самокат", "bottom",
                        "Олег", "Петров", "пр-т Ленина, 5", "Комсомольская", "+79994445566",
                        "20", "сутки", "серая безысходность", "Позвоните за час"},

                // Набор 3: верхняя кнопка, серая безысходность
                  {"Заказ сверху → серый самока", "top",
                        "Алиса", "Иванченко", "ул. Ленина, 12", "Сокольники", "+79992223333",
                         "16", "трое суток", "серая безысходность", "Позвоните и оставьте"},

                 // Набор 4: нижняя кнопка, чёрный жемчуг
                {"Заказ сверху → чёрный самокат", "bottom",
                        "Андрей", "Краснов", "ул. Весенняя, 7", "Лубянка", "+79995552255",
                        "25", "четверо суток", "чёрный жемчуг", "Оставьте у порога"},
        });
    }

    @Before
    public void setUpTest() {
       WebDriverManager.chromedriver().setup();
       driver = new ChromeDriver();

  //      WebDriverManager.firefoxdriver().setup();
  //     driver = new FirefoxDriver();

        orderPage = new OrderPage(driver);
        orderPage.openMainPage();
        orderPage.acceptCookies();
    }

    @Test
    public void testOrderFlow() throws InterruptedException {
        // 1. Нажимаем «Заказать» (верх/низ)
        orderPage.clickOrderButton(buttonPosition);



        // 2. Заполняем личные данные
        orderPage.fillPersonalInfo(name, surname, address, metro, phone);

        orderPage.clickNextButton();


        // 3. Заполняем параметры аренды
        orderPage.setOrderDate(deliveryDay);
        orderPage.setRentalPeriod(rentalPeriod);

        if ("чёрный жемчуг".equals(colour)) {
            orderPage.setBlackScooterColour();
        } else if ("серая безысходность".equals(colour)) {
            orderPage.setGreyScooterColour();
        }

        orderPage.setCommentField(comment);

        // 4. Отправляем заказ
        orderPage.submitOrder();


      // 5. Проверяем окно подтверждения
        assertTrue("Не появилось окно подтверждения", orderPage.isConfirmationModalDisplayed());


        // 6. Подтверждаем заказ
      orderPage.confirmOrder();

      // 7. Проверяем успех
        assertTrue("Заказ не оформлен, не появилось модальное окно", orderPage.isOrderAccepted());
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
