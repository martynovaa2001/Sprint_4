package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Локаторы
    private By cookiesAcceptButton = By.id("rcc-confirm-button");
    private By accordionToggle = By.className("accordion__button");
    private By answerBlock = By.className("accordion__panel");

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Открывает главную страницу
    public void open() {
        driver.get("https://qa-scooter.praktikum-services.ru"); // замените на реальный URL
    }

    // Принимает куки, если кнопка есть
    public void acceptCookiesIfPresent() {
        if (!driver.findElements(cookiesAcceptButton).isEmpty()) {
            driver.findElement(cookiesAcceptButton).click();
        }
    }

    // Кликает по конкретному переключателю аккордеона (по индексу)
    public void clickAccordionToggle(int index) {
        WebElement toggle = driver.findElements(accordionToggle).get(index);
        wait.until(ExpectedConditions.elementToBeClickable(toggle));
        toggle.click();
    }

    // Возвращает текст ответа по индексу
    public String getAnswerText(int index) {
        return driver.findElements(answerBlock)
                .get(index)
                .getText()
                .trim();
    }

    // Проверяет видимость ответа по индексу
    public void awaitAnswerIsVisible(int index) {
        wait.until(ExpectedConditions.visibilityOf(driver.findElements(answerBlock).get(index)));
    }
}