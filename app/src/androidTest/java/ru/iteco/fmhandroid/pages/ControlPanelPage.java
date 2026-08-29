package ru.iteco.fmhandroid.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.doesNotExist;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.hasDescendant;
import static androidx.test.espresso.matcher.ViewMatchers.isClickable;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.allOf;
import static org.junit.Assert.assertEquals;
import static ru.iteco.fmhandroid.utils.CustomMatchers.atPosition;
import static ru.iteco.fmhandroid.utils.CustomMatchers.checkAllItemsInList;
import static ru.iteco.fmhandroid.utils.CustomMatchers.clickChildViewWithId;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.RawRes;
import androidx.test.espresso.UiController;
import androidx.test.espresso.ViewAction;
import androidx.test.espresso.contrib.RecyclerViewActions;
import androidx.test.espresso.matcher.ViewMatchers;

import org.hamcrest.Matcher;

import java.time.LocalDate;

import io.qameta.allure.kotlin.Allure;
import ru.iteco.fmhandroid.R;
import ru.iteco.fmhandroid.utils.CustomMatchers;

public class ControlPanelPage extends BasePage {

    private final int sortButtonId = R.id.sort_news_material_button;
    private final int filterButtonId = R.id.filter_news_material_button;
    private final int addNewsButtonId = R.id.add_news_image_view;
    private static final int newsRecyclerViewId = R.id.news_list_recycler_view;
    private static final int categoryIcon = R.id.category_icon_image_view;
    private final int newsItemTitleId = R.id.news_item_title_text_view;
    private final int newsItemPublicationDateId = R.id.news_item_publication_date_text_view;
    private final int newsItemAuthorNameId = R.id.news_item_author_name_text_view;
    private final int newsItemStatusTextId = R.id.news_item_published_text_view;
    private final int newsItemDescriptionId = R.id.news_item_description_text_view;
    private static final int newsItemDeleteButtonId = R.id.delete_news_item_image_view;
    private static final int newsItemEditButtonId = R.id.edit_news_item_image_view;
    private static final int newsItemExpandButtonId = R.id.view_news_item_image_view;

    //    private final String inactiveStatus = "НЕ АКТИВНА";

    public void clickSortButton() {
        Allure.step("Клик по кнопке сортировки");
        onView(withId(sortButtonId)).perform(click());
    }

    public void clickFilterButton() {
        Allure.step("Клик по кнопке фильтра");
        onView(withId(filterButtonId)).perform(click());
    }

    public void clickAddNewsButton() {
        Allure.step("Клик по кнопке добавления новости");
        onView(withId(addNewsButtonId)).perform(click());
    }

    public void clickDeleteNewsByTitle(String title) {
        Allure.step("Клик по кнопке удаления в карточке с заголовком: " + title);
        onView(withId(newsRecyclerViewId))
                .perform(RecyclerViewActions.actionOnItem(hasDescendant(withText(title)),
                        clickChildViewWithId(newsItemDeleteButtonId)
                ));
    }

    public void clickEditNewsByTitle(String title) {
        Allure.step("Клик по кнопке редактирования в карточке с заголовком: " + title);
        onView(withId(newsRecyclerViewId))
                .perform(RecyclerViewActions.actionOnItem(hasDescendant(withText(title)),
                        clickChildViewWithId(newsItemEditButtonId)
                ));
    }

    public void clickExpandNewsByTitle(String title) {
        Allure.step("Клик по кнопке раскрытия описания в карточке с заголовком: " + title);
        onView(withId(newsRecyclerViewId))
                .perform(RecyclerViewActions.actionOnItem(hasDescendant(withText(title)),
                        clickChildViewWithId(newsItemExpandButtonId)
                ));
    }

    public void checkNewsListIsDisplayed() {
        Allure.step("Проверка, что список новостей отображается");
        onView(withId(newsRecyclerViewId)).check(matches(isDisplayed()));
    }

    public void checkEmptyNewsListMessageOnControlPanelIsDisplayed() {
        Allure.step("Проверка, что при пустом списке новостей отображается " +
                "сообщение о пустом списке");
        int emptyNewsListTextId = R.id.control_panel_empty_news_list_text_view;
        onView(withId(emptyNewsListTextId)).check(matches(isDisplayed()));
    }

