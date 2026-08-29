package ru.iteco.fmhandroid.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import androidx.test.espresso.ViewInteraction;

import io.qameta.allure.kotlin.Allure;
import ru.iteco.fmhandroid.R;

public class CreateEditNewsPage extends BasePage {

    private final int titleScreenId = R.id.custom_app_bar_title_text_view;
    private final int subTitleScreenId = R.id.custom_app_bar_sub_title_text_view;
    private final int titleFieldId = R.id.news_item_title_text_input_edit_text;
    private final int publicationDateFieldId = R.id.news_item_publish_date_text_input_edit_text;
    private final int publicationTimeFieldId = R.id.news_item_publish_time_text_input_edit_text;
    private final int descriptionFieldId = R.id.news_item_description_text_input_edit_text;
    private final int switcherId = R.id.switcher;
    private final int saveButtonId = R.id.save_button;
    private final int cancelButtonId = R.id.cancel_button;

    private final String newsSubTitle = "Новости";

    public void enterTitle(String title) {
        Allure.step("Ввод заголовка: " + title);
        if (title == null || title.trim().isEmpty()) {
            clearTitle();
            return;
        }
        onView(withId(titleFieldId)).perform(replaceText(title), closeSoftKeyboard());
    }

    public void clearTitle() {
        Allure.step("Очистка поля заголовка");
        onView(withId(titleFieldId)).perform(replaceText(""), closeSoftKeyboard());
    }

    public void enterPublicationTime(String publicationTime) {
        if (publicationTime == null || publicationTime.trim().isEmpty()) {
            Allure.step("Время публикации не указано — оставляем поле пустым");
            return;
        }
        Allure.step("Ввод времени публикации:");
        onView(withId(publicationTimeFieldId)).perform(click());

        String[] timeParts = publicationTime.split(":");

        int hours = Integer.parseInt(timeParts[0]);
        int minutes = Integer.parseInt(timeParts[1]);

        selectTime(hours, minutes);
        clickDialogOkButton();
    }

    public void enterDescription(String description) {
        if (description == null || description.trim().isEmpty()) {
            Allure.step("Описание новости не указано — оставляем поле пустым");
            return;
        }
        Allure.step("Ввод описания: " + description);
        onView(withId(descriptionFieldId))
                .perform(replaceText(description), closeSoftKeyboard());
    }

    public void clearDescription() {
        Allure.step("Очистка поля описания");
        onView(withId(descriptionFieldId)).perform(replaceText(""), closeSoftKeyboard());
    }

    public void clickSwitcherStatus() {
        Allure.step("Клик по переключателю статуса");
        onView(withId(switcherId)).perform(click());
    }

    public void editTitle(String newTitle) {
        Allure.step("Редактирование заголовка: " + newTitle);
        clearTitle();
        enterTitle(newTitle);
    }

    public void editNewsWithEmptyFields() {
        Allure.step("Редактирование новости с очисткой обязательных полей");
        clearTitle();
        clearDescription();
        clickSaveButton();
    }

    public void editNewsWithSpacesOnly() {
        Allure.step("Редактирование новости с вводом только пробелов");
        clearTitle();
        enterTitle("   ");
        clearDescription();
        enterDescription("   ");
        clickSaveButton();
    }

    public void clickSaveButton() {
        Allure.step("Нажатие кнопки 'Сохранить'");
        onView(withId(saveButtonId)).perform(scrollTo(), click());
    }

    public void clickCancelButton() {
        Allure.step("Нажатие кнопки 'Отмена'");
        onView(withId(cancelButtonId)).perform(scrollTo(), click());
    }

    public void checkCreateNewsScreenIsDisplayed() {
        Allure.step("Проверка, что отображается экран создания новости");

        String createNewsTitle = "Создание";

        ViewInteraction titleScreen = onView(withId(titleScreenId));
        titleScreen.check(matches(isDisplayed()));
        titleScreen.check(matches(withText(createNewsTitle)));
        ViewInteraction subTitleScreen = onView(withId(subTitleScreenId));
        subTitleScreen.check(matches(isDisplayed()));
        subTitleScreen.check(matches(withText(newsSubTitle)));
    }

    public void checkEditNewsScreenIsDisplayed() {
        Allure.step("Проверка, что отображается экран редактирования новости");

        String editNewsTitle = "Редактирование";

        ViewInteraction titleScreen = onView(withId(titleScreenId));
        titleScreen.check(matches(isDisplayed()));
        titleScreen.check(matches(withText(editNewsTitle)));
        ViewInteraction subTitleScreen = onView(withId(subTitleScreenId));
        subTitleScreen.check(matches(isDisplayed()));
        subTitleScreen.check(matches(withText(newsSubTitle)));
    }

    public void checkAllElementsAreDisplayed() {
        Allure.step("Проверка, что все элементы экрана отображаются");
        int categoryFieldId = R.id.news_item_category_text_auto_complete_text_view;
        onView(withId(categoryFieldId)).check(matches(isDisplayed()));
        onView(withId(titleFieldId)).check(matches(isDisplayed()));
        onView(withId(publicationDateFieldId)).check(matches(isDisplayed()));
        onView(withId(publicationTimeFieldId)).check(matches(isDisplayed()));
        onView(withId(descriptionFieldId)).check(matches(isDisplayed()));
        onView(withId(switcherId)).check(matches(isDisplayed()));
        onView(withId(saveButtonId)).check(matches(isDisplayed()));
        onView(withId(cancelButtonId)).check(matches(isDisplayed()));
    }

    public void createNews(
            String category,
            String title,
            String date,
            String time,
            String description) {
        Allure.step("Создание новости: " + title);
        selectCategory(category);
        enterTitle(title);
        enterPublicationDate(publicationDateFieldId, date);
        enterPublicationTime(time);
        enterDescription(description);
        clickSaveButton();
    }

    public void cancelCreateNews(
            String category,
            String title,
            String date,
            String time,
            String description) {
        Allure.step("Создание новости: " + title);
        selectCategory(category);
        enterTitle(title);
        enterPublicationDate(publicationDateFieldId, date);
        enterPublicationTime(time);
        enterDescription(description);
        clickCancelButton();
        clickDialogOkButton();
    }

    public void editNews(String title, String date, String description) {
        Allure.step("Редактирование новости с новым заголовком: " + title);
        enterTitle(title);
        enterPublicationDate(publicationDateFieldId, date);
        enterDescription(description);
        clickSwitcherStatus();
        clickSaveButton();
    }
}