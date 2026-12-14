package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {
    private final By title = By.cssSelector(DATA_TEST_PATTERN.formatted("title"));
    private final By checkoutButton = By.cssSelector(DATA_TEST_PATTERN.formatted("checkout"));

    public CartPage(WebDriver driver) {
        super(driver);
    }

    @Step("Видимость заголовка страницы корзины")
    public boolean pageTitleVisible() {
        return driver.findElement(title).isDisplayed();
    }

    @Step("Получение текста заголовка на странице корзины")
    public String getTitleText() {
        return driver.findElement(title).getText();
    }

    @Step("Получение списка наименований продуктов")
    public ArrayList<String> getProductsNames() {
        List<WebElement> allProducts =
                driver.findElements(By.cssSelector(DATA_TEST_PATTERN.formatted("inventory-item-name")));

        ArrayList<String> names = new ArrayList<>();
        for (WebElement product : allProducts) {
            String productName = product.getText();
            names.add(productName);
        }
        return names;
    }

    @Step("Видимость кнопки чекаута в корзине")
    public boolean checkoutButtonIsVisible() {
        return driver.findElement(checkoutButton).isDisplayed();
    }

    @Step("Цвет кнопки чекаута в корзине")
    public String checkoutButtonColor() {
        return driver.findElement(checkoutButton).getCssValue("background-color");
    }
}
