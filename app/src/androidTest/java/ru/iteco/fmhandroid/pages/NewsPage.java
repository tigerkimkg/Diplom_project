package ru.iteco.fmhandroid.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isClickable;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import io.qameta.allure.kotlin.Allure;
import ru.iteco.fmhandroid.R;
import ru.iteco.fmhandroid.utils.CustomMatchers;

public class NewsPage {
    private final int newsListId = R.id.news_list_recycler_view;
    private final int sortButtonId = R.id.sort_news_material_button;
    private final int filterButtonId = R.id.filter_news_material_button;
    private final int editButtonId = R.id.edit_news_material_button;

    public void checkNewsScreenIsDisplayed() {
        Allure.step("Проверка, что отображается заголовок 'Новости'");
        String titleScreen = "Новости";
        onView(withText(titleScreen)).check(matches(isDisplayed()));
    }

    public void checkSortButtonIsDisplayed() {
        Allure.step("Проверка, что кнопка сортировки отображается");
        onView(withId(sortButtonId)).check(matches(isDisplayed()));
    }

    public void checkFilterButtonIsDisplayed() {
        Allure.step("Проверка, что кнопка фильтра отображается");
        onView(withId(filterButtonId)).check(matches(isDisplayed()));
    }

    public void checkEditButtonIsDisplayed() {
        Allure.step("Проверка, что кнопка редактирования отображается");
        onView(withId(editButtonId)).check(matches(isDisplayed()));
    }

    public void checkSortButtonIsClickable() {
        Allure.step("Проверка, что кнопка сортировки кликабельна");
        onView(withId(sortButtonId)).check(matches(isClickable()));
    }

    public void checkFilterButtonIsClickable() {
        Allure.step("Проверка, что кнопка фильтра кликабельна");
        onView(withId(filterButtonId)).check(matches(isClickable()));
    }

    public void checkEditButtonIsClickable() {
        Allure.step("Проверка, что кнопка редактирования кликабельна");
        onView(withId(editButtonId)).check(matches(isClickable()));
    }

    public void checkNewsListIsDisplayed() {
        Allure.step("Проверка, что список новостей отображается");
        onView(withId(newsListId)).check(matches(isDisplayed()));
    }

    public void checkEmptyNewsListMessageOnNewsScreenIsDisplayed() {
        Allure.step("Проверка, что при пустом списке новостей отображается " +
                "сообщение о пустом списке");
        int emptyNewsListTextId = R.id.empty_news_list_text_view;
        onView(withId(emptyNewsListTextId)).check(matches(isDisplayed()));
    }


    public void checkNewsListOrEmptyMessage() {
        Allure.step("Проверка, что либо список новостей отображается, либо сообщение о пустом списке");

        try {
            onView(withId(newsListId))
                    .check(matches(CustomMatchers.withRecyclerViewSizeGreaterThan(0)));
            checkNewsListIsDisplayed();
        } catch (AssertionError e) {
            checkEmptyNewsListMessageOnNewsScreenIsDisplayed();
        }
    }

    public void checkAllButtonsAreDisplayed() {
        Allure.step("Проверка, что все кнопки на экране новостей отображаются");
        checkSortButtonIsDisplayed();
        checkFilterButtonIsDisplayed();
        checkEditButtonIsDisplayed();
    }

    public void checkAllButtonsOnNewsScreenAreClickable() {
        Allure.step("Проверка, что все кнопки на экране новостей кликабельны");
        checkSortButtonIsClickable();
        checkFilterButtonIsClickable();
        checkEditButtonIsClickable();
    }


    public void clickSortButton() {
        Allure.step("Клик по кнопке сортировки");
        onView(withId(sortButtonId)).perform(click());
    }

    public void clickFilterButton() {
        Allure.step("Клик по кнопке фильтра");
        onView(withId(filterButtonId)).perform(click());
    }

    public void clickEditButton() {
        Allure.step("Клик по кнопке редактирования");
        onView(withId(editButtonId)).perform(click());
    }
}