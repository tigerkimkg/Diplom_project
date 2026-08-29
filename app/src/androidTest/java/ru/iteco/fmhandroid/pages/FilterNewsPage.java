package ru.iteco.fmhandroid.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import io.qameta.allure.kotlin.Allure;
import ru.iteco.fmhandroid.R;

public class FilterNewsPage extends BasePage {

    private final int startDateInputId = R.id.news_item_publish_date_start_text_input_edit_text;
    private final int endDateInputId = R.id.news_item_publish_date_end_text_input_edit_text;
    private final int filterButtonId = R.id.filter_button;
    private final int activeCheckBoxId = R.id.filter_news_active_material_check_box;
    private final int inactiveCheckBoxId = R.id.filter_news_inactive_material_check_box;

    public void checkFilterScreenIsDisplayed() {
        Allure.step("Проверка, что отображается экран фильтрации");

        String filterTitleText = "Фильтровать новости";
        int filterTitleId = R.id.filter_news_title_text_view;

        onView(withId(filterTitleId)).check(matches(isDisplayed()));
        onView(withText(filterTitleText)).check(matches(isDisplayed()));
    }

    public void checkFilterElementsAreDisplayed() {
        Allure.step("Проверка, что все элементы фильтрации отображаются");
        checkCategoryFieldIsDisplayed();
        checkStartDateFieldIsDisplayed();
        checkEndDateFieldIsDisplayed();
        checkFilterButtonIsDisplayed();
        checkCancelButtonIsDisplayed();
        checkActiveCheckBoxIsDisplayed();
        checkInactiveCheckBoxIsDisplayed();
    }

    public void checkCategoryFieldIsDisplayed() {
        Allure.step("Проверка, что поле категории отображается");
        int categoryInputId = R.id.news_item_category_text_auto_complete_text_view;
        onView(withId(categoryInputId)).check(matches(isDisplayed()));
    }

    public void checkStartDateFieldIsDisplayed() {
        Allure.step("Проверка, что поле начальной даты отображается");
        onView(withId(startDateInputId)).check(matches(isDisplayed()));
    }

    public void checkEndDateFieldIsDisplayed() {
        Allure.step("Проверка, что поле конечной даты отображается");
        onView(withId(endDateInputId)).check(matches(isDisplayed()));
    }

    public void checkFilterButtonIsDisplayed() {
        Allure.step("Проверка, что кнопка 'ФИЛЬТРОВАТЬ' отображается");
        onView(withId(filterButtonId)).check(matches(isDisplayed()));
    }

    public void checkCancelButtonIsDisplayed() {
        Allure.step("Проверка, что кнопка 'ОТМЕНА' отображается");
        int cancelButtonId = R.id.cancel_button;
        onView(withId(cancelButtonId)).check(matches(isDisplayed()));
    }

    public void checkActiveCheckBoxIsDisplayed() {
        Allure.step("Проверка, что чекбокс 'Активна' отображается");
        onView(withId(activeCheckBoxId)).check(matches(isDisplayed()));
    }

    public void checkInactiveCheckBoxIsDisplayed() {
        Allure.step("Проверка, что чекбокс 'Не активна' отображается");
        onView(withId(inactiveCheckBoxId)).check(matches(isDisplayed()));
    }

    public void clickFilterButton() {
        Allure.step("Нажатие кнопки 'ФИЛЬТРОВАТЬ'");
        onView(withId(filterButtonId)).perform(click());
    }

    public void setActiveCheckBox(boolean checked) {
        Allure.step("Установка чекбокса 'Активна' в состояние: " + !checked);
        if (checked) {
            onView(withId(activeCheckBoxId))
                    .perform(closeSoftKeyboard(), click());
        }
    }

    public void setInactiveCheckBox(boolean checked) {
        Allure.step("Установка чекбокса 'Не активна' в состояние: " + !checked);
        if (checked) {
            onView(withId(inactiveCheckBoxId))
                    .perform(closeSoftKeyboard(), click());
        }
    }

    public void applyFilterByCategoryDateActiveStatus(
            String category, String startDate, String endDate) {
        Allure.step("Применение фильтра по категории, диапазону дат и статусу Активна: "
                + category + ", " + startDate + " - " + endDate);
        selectCategory(category);
        enterPublicationDate(startDateInputId, startDate);
        enterPublicationDate(endDateInputId, endDate);
        setInactiveCheckBox(true);
        clickFilterButton();
    }
}