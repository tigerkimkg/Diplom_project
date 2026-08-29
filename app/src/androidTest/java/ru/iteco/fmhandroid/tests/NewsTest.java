package ru.iteco.fmhandroid.tests;

import org.junit.Before;
import org.junit.Test;

import io.qameta.allure.kotlin.Description;
import io.qameta.allure.kotlin.Feature;
import io.qameta.allure.kotlin.Severity;
import io.qameta.allure.kotlin.SeverityLevel;
import io.qameta.allure.kotlin.Story;
import ru.iteco.fmhandroid.pages.NewsPage;
import ru.iteco.fmhandroid.utils.BaseTest;

@Feature("Новости")
public class NewsTest extends BaseTest {

    private NewsPage newsPage;

    @Before
    public void setUp() {
        super.setUp();
        newsPage = new NewsPage();
        performLogin();
        mainPage.checkMainScreenIsDisplayed();
        mainPage.openMenu();
        mainPage.clickNews();
        newsPage.checkNewsScreenIsDisplayed();
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("TC-18: Проверка отображения элементов экрана новостей")
    @Severity(SeverityLevel.CRITICAL)
    public void newsScreenElementsAreDisplayed() {
        newsPage.checkAllButtonsAreDisplayed();
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("TC-21: Проверка отображения списка новостей или сообщения " +
            "о пустом списке на экрана новостей")
    @Severity(SeverityLevel.CRITICAL)
    public void newsScreenListNewsIsDisplayed() {
        newsPage.checkNewsListOrEmptyMessage();
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("Проверка кликабельности кнопок на экране новостей")
    @Severity(SeverityLevel.CRITICAL)
    public void newsScreenButtonsAreClickable() {
        newsPage.checkAllButtonsOnNewsScreenAreClickable();
    }
}