package tests;

import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.*;

import java.util.List;

import static enums.ColorButton.CART_COUNTER;
import static enums.ProductName.*;
import static enums.TitleNaming.CART;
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
        SoftAssertions softly = new SoftAssertions();
        productsPage.addProductToCart(PRODUCT_2.getProductName());

        softly.assertThat(productsPage.itemsCounterVisible()).isTrue();
        softly.assertThat(CART_COUNTER.getDisplayColor()).isEqualTo(productsPage.checkCounterColor());
        softly.assertThat(1).isEqualTo(productsPage.getCounterItems());
        softly.assertAll();
    }

    @TmsLink("Saucedemo")
    @Story("Добавление нескольких товаров в корзину")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    @DisplayName("Проверка добавления нескольких товаров в корзину")
    public void addFewProductsToCart() {
        SoftAssertions softly = new SoftAssertions();
        for (String goods : goodsList) {
            productsPage.addProductToCart(goods);
        }

        softly.assertThat(productsPage.itemsCounterVisible()).isTrue();
        softly.assertThat(CART_COUNTER.getDisplayColor()).isEqualTo(productsPage.checkCounterColor());
        softly.assertThat(goodsList.size()).isEqualTo(productsPage.getCounterItems());
        softly.assertAll();
    }

    @TmsLink("Saucedemo")
    @Story("Успешный переход на страницу корзины")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    @DisplayName("Проверка перехода в корзину")
    public void switchToCart() {
        SoftAssertions softly = new SoftAssertions();
        productsPage.switchToCart();

        softly.assertThat(cartPage.pageTitleVisible()).isTrue();
        softly.assertThat(CART.getDisplayName()).isEqualTo(cartPage.getTitleText());
        softly.assertAll();
    }

    @TmsLink("Saucedemo")
    @Story("Товары в корзине соответствуют ранее добавленным товарам из каталога")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    @DisplayName("Проверка соответствия добавленных товаров в корзине")
    public void checkCorrespondProductsToCart() {
        SoftAssertions softly = new SoftAssertions();
        for (String goods : goodsList) {
            productsPage.addProductToCart(goods);
        }
        productsPage.switchToCart();

        softly.assertThat(goodsList).isEqualTo(cartPage.getProductsNames());
        softly.assertThat(cartPage.getProductsNames()).contains("Sauce Labs Fleece Jacket");
        softly.assertAll();
    }
}
