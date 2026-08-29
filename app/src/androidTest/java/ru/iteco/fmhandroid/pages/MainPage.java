package ru.iteco.fmhandroid.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import androidx.test.espresso.ViewInteraction;

import io.qameta.allure.kotlin.Allure;
import ru.iteco.fmhandroid.R;

public class MainPage {
    private final int burgerButtonId = R.id.main_menu_image_button;
    private final int quotesButtonId = R.id.our_mission_image_button;
    private final int profileIconId = R.id.authorization_image_button;

    private final String logoutText = "Выйти";
    private final String mainText = "Главная";
    private final String newsText = "Новости";
    private final String aboutText = "О приложении";

    public void openMenu() {
        Allure.step("Открытие всплывающего меню");
        onView(withId(burgerButtonId)).perform(click());
    }

    public void clickProfileIcon() {
        Allure.step("Клик по иконке профиля");
        onView(withId(profileIconId)).perform(click());
    }

    public void openQuotesScreen() {
        Allure.step("Открытие экрана цитат (иконка бабочки)");
        onView(withId(quotesButtonId)).perform(click());
    }

    public void clickLogout() {
        Allure.step("Клик по пункту меню 'Выйти'");
        onView(withText(logoutText)).perform(click());
    }

    public void clickNews() {
        Allure.step("Клик по пункту меню 'Новости'");
        onView(withText(newsText)).perform(click());
    }

    public void clickAbout() {
        Allure.step("Клик по пункту меню 'О приложении'");
        onView(withText(aboutText)).perform(click());
    }

    public void checkMainScreenIsDisplayed() {
        Allure.step("Проверка, что главный экран отображается");
        int logotypeId = R.id.trademark_image_view;
        ViewInteraction mainMenuImageButton = onView(withId(logotypeId));
        mainMenuImageButton.check(matches(isDisplayed()));
    }

    public void checkBurgerButtonIsDisplayed() {
        Allure.step("Проверка, что кнопка-бургер отображается");
        ViewInteraction mainMenuButton = onView(withId(burgerButtonId));
        mainMenuButton.check(matches(isDisplayed()));
    }

    public void checkMainOptionIsDisplayed() {
        Allure.step("Проверка, что пункт 'Главная' отображается в меню");
        onView(withText(mainText)).check(matches(isDisplayed()));
    }

    public void checkNewsOptionIsDisplayed() {
        Allure.step("Проверка, что пункт 'Новости' отображается в меню");
        onView(withText(newsText)).check(matches(isDisplayed()));
    }

    public void checkAboutOptionIsDisplayed() {
        Allure.step("Проверка, что пункт 'О приложении' отображается в меню");
        onView(withText(aboutText)).check(matches(isDisplayed()));
    }

    public void checkQuotesButtonIsDisplayed() {
        Allure.step("Проверка, что кнопка-бабочка отображается");
        ViewInteraction quotesButton = onView(withId(quotesButtonId));
        quotesButton.check(matches(isDisplayed()));
    }

    public void checkProfileButtonIsDisplayed() {
        Allure.step("Проверка, что кнопка профиля отображается");
        ViewInteraction profileButton = onView(withId(profileIconId));
        profileButton.check(matches(isDisplayed()));
    }

    public void checkLogoutOptionIsDisplayed() {
        Allure.step("Проверка, что пункт 'Выйти' отображается в меню");
        onView(withText(logoutText)).check(matches(isDisplayed()));
    }

}