    public void checkNewsListOrEmptyMessage() {
        Allure.step("Проверка, что либо список новостей отображается, либо сообщение о пустом списке");

        try {
            onView(withId(newsRecyclerViewId))
                    .check(matches(CustomMatchers.withRecyclerViewSizeGreaterThan(0)));
            checkFirstNewsCardElements();
        } catch (AssertionError e) {
            checkEmptyNewsListMessageOnControlPanelIsDisplayed();
        }
    }

    // ==================================================================
    // МЕТОДЫ ПРОВЕРКИ НАЛИЧИЯ (ОТСУТСТВИЯ) КАРТОЧКИ НОВОСТИ ПО ЗАГОЛОВКУ
    // ==================================================================

    public void checkNewsCardExistsByTitle(String expectedTitle) {
        Allure.step("Проверка наличия карточки новости с заголовком: " + expectedTitle);
        onView(withId(newsRecyclerViewId))
                .perform(RecyclerViewActions.scrollTo(hasDescendant(withText(expectedTitle))));
        onView(allOf(withId(newsRecyclerViewId),
                hasDescendant(withText(expectedTitle)))).check(matches(isDisplayed()));
    }

    public void checkNewsCardNotExistsByTitle(String expectedTitle) {
        Allure.step("Проверка отсутствия карточки новости с заголовком: " + expectedTitle);
        try {
            onView(withId(newsRecyclerViewId))
                    .check(matches(CustomMatchers.withRecyclerViewSizeGreaterThan(0)));
            onView(allOf(withId(newsRecyclerViewId),
                    hasDescendant(withText(expectedTitle)))).check(doesNotExist());
        } catch (AssertionError e) {
            checkEmptyNewsListMessageOnControlPanelIsDisplayed();
        }

    }

    // ============================================================
    // МЕТОД ПРОВЕРКИ КОРРЕКТНОГО ОТОБРАЖЕНИЯ ПОЛЕЙ КАРТОЧКИ
    // ============================================================

    public void verifyCardParameters(
            String cardTitle,
            String expectedPublishDate,
            String expectedAuthor,
            String expectedStatus,
            String expectedDescription
    ) {
        Allure.step("Проверка параметров карточки с заголовком: " + cardTitle);

        if (expectedDescription != null) {
            clickExpandNewsByTitle(cardTitle);
        }

        onView(withId(newsRecyclerViewId))
                .perform(RecyclerViewActions.actionOnItem(
                        hasDescendant(withText(cardTitle)),
                        new ViewAction() {
                            @Override
                            public Matcher<View> getConstraints() {
                                return ViewMatchers.isAssignableFrom(View.class);
                            }

                            @Override
                            public String getDescription() {
                                return "Проверка параметров карточки с заголовком: " + cardTitle;
                            }

                            @Override
                            public void perform(UiController uiController, View view) {
                                TextView titleView = view.findViewById(newsItemTitleId);
                                if (titleView != null) {
                                    assertEquals("Заголовок не совпадает",
                                            cardTitle, titleView.getText().toString());
                                }

                                if (expectedPublishDate != null) {
                                    TextView publishDateView = view.findViewById(newsItemPublicationDateId);
                                    if (publishDateView != null) {
                                        assertEquals("Дата публикации не совпадает",
                                                expectedPublishDate, publishDateView.getText().toString());
                                    }
                                }

                                if (expectedAuthor != null) {
                                    TextView authorView = view.findViewById(newsItemAuthorNameId);
                                    if (authorView != null) {
                                        assertEquals("Автор не совпадает",
                                                expectedAuthor, authorView.getText().toString());
                                    }
                                }

                                if (expectedStatus != null) {
                                    TextView statusView = view.findViewById(newsItemStatusTextId);
                                    if (statusView != null) {
                                        assertEquals("Статус не совпадает",
                                                expectedStatus.toUpperCase(),
                                                statusView.getText().toString().toUpperCase());
                                    }
                                }

                                if (expectedDescription != null) {
                                    TextView descriptionView = view.findViewById(newsItemDescriptionId);
                                    if (descriptionView != null) {
                                        assertEquals("Описание не совпадает",
                                                expectedDescription, descriptionView.getText().toString());
                                    }
                                }
                            }
                        }
                ));
    }

