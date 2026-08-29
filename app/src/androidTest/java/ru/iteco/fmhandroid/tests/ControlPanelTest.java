package ru.iteco.fmhandroid.tests;

import org.junit.Before;
import org.junit.Test;

import io.qameta.allure.kotlin.Description;
import io.qameta.allure.kotlin.Feature;
import io.qameta.allure.kotlin.Severity;
import io.qameta.allure.kotlin.SeverityLevel;
import io.qameta.allure.kotlin.Story;
import ru.iteco.fmhandroid.pages.ControlPanelPage;
import ru.iteco.fmhandroid.utils.BaseTest;

@Feature("Панель управления новостями")
public class ControlPanelTest extends BaseTest {

    private ControlPanelPage controlPanelPage;

    @Before
    public void setUp() {
        super.setUp();
        controlPanelPage = new ControlPanelPage();
        performLogin();
        mainPage.checkMainScreenIsDisplayed();
        navigateToControlPanel();
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("TC-24: Проверка отображения элементов панели управления")
    @Severity(SeverityLevel.CRITICAL)
    public void controlPanelElementsAreDisplayed() {
        controlPanelPage.checkAllElementsAreDisplayed();
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("TC-25: Проверка отображения карточки новости в панели управления " +
            "или сообщения о пустом списке новостей")
    @Severity(SeverityLevel.CRITICAL)
    public void newsCardElementsAreDisplayed() {
        controlPanelPage.checkNewsListOrEmptyMessage();
    }

    @Test
    @Story("Позитивные сценарии")
    @Description("Проверка кликабельности кнопок на панели управления")
    @Severity(SeverityLevel.CRITICAL)
    public void controlPanelButtonsAreClickable() {
        controlPanelPage.checkAllButtonsOnControlPanelAreClickable();
    }
}