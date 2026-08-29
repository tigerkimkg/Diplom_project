package ru.iteco.fmhandroid.tests;

import org.junit.After;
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

@Feature("Редактирование новостей")
public class EditNewsTest extends BaseTest {
    private ControlPanelPage controlPanelPage;
    private CreateEditNewsPage createEditNewsPage;
    private String originalTitle;
    private DateTimeFormatter formatter;
    private String author;
    private String updatedTitle;

    @Before
    public void setUp() {
        super.setUp();
        controlPanelPage = new ControlPanelPage();
        createEditNewsPage = new CreateEditNewsPage();
        performLogin();
        mainPage.checkMainScreenIsDisplayed();
        navigateToControlPanel();

        String category = "Профсоюз";
        originalTitle = "Исходная новость " + System.currentTimeMillis();
        String originalDescription = "Исходное описание " + System.currentTimeMillis();
        LocalDate originalFutureDate = LocalDate.now().plusDays(1);
        formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        String originalPublicationDate = originalFutureDate.format(formatter);
        String originalPublicationTime = "12:00";
        author = "Лебедев Д.А.";
        String originalStatus = "АКТИВНА";

        createTestNews(category, originalTitle, originalPublicationDate, originalPublicationTime,
                author, originalStatus, originalDescription);
        controlPanelPage.clickEditNewsByTitle(originalTitle);
        createEditNewsPage.checkEditNewsScreenIsDisplayed();
    }

    @After
    public void tearDown() {
        try {
            controlPanelPage.checkNewsCardExistsByTitle(originalTitle);
            controlPanelPage.deleteNewsByTitleWithConfirmation(originalTitle);
            controlPanelPage.checkNewsCardNotExistsByTitle(originalTitle);
        } catch (Exception e) {

        }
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
    @Description("TC-43: Проверка редактирования новости с валидными данными")
    @Severity(SeverityLevel.CRITICAL)
    public void editNewsSuccessfully() {
        updatedTitle = "Обновлённая новость " + System.currentTimeMillis();
        String updatedDescription = "Обновлённое описание " + System.currentTimeMillis();
        LocalDate updatedFutureDate = LocalDate.now().plusDays(2);
        String updatedPublicationDate = updatedFutureDate.format(formatter);
        String updatedStatus = "НЕ АКТИВНА";

        createEditNewsPage.editNews(updatedTitle, updatedPublicationDate, updatedDescription);
        controlPanelPage.checkControlPanelIsDisplayed();
        controlPanelPage.checkNewsCardExistsByTitle(updatedTitle);
        controlPanelPage.verifyCardParameters(
                updatedTitle,
                updatedPublicationDate,
                author,
                updatedStatus,
                updatedDescription
        );
        controlPanelPage.deleteNewsByTitleWithConfirmation(updatedTitle);
        controlPanelPage.checkNewsCardNotExistsByTitle(updatedTitle);
    }

    @Test
    @Story("Негативные сценарии")
    @Description("TC-45: Проверка редактирования с очисткой обязательных полей")
    @Severity(SeverityLevel.CRITICAL)
    public void editNewsWithEmptyFields() {
//        createEditNewsPage.editNewsWithEmptyFields();
//        createEditNewsPage.checkErrorMessageIsDisplayed("Заполните пустые поля");
        checkErrorMessage("Заполните пустые поля",
                () -> createEditNewsPage.editNewsWithEmptyFields()
        );
        createEditNewsPage.checkEditNewsScreenIsDisplayed();

        createEditNewsPage.clickCancelButton();
        createEditNewsPage.clickDialogOkButton();
        controlPanelPage.checkControlPanelIsDisplayed();
    }

    @Test
    @Story("Негативные сценарии")
    @Description("TC-46: Проверка редактирования с вводом только пробелов")
    @Severity(SeverityLevel.CRITICAL)
    public void editNewsWithSpacesOnly() {
//        createEditNewsPage.editNewsWithSpacesOnly();
//        createEditNewsPage.checkErrorMessageIsDisplayed("Заполните пустые поля");
        checkErrorMessage("Заполните пустые поля",
                () -> createEditNewsPage.editNewsWithSpacesOnly()
        );
        createEditNewsPage.checkEditNewsScreenIsDisplayed();

        createEditNewsPage.clickCancelButton();
        createEditNewsPage.clickDialogOkButton();
        controlPanelPage.checkControlPanelIsDisplayed();
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("TC-47: Проверка отмены редактирования новости")
    @Severity(SeverityLevel.MINOR)
    public void cancelEditNews() {
        createEditNewsPage.editTitle(updatedTitle);
        createEditNewsPage.clickCancelButton();
        createEditNewsPage.clickDialogOkButton();
        controlPanelPage.checkControlPanelIsDisplayed();
        controlPanelPage.checkNewsCardExistsByTitle(originalTitle);
    }
}