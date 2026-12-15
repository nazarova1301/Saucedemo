package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import user.User;

/**
 * Страница авторизации
 */

public class LoginPage extends BasePage {
    private final By loginInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By submitBtn = By.id("login-button");
    private final By error = By.cssSelector(String.format(DATA_TEST_PATTERN, "error"));

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открытие необходимой страницы")
    public LoginPage open() {
        driver.get(BASE_URL);
        return this;
    }

    @Step("Авторизация: ввод имени пользователя ({user.email})")
    public LoginPage setLoginInput(User user) {
        driver.findElement(loginInput).sendKeys(user.getEmail());
        return this;
    }

    @Step("Авторизация: ввод пароля ({user.password})")
    public LoginPage setPasswordInput(User user) {
        driver.findElement(passwordInput).sendKeys(user.getPassword());
        return this;
    }

    @Step("Авторизация: нажатие кнопки Login")
    public ProductsPage submitLogin() {
        driver.findElement(submitBtn).click();
        return new ProductsPage(driver);
    }

    @Step("Авторизация: имя пользователя ({user.email}) и пароль ({user.password})")
    public void login(User user) {
        driver.findElement(loginInput).sendKeys(user.getEmail());
        driver.findElement(passwordInput).sendKeys(user.getPassword());
        driver.findElement(submitBtn).click();
    }

    @Step("Видимость сообщения с ошибкой")
    public boolean errorMsgVisible() {
        return driver.findElement(error).isDisplayed();
    }

    @Step("Получение текста ошибки")
    public String getErrorMsgText() {
        return driver.findElement(error).getText();
    }
}
