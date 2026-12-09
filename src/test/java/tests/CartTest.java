package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static enums.ColorButton.CHECKOUT_BUTTON;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.withAdminPermission;

public class CartTest extends BaseTest {

    @BeforeEach
    public void loginUser() {
        loginPage.open();
        loginPage.login(withAdminPermission());
    }

    @Test
    @DisplayName("Проверка цвета кнопки Checkout в корзине")
    public void checkoutButtonColor() {
        productsPage.switchToCart();

        assertTrue(cartPage.checkoutButtonIsVisible());
        assertEquals(CHECKOUT_BUTTON.getDisplayColor(), cartPage.checkoutButtonColor());
    }
}
