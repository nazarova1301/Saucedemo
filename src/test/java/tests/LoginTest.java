package tests;

import enums.LoginCase;
import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import user.User;

import static enums.TitleNaming.PRODUCTS;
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
        SoftAssertions softly = new SoftAssertions();
        loginPage.open();
        User testUser = new User(loginCase.getUserName(), loginCase.getPassword());
        loginPage.login(testUser);

        softly.assertThat(loginPage.errorMsgVisible()).isTrue();
        softly.assertThat(loginCase.getErrorMessage()).isEqualTo(loginPage.getErrorMsgText());
        softly.assertAll();
    }

    @TmsLink("Saucedemo")
    @Story("Успешная авторизация пользователя")
    @Severity(SeverityLevel.BLOCKER)
    @RepeatedTest(3)
    @DisplayName("Проверка авторизации с корректными данными")
    @Tag("Success")
    @Order(1)
    public void correctLogin() {
        SoftAssertions softly = new SoftAssertions();
        loginPage.open()
                .setLoginInput(withAdminPermission())
                .setPasswordInput(withAdminPermission())
                .submitLogin();

        softly.assertThat(productsPage.getCurrentUrl()).isEqualTo(BASE_URL + "inventory.html");
        softly.assertThat(productsPage.getCurrentUrl()).contains("inventory.html");

        softly.assertThat(productsPage.pageTitleVisible()).isTrue();
        softly.assertThat(PRODUCTS.getDisplayName()).isEqualTo(productsPage.getTitleText(),
                "Заголовок страницы не соответствует");
        softly.assertAll();
    }
}
