package pages;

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

    public boolean pageTitleVisible() {
        return driver.findElement(title).isDisplayed();
    }

    public String getTitleText() {
        return driver.findElement(title).getText();
    }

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

    public boolean checkoutButtonIsVisible() {
        return driver.findElement(checkoutButton).isDisplayed();
    }

    public String checkoutButtonColor() {
        return driver.findElement(checkoutButton).getCssValue("background-color");
    }
}
