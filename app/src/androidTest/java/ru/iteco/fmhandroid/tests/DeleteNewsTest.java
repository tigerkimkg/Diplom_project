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
import ru.iteco.fmhandroid.pages.ControlPanelPage;
import ru.iteco.fmhandroid.pages.CreateEditNewsPage;
import ru.iteco.fmhandroid.utils.BaseTest;

@Feature("Удаление новостей")
public class DeleteNewsTest extends BaseTest {

    private ControlPanelPage controlPanelPage;
    private CreateEditNewsPage createEditNewsPage;

    private String title;

    @Before
    public void setUp() {
        super.setUp();
        controlPanelPage = new ControlPanelPage();
        createEditNewsPage = new CreateEditNewsPage();
        performLogin();
        mainPage.checkMainScreenIsDisplayed();
        navigateToControlPanel();

        String category = "Профсоюз";
        title = "Исходная новость " + System.currentTimeMillis();
        String description = "Исходное описание " + System.currentTimeMillis();
        LocalDate futureDate = LocalDate.now().plusDays(1);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        String publicationDate = futureDate.format(formatter);
        String publicationTime = "12:00";
        String author = "Лебедев Д.А.";
        String status = "АКТИВНА";

        createTestNews(category, title, publicationDate, publicationTime, author, status, description);
    }

    private void createTestNews(String category, String title, String date, String time,
                                String author, String status, String description) {
        controlPanelPage.clickAddNewsButton();
        createEditNewsPage.checkCreateNewsScreenIsDisplayed();
        createEditNewsPage.createNews(
                category,
                title,
                date,
                time,
                description
        );
        controlPanelPage.checkControlPanelIsDisplayed();
        controlPanelPage.checkNewsCardExistsByTitle(title);
        controlPanelPage.verifyCardParameters(
                title,
                date,
                author,
                status,
                description
        );
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("TC-49: Проверка удаления новости с подтверждением")
    @Severity(SeverityLevel.CRITICAL)
    public void deleteNewsWithConfirmation() {
        controlPanelPage.deleteNewsByTitleWithConfirmation(title);
        controlPanelPage.checkNewsCardNotExistsByTitle(title);
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("TC-50: Проверка отмены удаления новости")
    @Severity(SeverityLevel.NORMAL)
    public void cancelDeleteNews() {
        controlPanelPage.deleteNewsByTitleWithCancellation(title);
        controlPanelPage.checkNewsCardExistsByTitle(title);

        controlPanelPage.deleteNewsByTitleWithConfirmation(title);
        controlPanelPage.checkNewsCardNotExistsByTitle(title);
    }
}