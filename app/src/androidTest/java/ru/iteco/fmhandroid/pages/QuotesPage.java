package ru.iteco.fmhandroid.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import static org.hamcrest.Matchers.containsString;

import io.qameta.allure.kotlin.Allure;
import ru.iteco.fmhandroid.R;

public class QuotesPage {

    private final int quotesRecyclerViewId = R.id.our_mission_item_list_recycler_view;
    private final String firstQuoteTitle = "«Хоспис для меня - это то, каким должен быть мир.\"";

    public void checkQuotesScreenIsDisplayed() {
        Allure.step("Проверка, что отображается экран цитат");
        int quotesTitleId = R.id.our_mission_title_text_view;
        onView(withId(quotesTitleId)).check(matches(isDisplayed()));
    }

    public void checkAllQuotesAreDisplayed() {
        Allure.step("Проверка, что все цитаты отображаются");
        onView(withId(quotesRecyclerViewId)).check(matches(isDisplayed()));
    }

    public void checkFirstQuoteCardIsDisplayed() {
        Allure.step("Проверка, что первая цитата отображается");
        onView(withId(quotesRecyclerViewId)).check(matches(isDisplayed()));
        onView(withText(firstQuoteTitle)).check(matches(isDisplayed()));
    }

    public void clickFirstQuote() {
        Allure.step("Клик по первой цитате в списке");
        onView(withText(firstQuoteTitle)).perform(click());
    }

    public void checkFirstQuoteDescriptionIsDisplayed() {
        Allure.step("Проверка, что описание первой цитаты отображается");
        String firstQuoteFragmentDescription = "Ну, идеальное устройство мира в моих глазах";
        onView(withText(containsString(firstQuoteFragmentDescription)))
                .check(matches(isDisplayed()));
    }
}