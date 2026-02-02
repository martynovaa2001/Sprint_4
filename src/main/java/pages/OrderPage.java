package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OrderPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Локаторы основной формы
    private By nameField = By.xpath("//input[@placeholder='* Имя']");
    private By surnameField = By.xpath("//input[@placeholder='* Фамилия']");
    private By addressField = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private By metroField = By.xpath("//input[@placeholder='* Станция метро']");
    private By phoneField = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    private By nextButton = By.xpath("//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");

    // Локаторы второй формы («Про аренду»)
    private By orderDate = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    private By rentalPeriod = By.xpath(".//div[@class='Dropdown-control']");
    private By blackScooterColour = By.xpath(".//label[@for='black']");
    private By greyScooterColour = By.xpath(".//label[@for='grey']");
    private By commentField = By.xpath(".//input[@placeholder='Комментарий для курьера']");

    // Кнопка «Заказать» (вверху/внизу)
    private By orderButton = By.xpath("//button[contains(text(),'Заказать')]");

    // Окно подтверждения «Хотите оформить заказ?»
    private By confirmModal = By.xpath("//div[contains(@class, 'Order_Modal')]");
    private By yesButton = By.xpath("//button[text()='Да']");

    // Кнопка «Заказать»
    private By orderButtonFinal = By.xpath("//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");

    // Сообщение об успешном заказе
    private By orderAcceptHeader = By.xpath("//div[contains(@class,'Order_ModalHeader') and text()='Заказ оформлен']");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openMainPage() {
        driver.get("https://qa-scooter.praktikum-services.ru");
    }

    public void acceptCookies() {
        try {
            WebElement cookieBtn = driver.findElement(By.id("rcc-confirm-button"));
            if (cookieBtn.isDisplayed()) cookieBtn.click();
        } catch (NoSuchElementException ignored) { }
    }

    public void clickOrderButton(String location) {
        int index = location.equals("top") ? 0 : 1;
        WebElement btn = driver.findElements(orderButton).get(index);
        btn.click();
    }

    // Заполняем основную форму
    public void fillPersonalInfo(String name, String surname, String address, String metro, String phone) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).sendKeys(name);
        driver.findElement(surnameField).sendKeys(surname);
        driver.findElement(addressField).sendKeys(address);
        setStationField(metro);
        driver.findElement(phoneField).sendKeys(phone);
    }

    private void setStationField(String fullStationName) {
        driver.findElement(metroField).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By option = By.xpath("//button[contains(@class,'select-search__option') and contains(.,'" + fullStationName + "')]");
        wait.until(ExpectedConditions.elementToBeClickable(option));
        driver.findElement(option).click();
    }
    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }

    // Работа с календарём: выбираем день
    private By calendarDay(String day) {
        return By.xpath("//div[contains(@class,'react-datepicker__day') and text()='" + day + "']");
    }

    public void setOrderDate(String day) {
        driver.findElement(orderDate).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(calendarDay(day)));
        driver.findElement(calendarDay(day)).click();
    }

    // Выбираем срок аренды из выпадающего списка
    public void setRentalPeriod(String period) {
        driver.findElement(rentalPeriod).click();
        By periodOption = By.xpath(
                "//div[contains(@class,'Dropdown-option') and text()='" + period + "']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(periodOption));
        driver.findElement(periodOption).click();
    }

    // Выбираем цвет самоката
    public void setBlackScooterColour() {
        driver.findElement(blackScooterColour).click();
    }

    public void setGreyScooterColour() {
        driver.findElement(greyScooterColour).click();
    }

    // Заполняем комментарий
    public void setCommentField(String comment) {
        driver.findElement(commentField).sendKeys(comment);
    }

//     Нажимаем «Заказать» → появляется окно подтверждения
        public void submitOrder() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(orderButtonFinal));
        btn.click();
    }
//
//    // Проверяем, что окно подтверждения появилось
    public boolean isConfirmationModalDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmModal)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    // Нажимаем «Да» в окне подтверждения
    public void confirmOrder() {
        WebElement yesBtn = wait.until(ExpectedConditions.elementToBeClickable(yesButton));
        yesBtn.click();
    }

//    // Проверяем появление сообщения «Заказ оформлен»
    public boolean isOrderAccepted() {
        try {
            WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(orderAcceptHeader));
            return successMessage.isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}