    public void checkControlPanelIsDisplayed() {
        Allure.step("Проверка, что панель управления отображается");
        String controlPanelTitle = "Панель \n управления";
        onView(withText(controlPanelTitle)).check(matches(isDisplayed()));
    }

    public void checkAllElementsAreDisplayed() {
        Allure.step("Проверка, что все элементы панели управления отображаются");
        checkSortButtonIsDisplayed();
        checkFilterButtonIsDisplayed();
        checkAddNewsButtonIsDisplayed();
        checkNewsListIsDisplayed();
    }

    public void checkAllButtonsOnControlPanelAreClickable() {
        Allure.step("Проверка, что все кнопки на панели управления кликабельны");
        checkSortButtonIsClickable();
        checkFilterButtonIsClickable();
        checkAddNewsButtonIsClickable();
    }

    public void checkSortButtonIsDisplayed() {
        Allure.step("Проверка, что кнопка сортировки отображается");
        onView(withId(sortButtonId)).check(matches(isDisplayed()));
    }

    public void checkFilterButtonIsDisplayed() {
        Allure.step("Проверка, что кнопка фильтра отображается");
        onView(withId(filterButtonId)).check(matches(isDisplayed()));
    }

    public void checkAddNewsButtonIsDisplayed() {
        Allure.step("Проверка, что кнопка добавления новости отображается");
        onView(withId(addNewsButtonId)).check(matches(isDisplayed()));
    }

    public void checkSortButtonIsClickable() {
        Allure.step("Проверка, что кнопка сортировки кликабельна");
        onView(withId(sortButtonId)).check(matches(isClickable()));
    }

    public void checkFilterButtonIsClickable() {
        Allure.step("Проверка, что кнопка фильтра кликабельна");
        onView(withId(filterButtonId)).check(matches(isClickable()));
    }

    public void checkAddNewsButtonIsClickable() {
        Allure.step("Проверка, что кнопка добавления новости кликабельна");
        onView(withId(addNewsButtonId)).check(matches(isClickable()));
    }

    public void checkFirstNewsCardElements() {
        int newsItemCreationDateId = R.id.news_item_create_date_text_view;

        onView(withId(newsRecyclerViewId))
                .check(matches(atPosition(0, isDisplayed())));
        onView(withId(newsRecyclerViewId))
                .check(matches(atPosition(0, hasDescendant(withId(newsItemTitleId)))));
        onView(withId(newsRecyclerViewId))
                .check(matches(atPosition(0, hasDescendant(withId(newsItemPublicationDateId)))));
        onView(withId(newsRecyclerViewId))
                .check(matches(atPosition(0, hasDescendant(withId(newsItemCreationDateId)))));
        onView(withId(newsRecyclerViewId))
                .check(matches(atPosition(0, hasDescendant(withId(newsItemAuthorNameId)))));
        onView(withId(newsRecyclerViewId))
                .check(matches(atPosition(0, hasDescendant(withId(newsItemStatusTextId)))));
    }

    public void verifyAllNewsMatchFilter(
            @RawRes int expectedRawIconId,
            LocalDate startDate,
            LocalDate endDate,
            String expectedStatus) {
        Allure.step("Проверка отображения новостей через фильтр согласно выбранным критериям");

        onView(withId(newsRecyclerViewId))
                .check(checkAllItemsInList(
                        categoryIcon, expectedRawIconId,
                        newsItemPublicationDateId, startDate, endDate,
                        newsItemStatusTextId, expectedStatus
                ));
    }

    public void deleteNewsByTitleWithConfirmation(String title) {
        Allure.step("Удаление новости с заголовком: " + title);
        clickDeleteNewsByTitle(title);
        clickDialogOkButton();
    }

    public void deleteNewsByTitleWithCancellation(String title) {
        Allure.step("Удаление новости по заголовку: " + title + "с отменой");
        clickDeleteNewsByTitle(title);
        clickDialogCancelButton();
    }
}