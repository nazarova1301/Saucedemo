package tests;

import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static enums.ColorButton.CHECKOUT_BUTTON;
import static user.UserFactory.withAdminPermission;

@Epic("Функционал интернет-магазина Swag Labs")
@Feature("Страница корзины")
@Owner("Nazarova Anna @nazarova1301")
public class CartTest extends BaseTest {

    @BeforeEach
    public void loginUser() {
        loginPage.open();
        loginPage.login(withAdminPermission());
    }

    @TmsLink("Saucedemo")
    @Issue("cart.html")
    @Story("Цвет кнопки чекаута на странице корзины")
    @Severity(SeverityLevel.MINOR)
    @Test
    @DisplayName("Проверка цвета кнопки Checkout в корзине")
    public void checkoutButtonColor() {
        SoftAssertions softly = new SoftAssertions();
        productsPage.switchToCart();

        softly.assertThat(cartPage.checkoutButtonIsVisible()).isTrue();
        softly.assertThat(CHECKOUT_BUTTON.getDisplayColor()).isEqualTo(cartPage.checkoutButtonColor());
        softly.assertAll();
    }
}
