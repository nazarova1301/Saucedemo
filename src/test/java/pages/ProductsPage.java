package pages;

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

    public boolean pageTitleVisible() {
        return driver.findElement(title).isDisplayed();
    }

    public String getTitleText() {
        return driver.findElement(title).getText();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void addProductToCart(String goodsName) {
        By addToCartButton = By.xpath(ADD_TO_CART.formatted(goodsName));
        driver.findElement(addToCartButton).click();
    }

    public boolean itemsCounterVisible() {
        return driver.findElement(itemsCountInCart).isDisplayed();
    }

    public String checkCounterColor() {
        return driver.findElement(itemsCountInCart).getCssValue("background-color");
    }

    public int getCounterItems() {
        return Integer.parseInt(driver.findElement(itemsCountInCart).getText());
    }

    public void switchToCart() {
        driver.findElement(cartButton).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutButton));
    }
}
