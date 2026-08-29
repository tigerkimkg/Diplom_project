package ru.iteco.fmhandroid.tests;

import org.junit.Before;
import org.junit.Test;

import io.qameta.allure.kotlin.Description;
import io.qameta.allure.kotlin.Feature;
import io.qameta.allure.kotlin.Severity;
import io.qameta.allure.kotlin.SeverityLevel;
import io.qameta.allure.kotlin.Story;
import ru.iteco.fmhandroid.utils.BaseTest;

@Feature("Выход из аккаунта")
public class LogoutTest extends BaseTest {

    @Before
    public void setUp() {
        super.setUp();
        performLogin();
        mainPage.checkMainScreenIsDisplayed();
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("TC-53: Проверка выхода из аккаунта")
    @Severity(SeverityLevel.CRITICAL)
    public void successfulLogout() {
        performLogout();
        authPage.checkAuthorizationScreenIsDisplayed();
    }
}