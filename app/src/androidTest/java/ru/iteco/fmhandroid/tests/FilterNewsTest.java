package ru.iteco.fmhandroid.tests;

import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import io.qameta.allure.kotlin.Description;
import io.qameta.allure.kotlin.Feature;
import io.qameta.allure.kotlin.Severity;
import io.qameta.allure.kotlin.SeverityLevel;
import io.qameta.allure.kotlin.Story;
import ru.iteco.fmhandroid.R;
import ru.iteco.fmhandroid.pages.CreateEditNewsPage;
import ru.iteco.fmhandroid.pages.FilterNewsPage;
import ru.iteco.fmhandroid.utils.BaseTest;

@Feature("Фильтрация новостей")
public class FilterNewsTest extends BaseTest {

    private FilterNewsPage filterNewsPage;
    private CreateEditNewsPage createEditNewsPage;

    @Before
    public void setUp() {
        super.setUp();
        createEditNewsPage = new CreateEditNewsPage();
        filterNewsPage = new FilterNewsPage();
        performLogin();
        mainPage.checkMainScreenIsDisplayed();
    }

    private void navigateToNewsScreen() {
        mainPage.openMenu();
        mainPage.checkNewsOptionIsDisplayed();
        mainPage.clickNews();
        newsPage.checkFilterButtonIsDisplayed();
        newsPage.clickFilterButton();
        filterNewsPage.checkFilterScreenIsDisplayed();
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("TC-27: Проверка отображения экрана фильтрации новостей в Панели управления")
    @Severity(SeverityLevel.NORMAL)
    public void filterScreenElementsAreDisplayed() {
        navigateToControlPanel();
        controlPanelPage.clickFilterButton();
        filterNewsPage.checkFilterScreenIsDisplayed();
        filterNewsPage.checkFilterElementsAreDisplayed();
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("Проверка фильтрации новостей по категории Объявление, диапазону дат " +
            "и статусу АКТИВНА на экране Панели управления")
    @Severity(SeverityLevel.NORMAL)
    public void filterNewsByCategoryRangeDateActiveStatus() {
        String category = "Объявление";
        String uniqueTitle1 = "Тестовая новость 1 " + System.currentTimeMillis();
        String description1 = "Описание тестовой новости 1 " + System.currentTimeMillis();
        String uniqueTitle2 = "Тестовая новость 2 " + System.currentTimeMillis();
        String description2 = "Описание тестовой новости 2 " + System.currentTimeMillis();
        LocalDate futureDate1 = LocalDate.now();
        LocalDate futureDate2 = LocalDate.now().plusDays(30);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        String publicationDate1 = futureDate1.format(formatter);
        String publicationDate2 = futureDate2.format(formatter);
        String publicationTime = "12:00";

        navigateToControlPanel();
        controlPanelPage.clickAddNewsButton();
        createEditNewsPage.createNews(
                category,
                uniqueTitle1,
                publicationDate1,
                publicationTime,
                description1
        );
        controlPanelPage.checkControlPanelIsDisplayed();
        controlPanelPage.checkNewsCardExistsByTitle(uniqueTitle1);
        controlPanelPage.clickAddNewsButton();
        createEditNewsPage.createNews(
                category,
                uniqueTitle2,
                publicationDate2,
                publicationTime,
                description2
        );
        controlPanelPage.checkControlPanelIsDisplayed();
        controlPanelPage.checkNewsCardExistsByTitle(uniqueTitle2);

        LocalDate startDate = LocalDate.now();
        LocalDate endDate = LocalDate.now().plusDays(30);

        String startStr = startDate.format(formatter);
        String endStr = endDate.format(formatter);

        int expectedIcon = R.raw.icon_advertisement;

        controlPanelPage.clickFilterButton();
        filterNewsPage.checkFilterScreenIsDisplayed();
        filterNewsPage.checkFilterElementsAreDisplayed();
        filterNewsPage.applyFilterByCategoryDateActiveStatus("Объявление", startStr, endStr);
        controlPanelPage.checkControlPanelIsDisplayed();
        controlPanelPage.checkNewsListIsDisplayed();
        controlPanelPage.verifyAllNewsMatchFilter(expectedIcon, startDate, endDate, "АКТИВНА");

        controlPanelPage.deleteNewsByTitleWithConfirmation(uniqueTitle1);
        controlPanelPage.checkNewsCardNotExistsByTitle(uniqueTitle1);

        controlPanelPage.deleteNewsByTitleWithConfirmation(uniqueTitle2);
        controlPanelPage.checkNewsCardNotExistsByTitle(uniqueTitle2);
    }

    @Test
    @Story("Негативные сценарии")
    @Description("TC-30: Проверка фильтрации с начальной датой позже конечной")
    @Severity(SeverityLevel.NORMAL)
    public void filterNewsWithStartDateAfterEndDate() {
        LocalDate startDate = LocalDate.now().plusDays(30);
        LocalDate endDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        String startStr = startDate.format(formatter);
        String endStr = endDate.format(formatter);

        navigateToControlPanel();
        controlPanelPage.clickFilterButton();
        filterNewsPage.checkFilterScreenIsDisplayed();
        filterNewsPage.checkFilterElementsAreDisplayed();

        int startDateInputId = R.id.news_item_publish_date_start_text_input_edit_text;
        int endDateInputId = R.id.news_item_publish_date_end_text_input_edit_text;

        filterNewsPage.enterPublicationDate(startDateInputId, startStr);
        filterNewsPage.enterPublicationDate(endDateInputId, endStr);
        filterNewsPage.clickFilterButton();

        controlPanelPage.checkControlPanelIsDisplayed();
        controlPanelPage.checkEmptyNewsListMessageOnControlPanelIsDisplayed();
    }
}