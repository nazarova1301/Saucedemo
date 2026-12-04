package tests;

import org.junit.jupiter.api.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProductsTest extends BaseTest {
    List<String> goodsList =
            List.of("Sauce Labs Bike Light",
                    "Sauce Labs Fleece Jacket",
                    "Test.allTheThings() T-Shirt (Red)");

    @BeforeEach
    public void loginUser() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    @DisplayName("Проверка добавления одного товара в корзину")
    public void addProductToCart() {
        productsPage.addProductToCart("Sauce Labs Bike Light");

        assertTrue(productsPage.itemsCounterVisible());
        assertEquals("rgba(226, 35, 26, 1)", productsPage.checkCounterColor());
        assertEquals(1, productsPage.getCounterItems());
    }

    @Test
    @DisplayName("Проверка добавления нескольких товаров в корзину")
    public void addFewProductsToCart() {
        for (String goods : goodsList) {
            productsPage.addProductToCart(goods);
        }

        assertTrue(productsPage.itemsCounterVisible());
        assertEquals("rgba(226, 35, 26, 1)", productsPage.checkCounterColor());
        assertEquals(goodsList.size(), productsPage.getCounterItems());
    }

    @Test
    @DisplayName("Проверка перехода в корзину")
    public void switchToCart() {
        productsPage.switchToCart();

        assertTrue(cartPage.pageTitleVisible());
        assertEquals("Your Cart", cartPage.getTitleText());
    }

    @Test
    @DisplayName("Проверка соответствия добавленных товаров в корзине")
    public void checkCorrespondProductsToCart() {
        for (String goods : goodsList) {
            productsPage.addProductToCart(goods);
        }
        productsPage.switchToCart();

        assertEquals(goodsList, cartPage.getProductsNames());
        assertTrue(cartPage.getProductsNames().contains("Sauce Labs Fleece Jacket"));
    }
}
