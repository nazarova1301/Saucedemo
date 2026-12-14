package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Страница каталога
 */

public class ProductsPage extends BasePage {
    private static final String ADD_TO_CART =
            "//*[text()='%s']//ancestor::div[@class='inventory_item']//child::button[text()='Add to cart']";
    private final By title = By.cssSelector(DATA_TEST_PATTERN.formatted("title"));
    private final By itemsCountInCart = By.cssSelector(DATA_TEST_PATTERN.formatted("shopping-cart-badge"));
    private final By cartButton = By.cssSelector(DATA_TEST_PATTERN.formatted("shopping-cart-link"));
    private final By checkoutButton = By.cssSelector(DATA_TEST_PATTERN.formatted("checkout"));

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Видимость заголовка страницы каталога")
    public boolean pageTitleVisible() {
        return driver.findElement(title).isDisplayed();
    }

    @Step("Получение текста заголовка на странице каталога")
    public String getTitleText() {
        return driver.findElement(title).getText();
    }

    @Step("Получение текущей ссылки")
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    @Step("Добавление товара в корзину")
    public void addProductToCart(String goodsName) {
        By addToCartButton = By.xpath(ADD_TO_CART.formatted(goodsName));
        driver.findElement(addToCartButton).click();
    }

    @Step("Видимость каунтера на иконке корзины")
    public boolean itemsCounterVisible() {
        return driver.findElement(itemsCountInCart).isDisplayed();
    }

    @Step("Цвет каунтера на иконке корзины")
    public String checkCounterColor() {
        return driver.findElement(itemsCountInCart).getCssValue("background-color");
    }

    @Step("Получение количества товаров в каунтере")
    public int getCounterItems() {
        return Integer.parseInt(driver.findElement(itemsCountInCart).getText());
    }

    @Step("Переход на страницу корзины")
    public void switchToCart() {
        driver.findElement(cartButton).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutButton));
    }
}
