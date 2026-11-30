package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Страница каталога */

public class ProductsPage extends BasePage {
    private final By title = By.cssSelector(DATA_TEST_PATTERN.formatted("title"));
    private final By addBtn = By.cssSelector(DATA_TEST_PATTERN.formatted("add-to-cart-sauce-labs-backpack"));
    private final By itemsCountInCart = By.cssSelector(DATA_TEST_PATTERN.formatted("shopping-cart-badge"));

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

    public void addToCart() {
        driver.findElement(addBtn).click();
    }

    public boolean itemsCountVisible() {
        return driver.findElement(itemsCountInCart).isDisplayed();
    }

    public String getCountItems() {
        return driver.findElement(itemsCountInCart).getText();
    }
}
