package tests;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ProductsTest extends BaseTest {

    @Test
    @DisplayName("Проверка добавления товара в корзину")
    @Order(1)
    public void addToCart() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addToCart();

        assertTrue(productsPage.itemsCountVisible());
        assertEquals(productsPage.getCountItems(), "1");
    }
}
