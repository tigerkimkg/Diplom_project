package ru.iteco.fmhandroid.tests;

import androidx.test.espresso.Espresso;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import io.qameta.allure.kotlin.Description;
import io.qameta.allure.kotlin.Feature;
import io.qameta.allure.kotlin.Severity;
import io.qameta.allure.kotlin.SeverityLevel;
import io.qameta.allure.kotlin.Story;
import ru.iteco.fmhandroid.utils.BaseTest;

@Feature("Главный экран")
public class MainScreenTest extends BaseTest {

    @Before
    public void setUp() {
        super.setUp();
        performLogin();
        mainPage.checkMainScreenIsDisplayed();
    }

    @After
    public void tearDown() {
        performLogout();
        authPage.checkAuthorizationScreenIsDisplayed();
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("TC-15: Проверка отображения элементов главного экрана")
    @Severity(SeverityLevel.CRITICAL)
    public void mainScreenElementsAreDisplayed() {
        mainPage.checkBurgerButtonIsDisplayed();
        mainPage.checkQuotesButtonIsDisplayed();
        mainPage.checkProfileButtonIsDisplayed();
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("TC-16: Проверка открытия всплывающего меню")
    @Severity(SeverityLevel.CRITICAL)
    public void menuOpensWhenBurgerButtonClicked() {
        mainPage.openMenu();
        mainPage.checkMainOptionIsDisplayed();
        mainPage.checkNewsOptionIsDisplayed();
        mainPage.checkAboutOptionIsDisplayed();

        Espresso.pressBack();
    }
}