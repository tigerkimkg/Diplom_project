package ru.iteco.fmhandroid.utils;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.matcher.ViewMatchers.isRoot;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;
import static ru.iteco.fmhandroid.utils.WaitUtils.waitDisplayed;

import androidx.test.espresso.IdlingRegistry;
import androidx.test.ext.junit.rules.ActivityScenarioRule;

import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.runner.RunWith;

import io.qameta.allure.android.runners.AllureAndroidJUnit4;
import io.qameta.allure.kotlin.Allure;
import io.qameta.allure.kotlin.Epic;
import ru.iteco.fmhandroid.R;
import ru.iteco.fmhandroid.pages.AuthorizationPage;
import ru.iteco.fmhandroid.pages.ControlPanelPage;
import ru.iteco.fmhandroid.pages.MainPage;
import ru.iteco.fmhandroid.pages.NewsPage;
import ru.iteco.fmhandroid.ui.AppActivity;
import ru.iteco.fmhandroid.ui.EspressoIdlingResources;

@RunWith(AllureAndroidJUnit4.class)
@Epic("Мобильное приложение «Хоспис»")
public abstract class BaseTest {

    @Rule
    public ActivityScenarioRule<AppActivity> activityScenarioRule =
            new ActivityScenarioRule<>(AppActivity.class);

    @Rule
    public ScreenshotOnFailureListener screenshotRule = new ScreenshotOnFailureListener();

    protected AuthorizationPage authPage;
    protected MainPage mainPage;
    protected NewsPage newsPage;
    protected ControlPanelPage controlPanelPage;

    @Before
    public void setUp() {
        IdlingRegistry.getInstance().register(EspressoIdlingResources.idlingResource);

        authPage = new AuthorizationPage();
        mainPage = new MainPage();
        newsPage = new NewsPage();
        controlPanelPage = new ControlPanelPage();

        try {
            authPage.checkAuthorizationScreenIsDisplayed();
        } catch (Exception e) {
            mainPage.checkMainScreenIsDisplayed();
            performLogout();
        }
    }

    @After
    public void unregisterIdlingResources() {
        IdlingRegistry.getInstance().unregister(EspressoIdlingResources.idlingResource);
    }

    protected void performLogin() {
        authPage.enterLogin("login2");
        authPage.enterPassword("password2");
        authPage.clickSignIn();

        onView(isRoot()).perform(waitDisplayed(R.id.main_menu_image_button, 10000));
    }

    protected void performLogout() {
        mainPage.clickProfileIcon();
        mainPage.checkLogoutOptionIsDisplayed();
        mainPage.clickLogout();
    }

    protected void navigateToControlPanel() {
        mainPage.openMenu();
        mainPage.clickNews();
        newsPage.checkNewsScreenIsDisplayed();
        newsPage.clickEditButton();
        controlPanelPage.checkControlPanelIsDisplayed();
    }

    public void checkErrorMessage(String expectedMessage, Runnable actionTrigger) {
        Allure.step("Проверка сообщения об ошибке: " + expectedMessage);

        android.app.UiAutomation uiAutomation = androidx.test.platform.app.InstrumentationRegistry.getInstrumentation().getUiAutomation();

        try {
            android.view.accessibility.AccessibilityEvent event = uiAutomation.executeAndWaitForEvent(
                    actionTrigger,
                    ev -> ev.getEventType() == android.view.accessibility.AccessibilityEvent.TYPE_NOTIFICATION_STATE_CHANGED,
                    5000
            );

            if (event != null && !event.getText().isEmpty()) {
                String toastText = event.getText().get(0).toString();
                assertTrue("Текст Toast '" + toastText + "' не совпадает с ожидаемым '" + expectedMessage + "'",
                        toastText.contains(expectedMessage));
                return;
            }
        } catch (java.util.concurrent.TimeoutException e) {
        }

        fail("Toast-сообщение не появилось в системе за 5 секунд");
    }
}