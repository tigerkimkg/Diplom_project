package ru.iteco.fmhandroid.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import androidx.test.espresso.ViewInteraction;

import io.qameta.allure.kotlin.Allure;
import ru.iteco.fmhandroid.R;

public class AuthorizationPage {

    private final int loginFieldId = R.id.login_edit_text;
    private final int passwordFieldId = R.id.password_edit_text;
    private final int enterButtonId = R.id.enter_button;

    public void enterLogin(String login) {
        Allure.step("Ввод логина: " + login);
        ViewInteraction inputLogin = onView(withId(loginFieldId));
        inputLogin.check(matches(isDisplayed()));
        inputLogin.perform(click());
        inputLogin.perform(replaceText(login), closeSoftKeyboard());
    }

    public void enterPassword(String password) {
        Allure.step("Ввод пароля: " + password);
        ViewInteraction inputPassword = onView(withId(passwordFieldId));
        inputPassword.check(matches(isDisplayed()));
        inputPassword.perform(click());
        inputPassword.perform(replaceText(password), closeSoftKeyboard());
    }

    public void clickSignIn() {
        Allure.step("Нажатие кнопки 'Войти'");
        ViewInteraction clickButton = onView(withId(enterButtonId));
        clickButton.perform(click());
    }

    public void checkTitleAuthorizationScreenIsDisplayed() {
        Allure.step("Проверка, что отображается заголовок экрана авторизации");
        String titleScreen = "Авторизация";
        onView(withText(titleScreen)).check(matches(isDisplayed()));
    }

    public void checkInputLoginFieldIsDisplayed() {
        Allure.step("Проверка, что отображается поле ввода логина");
        onView(withId(loginFieldId)).check(matches(isDisplayed()));
    }

    public void checkInputPasswordFieldIsDisplayed() {
        Allure.step("Проверка, что отображается поле ввода пароля");
        onView(withId(passwordFieldId)).check(matches(isDisplayed()));
    }

    public void checkEnterButtonIsDisplayed() {
        Allure.step("Проверка, что отображается кнопка ВОЙТИ");
        onView(withId(enterButtonId)).check(matches(isDisplayed()));
    }

    public void checkAuthorizationScreenIsDisplayed() {
        Allure.step("Проверка, что отображается экран авторизации");
        checkTitleAuthorizationScreenIsDisplayed();
        checkInputLoginFieldIsDisplayed();
        checkInputPasswordFieldIsDisplayed();
        checkEnterButtonIsDisplayed();
    }
}