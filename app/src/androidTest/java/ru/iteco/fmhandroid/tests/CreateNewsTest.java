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
import ru.iteco.fmhandroid.pages.NewsPage;
import ru.iteco.fmhandroid.utils.BaseTest;

@Feature("Создание новостей")
public class CreateNewsTest extends BaseTest {

    private NewsPage newsPage;
    private ControlPanelPage controlPanelPage;
    private CreateEditNewsPage createEditNewsPage;

    private final String category = "Профсоюз";
    private final String uniqueTitle = "Тестовая новость " + System.currentTimeMillis();
    private final String description = "Описание тестовой новости " + System.currentTimeMillis();

    private final LocalDate futureDate = LocalDate.now().plusDays(1);
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private final String publicationDate = futureDate.format(formatter);
    private final String publicationTime = "12:00";

    @Before
    public void setUp() {
        super.setUp();
        newsPage = new NewsPage();
        controlPanelPage = new ControlPanelPage();
        createEditNewsPage = new CreateEditNewsPage();
        performLogin();
        mainPage.checkMainScreenIsDisplayed();
        navigateToCreateNewsScreen();
    }

    private void navigateToCreateNewsScreen() {
        mainPage.openMenu();
        mainPage.clickNews();
        newsPage.checkNewsScreenIsDisplayed();
        newsPage.clickEditButton();
        controlPanelPage.checkControlPanelIsDisplayed();
        controlPanelPage.clickAddNewsButton();
        createEditNewsPage.checkCreateNewsScreenIsDisplayed();
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("Проверка отображения элементов экрана создания новости")
    @Severity(SeverityLevel.CRITICAL)
    public void createNewsScreenElementsAreDisplayed() {
        createEditNewsPage.checkAllElementsAreDisplayed();
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("TC-34: Проверка успешного создания новости c последующим ее удалением")
    @Severity(SeverityLevel.CRITICAL)
    public void createNewsSuccessfully() {

        String author = "Лебедев Д.А.";
        String status = "АКТИВНА";

        createEditNewsPage.createNews(
                category,
                uniqueTitle,
                publicationDate,
                publicationTime,
                description
        );
        controlPanelPage.checkControlPanelIsDisplayed();
        controlPanelPage.checkNewsCardExistsByTitle(uniqueTitle);

        controlPanelPage.verifyCardParameters(
                uniqueTitle,
                publicationDate,
                author,
                status,
                description
        );
        controlPanelPage.deleteNewsByTitleWithConfirmation(uniqueTitle);
        controlPanelPage.checkNewsCardNotExistsByTitle(uniqueTitle);
    }

    @Test
    @Story("Негативные сценарии")
    @Description("TC-35: Проверка создания новости с пустой категорией")
    @Severity(SeverityLevel.CRITICAL)
    public void createNewsWithEmptyCategory() {
        checkErrorMessage("Заполните пустые поля",
                () -> createEditNewsPage.createNews(
                        null,
                        uniqueTitle,
                        publicationDate,
                        publicationTime,
                        description
                )
        );
    }

    @Test
    @Story("Негативные сценарии")
    @Description("TC-36: Проверка создания новости с пустым заголовком")
    @Severity(SeverityLevel.CRITICAL)
    public void createNewsWithEmptyTitle() {
        checkErrorMessage("Заполните пустые поля",
                () -> createEditNewsPage.createNews(
                        category,
                        null,
                        publicationDate,
                        publicationTime,
                        description
                )
        );
    }

    @Test
    @Story("Негативные сценарии")
    @Description("TC-37: Проверка создания новости с пустой датой публикации")
    @Severity(SeverityLevel.NORMAL)
    public void createNewsWithEmptyPublicationDate() {
        checkErrorMessage("Заполните пустые поля",
                () -> createEditNewsPage.createNews(
                        category,
                        uniqueTitle,
                        null,
                        publicationTime,
                        description
                )
        );
    }

    @Test
    @Story("Негативные сценарии")
    @Description("TC-39: Проверка создания новости с пустым временем")
    @Severity(SeverityLevel.NORMAL)
    public void createNewsWithEmptyPublicationTime() {
        checkErrorMessage("Заполните пустые поля",
                () -> createEditNewsPage.createNews(
                        category,
                        uniqueTitle,
                        publicationDate,
                        null,
                        description
                )
        );
    }

    @Test
    @Story("Негативные сценарии")
    @Description("Проверка создания новости с пустым описанием")
    @Severity(SeverityLevel.NORMAL)
    public void createNewsWithEmptyDescription() {
        checkErrorMessage("Заполните пустые поля",
                () -> createEditNewsPage.createNews(
                        category,
                        uniqueTitle,
                        publicationDate,
                        publicationTime,
                        null
                )
        );
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("TC-41: Проверка отмены создания новости")
    @Severity(SeverityLevel.NORMAL)
    public void cancelCreateNews() {
        createEditNewsPage.cancelCreateNews(
                category,
                uniqueTitle,
                publicationDate,
                publicationTime,
                description);

        controlPanelPage.checkControlPanelIsDisplayed();
        controlPanelPage.checkNewsCardNotExistsByTitle(uniqueTitle);
    }
}