package ru.iteco.fmhandroid.tests;

import org.junit.Before;
import org.junit.Test;

import io.qameta.allure.kotlin.Description;
import io.qameta.allure.kotlin.Feature;
import io.qameta.allure.kotlin.Severity;
import io.qameta.allure.kotlin.SeverityLevel;
import io.qameta.allure.kotlin.Story;
import ru.iteco.fmhandroid.pages.AboutPage;
import ru.iteco.fmhandroid.utils.BaseTest;

@Feature("О приложении")
public class AboutTest extends BaseTest {

    private AboutPage aboutPage;

    @Before
    public void setUp() {
        super.setUp();
        aboutPage = new AboutPage();
        performLogin();
        mainPage.checkMainScreenIsDisplayed();
        mainPage.openMenu();
        mainPage.clickAbout();
        aboutPage.checkAllElementsAreDisplayed();
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("TC-19: Проверка отображения элементов экрана 'О приложении'")
    @Severity(SeverityLevel.NORMAL)
    public void aboutScreenElementsAreDisplayed() {
        aboutPage.checkAllElementsAreDisplayed();
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("Проверка, что версия приложения соответствует ожидаемой")
    @Severity(SeverityLevel.NORMAL)
    public void appVersionIsCorrect() {
        aboutPage.checkVersionIsCorrect();
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("Проверка, что ссылка на политику конфиденциальности соответствует ожидаемой")
    @Severity(SeverityLevel.NORMAL)
    public void privacyPolicyIsCorrect() {
        aboutPage.checkPrivacyPolicyIsCorrect();
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("Проверка, что ссылка на пользовательское соглашение соответствует ожидаемой")
    @Severity(SeverityLevel.NORMAL)
    public void termsOfUseIsCorrect() {
        aboutPage.checkTermsOfUseIsCorrect();
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("Проверка, что информация о компании соответствует ожидаемой")
    @Severity(SeverityLevel.MINOR)
    public void companyInfoIsCorrect() {
        aboutPage.checkCompanyInfoIsCorrect();
    }
}