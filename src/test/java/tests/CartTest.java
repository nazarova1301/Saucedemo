package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CartTest extends BaseTest {

    @BeforeEach
    public void loginUser() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    @DisplayName("Проверка цвета кнопки Checkout в корзине")
    public void checkoutButtonColor() {
        productsPage.switchToCart();

        assertTrue(cartPage.checkoutButtonIsVisible());
        assertEquals("rgba(61, 220, 145, 1)", cartPage.checkoutButtonColor());
    }
}
