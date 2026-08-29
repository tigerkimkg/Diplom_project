package ru.iteco.fmhandroid.tests;

import org.junit.Before;
import org.junit.Test;

import io.qameta.allure.kotlin.Description;
import io.qameta.allure.kotlin.Feature;
import io.qameta.allure.kotlin.Severity;
import io.qameta.allure.kotlin.SeverityLevel;
import io.qameta.allure.kotlin.Story;
import ru.iteco.fmhandroid.pages.QuotesPage;
import ru.iteco.fmhandroid.utils.BaseTest;

@Feature("Цитаты")
public class QuotesTest extends BaseTest {

    private QuotesPage quotesPage;

    @Before
    public void setUp() {
        super.setUp();
        quotesPage = new QuotesPage();
        performLogin();
        mainPage.checkMainScreenIsDisplayed();
        mainPage.openQuotesScreen();
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("TC-51: Проверка отображения экрана цитат")
    @Severity(SeverityLevel.NORMAL)
    public void quotesScreenIsDisplayed() {
        quotesPage.checkQuotesScreenIsDisplayed();
        quotesPage.checkAllQuotesAreDisplayed();
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("Проверка отображения заголовка и описания первой цитаты")
    @Severity(SeverityLevel.NORMAL)
    public void firstQuoteIsDisplayed() {
        quotesPage.checkQuotesScreenIsDisplayed();
        quotesPage.checkAllQuotesAreDisplayed();
        quotesPage.checkFirstQuoteCardIsDisplayed();
        quotesPage.clickFirstQuote();
        quotesPage.checkFirstQuoteDescriptionIsDisplayed();
    }
}