package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.*;

import java.util.List;

import static enums.ColorButton.CART_COUNTER;
import static enums.ProductName.*;
import static enums.TitleNaming.CART;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.withAdminPermission;

@Epic("Функционал интернет-магазина Swag Labs")
@Feature("Страница каталога")
@Owner("Nazarova Anna @nazarova1301")
public class ProductsTest extends BaseTest {
    List<String> goodsList =
            List.of(PRODUCT_2.getProductName(), PRODUCT_4.getProductName(), PRODUCT_6.getProductName());

    @BeforeEach
    public void loginUser() {
        loginPage.open();
        loginPage.login(withAdminPermission());
    }

    @TmsLink("Saucedemo")
    @Story("Добавление одного товара в корзину")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    @DisplayName("Проверка добавления одного товара в корзину")
    public void addProductToCart() {
        productsPage.addProductToCart(PRODUCT_2.getProductName());

        assertTrue(productsPage.itemsCounterVisible());
        assertEquals(CART_COUNTER.getDisplayColor(), productsPage.checkCounterColor());
        assertEquals(1, productsPage.getCounterItems());
    }

    @TmsLink("Saucedemo")
    @Story("Добавление нескольких товаров в корзину")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    @DisplayName("Проверка добавления нескольких товаров в корзину")
    public void addFewProductsToCart() {
        for (String goods : goodsList) {
            productsPage.addProductToCart(goods);
        }

        assertTrue(productsPage.itemsCounterVisible());
        assertEquals(CART_COUNTER.getDisplayColor(), productsPage.checkCounterColor());
        assertEquals(goodsList.size(), productsPage.getCounterItems());
    }

    @TmsLink("Saucedemo")
    @Story("Успешный переход на страницу корзины")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    @DisplayName("Проверка перехода в корзину")
    public void switchToCart() {
        productsPage.switchToCart();

        assertTrue(cartPage.pageTitleVisible());
        assertEquals(CART.getDisplayName(), cartPage.getTitleText());
    }

    @TmsLink("Saucedemo")
    @Story("Товары в корзине соответствуют ранее добавленным товарам из каталога")
    @Severity(SeverityLevel.CRITICAL)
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
