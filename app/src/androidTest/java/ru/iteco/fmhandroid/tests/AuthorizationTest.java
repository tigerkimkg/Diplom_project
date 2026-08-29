package ru.iteco.fmhandroid.tests;

import org.junit.Test;

import io.qameta.allure.kotlin.Description;
import io.qameta.allure.kotlin.Feature;
import io.qameta.allure.kotlin.Severity;
import io.qameta.allure.kotlin.SeverityLevel;
import io.qameta.allure.kotlin.Story;
import ru.iteco.fmhandroid.utils.BaseTest;

@Feature("Авторизация")
public class AuthorizationTest extends BaseTest {

    @Test
    @Story("Позитивные сценарии")
    @Description("Проверка входа с валидными логином и паролем")
    @Severity(SeverityLevel.BLOCKER)
    public void successfulLogin() {
        performLogin();
        mainPage.checkMainScreenIsDisplayed();
    }

    @Test
    @Story("Негативные сценарии")
    @Description("TC-02: Проверка входа с неверным логином")
    @Severity(SeverityLevel.CRITICAL)
    public void loginWithInvalidLogin() {
        authPage.enterLogin("wrong");
        authPage.enterPassword("password2");
        checkErrorMessage("Что-то пошло не так. Попробуйте позднее.",
                () -> authPage.clickSignIn());
    }

    @Test
    @Story("Негативные сценарии")
    @Description("TC-03: Проверка входа с неверным паролем")
    @Severity(SeverityLevel.CRITICAL)
    public void loginWithInvalidPassword() {
        authPage.enterLogin("login2");
        authPage.enterPassword("wrong");
        checkErrorMessage("Что-то пошло не так. Попробуйте позднее.",
                () -> authPage.clickSignIn());
    }

    @Test
    @Story("Негативные сценарии")
    @Description("TC-04: Проверка входа без ввода логина")
    @Severity(SeverityLevel.CRITICAL)
    public void loginWithoutLogin() {
        authPage.enterPassword("password2");
        checkErrorMessage("Логин и пароль не могут быть пустыми",
                () -> authPage.clickSignIn());
    }

    @Test
    @Story("Негативные сценарии")
    @Description("TC-04: Проверка входа без ввода пароля")
    @Severity(SeverityLevel.CRITICAL)
    public void loginWithoutPassword() {
        authPage.enterLogin("login2");
        checkErrorMessage("Логин и пароль не могут быть пустыми",
                () -> authPage.clickSignIn());
    }

    @Test
    @Story("Негативные сценарии")
    @Description("TC-06: Проверка входа с пустыми полями")
    @Severity(SeverityLevel.CRITICAL)
    public void loginWithEmptyFields() {
        authPage.clickSignIn();
        checkErrorMessage("Логин и пароль не могут быть пустыми",
                () -> authPage.clickSignIn());
    }

    @Test
    @Story("Негативные сценарии")
    @Description("TC-02: Проверка входа с пробелом в начале логина")
    @Severity(SeverityLevel.CRITICAL)
    public void loginWithLeadingSpaceInLogin() {
        authPage.enterLogin(" login2");
        authPage.enterPassword("password2");
        checkErrorMessage("Что-то пошло не так. Попробуйте позднее.",
                () -> authPage.clickSignIn());
    }

    @Test
    @Story("Негативные сценарии")
    @Description("TC-03: Проверка входа с пробелом в начале пароля")
    @Severity(SeverityLevel.CRITICAL)
    public void loginWithLeadingSpaceInPassword() {
        authPage.enterLogin("login2");
        authPage.enterPassword(" password2");
        checkErrorMessage("Что-то пошло не так. Попробуйте позднее.",
                () -> authPage.clickSignIn());
    }

    @Test
    @Story("Негативные сценарии")
    @Description("TC-02: Проверка входа с пробелом в конце логина")
    @Severity(SeverityLevel.CRITICAL)
    public void loginWithTrailingSpaceInLogin() {
        authPage.enterLogin("login2 ");
        authPage.enterPassword("password2");
        checkErrorMessage("Что-то пошло не так. Попробуйте позднее.",
                () -> authPage.clickSignIn());
    }

    @Test
    @Story("Негативные сценарии")
    @Description("TC-03: Проверка входа с пробелом в конце пароля")
    @Severity(SeverityLevel.CRITICAL)
    public void loginWithTrailingSpaceInPassword() {
        authPage.enterLogin("login2");
        authPage.enterPassword("password2 ");
        checkErrorMessage("Что-то пошло не так. Попробуйте позднее.",
                () -> authPage.clickSignIn());
    }

    @Test
    @Story("Негативные сценарии")
    @Description("TC-02: Проверка входа с логином в верхнем регистре")
    @Severity(SeverityLevel.CRITICAL)
    public void loginWithUppercaseLogin() {
        authPage.enterLogin("LOGIN2");
        authPage.enterPassword("password2");
        checkErrorMessage("Что-то пошло не так. Попробуйте позднее.",
                () -> authPage.clickSignIn());
    }

    @Test
    @Story("Негативные сценарии")
    @Description("TC-03: Проверка входа с паролем в верхнем регистре")
    @Severity(SeverityLevel.CRITICAL)
    public void loginWithUppercasePassword() {
        authPage.enterLogin("login2");
        authPage.enterPassword("PASSWORD2");
        checkErrorMessage("Что-то пошло не так. Попробуйте позднее.",
                () -> authPage.clickSignIn());
    }

    @Test
    @Story("Негативные сценарии")
    @Description("TC-02: Проверка входа со спецсимволами в логине")
    @Severity(SeverityLevel.CRITICAL)
    public void loginWithSpecCharsInLogin() {
        authPage.enterLogin("$login2");
        authPage.enterPassword("password2");
        checkErrorMessage("Что-то пошло не так. Попробуйте позднее.",
                () -> authPage.clickSignIn());
    }

    @Test
    @Story("Негативные сценарии")
    @Description("TC-03: Проверка входа со спецсимволами в пароле")
    @Severity(SeverityLevel.CRITICAL)
    public void loginWithSpecCharsInPassword() {
        authPage.enterLogin("login2");
        authPage.enterPassword("%password2");
        checkErrorMessage("Что-то пошло не так. Попробуйте позднее.",
                () -> authPage.clickSignIn());
    }
}