package ru.iteco.fmhandroid.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.matcher.ViewMatchers.isRoot;
import static androidx.test.espresso.matcher.ViewMatchers.withClassName;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.equalTo;

import static ru.iteco.fmhandroid.utils.WaitUtils.waitDisplayed;

import android.widget.DatePicker;
import android.widget.TimePicker;

import androidx.test.espresso.contrib.PickerActions;
import androidx.test.espresso.matcher.RootMatchers;

import org.hamcrest.Matchers;

import io.qameta.allure.kotlin.Allure;
import ru.iteco.fmhandroid.R;

public abstract class BasePage {

    public void selectCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            Allure.step("Категория не указана — оставляем поле пустым");
            return;
        }

        Allure.step("Выбор категории: " + category);
        int categoryFieldId = R.id.news_item_category_text_auto_complete_text_view;
        onView(withId(categoryFieldId)).perform(click());
        onView(withText(category))
                .inRoot(RootMatchers.isPlatformPopup())
                .perform(click());
    }

    public void selectDate(String date) {
        Allure.step("Выбор даты: " + date);

        String[] dateParts = date.split("\\.");

        int day = Integer.parseInt(dateParts[0]);
        int month = Integer.parseInt(dateParts[1]);
        int year = Integer.parseInt(dateParts[2]);

        onView(withClassName(Matchers.equalTo(DatePicker.class.getName())))
                .perform(PickerActions.setDate(year, month, day));
    }

    public void selectTime(int hours, int minutes) {
        Allure.step("Выбор времени: " + hours + ":" + minutes);
        onView(withClassName(equalTo(TimePicker.class.getName())))
                .perform(PickerActions.setTime(hours, minutes));
    }

    public void clickDialogOkButton() {
        Allure.step("Нажатие кнопки 'OK' в диалоге");
        int confirmButtonId = android.R.id.button1;
        onView(allOf(withId(confirmButtonId)))
                .perform(scrollTo(), click());
    }

    public void clickDialogCancelButton() {
        Allure.step("Нажатие кнопки 'ОТМЕНА' в диалоге");
        int cancelButtonId = android.R.id.button2;
        onView(allOf(withId(cancelButtonId)))
                .perform(scrollTo(), click());

        int newsRecyclerViewId = R.id.news_list_recycler_view;
        onView(isRoot()).perform(waitDisplayed(newsRecyclerViewId, 10000));
    }

    public void enterPublicationDate(int id, String date) {
        if (date == null || date.trim().isEmpty()) {
            Allure.step("Дата публикации не указана — оставляем поле пустым");
            return;
        }

        Allure.step("Ввод даты публикации: " + date);
        onView(withId(id)).perform(click());
        selectDate(date);
        clickDialogOkButton();
    }
}