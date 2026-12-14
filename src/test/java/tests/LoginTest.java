package tests;

import enums.LoginCase;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import user.User;

import static enums.TitleNaming.PRODUCTS;
import static org.junit.jupiter.api.Assertions.*;
import static pages.BasePage.BASE_URL;
import static user.UserFactory.withAdminPermission;

@Epic("Функционал интернет-магазина Swag Labs")
@Feature("Страница авторизации пользователя")
@Owner("Nazarova Anna @nazarova1301")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LoginTest extends BaseTest {

    @TmsLink("Saucedemo")
    @Story("Авторизация с невалидными данными")
    @ParameterizedTest(name = "Проверка входа: {0}")
    @EnumSource(LoginCase.class)
    @Order(2)

    public void incorrectLogin(LoginCase loginCase) {
        loginPage.open();
        User testUser = new User(loginCase.getUserName(), loginCase.getPassword());
        loginPage.login(testUser);

        assertTrue(loginPage.errorMsgVisible());
        assertEquals(loginCase.getErrorMessage(), loginPage.getErrorMsgText());
    }

    @TmsLink("Saucedemo")
    @Story("Успешная авторизация пользователя")
    @Severity(SeverityLevel.BLOCKER)
    @RepeatedTest(3)
    @DisplayName("Проверка авторизации с корректными данными")
    @Tag("Success")
    @Order(1)
    public void correctLogin() {
        loginPage.open();
        loginPage.login(withAdminPermission());

        assertEquals(BASE_URL + "inventory.html", productsPage.getCurrentUrl());
        assertTrue(productsPage.getCurrentUrl().contains("inventory.html"));

        assertTrue(productsPage.pageTitleVisible());
        assertEquals(PRODUCTS.getDisplayName(), productsPage.getTitleText(),
                "Заголовок страницы не соответствует");
    }
}
