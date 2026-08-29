package ru.iteco.fmhandroid.utils;

import static androidx.test.espresso.matcher.ViewMatchers.hasDescendant;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.allOf;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.RawRes;
import androidx.recyclerview.widget.RecyclerView;
import androidx.test.espresso.NoMatchingViewException;
import androidx.test.espresso.ViewAction;
import androidx.test.espresso.ViewAssertion;
import androidx.test.espresso.matcher.BoundedMatcher;

import org.hamcrest.Description;
import org.hamcrest.Matcher;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Objects;

public class CustomMatchers {

    public static Matcher<View> atPosition(final int position, final Matcher<View> itemMatcher) {
        return new BoundedMatcher<View, RecyclerView>(RecyclerView.class) {
            @Override
            public void describeTo(Description description) {
                description.appendText("элемент на позиции " + position + " в RecyclerView: ");
                itemMatcher.describeTo(description);
            }

            @Override
            protected boolean matchesSafely(RecyclerView recyclerView) {
                RecyclerView.ViewHolder viewHolder = recyclerView.findViewHolderForAdapterPosition(position);
                if (viewHolder == null) {
                    return false;
                }
                return itemMatcher.matches(viewHolder.itemView);
            }
        };
    }
    public static ViewAction clickChildViewWithId(final int id) {
        return new ViewAction() {
            @Override
            public Matcher<View> getConstraints() {
                return null;
            }

            @Override
            public String getDescription() {
                return "Клик по внутреннему элементу с ID: " + id;
            }

            @Override
            public void perform(androidx.test.espresso.UiController uiController, View view) {
                View v = view.findViewById(id);
                v.performClick();
            }
        };
    }

    public static Matcher<View> withDateInInterval(final LocalDate start, final LocalDate end) {
        return new BoundedMatcher<View, TextView>(TextView.class) {
            private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

            @Override
            public void describeTo(Description description) {
                description.appendText("дата должна быть между ")
                        .appendValue(start.format(formatter))
                        .appendText(" и ")
                        .appendValue(end.format(formatter));
            }

            @Override
            protected boolean matchesSafely(TextView textView) {
                try {
                    String dateText = textView.getText().toString().trim();
                    if (dateText.isEmpty()) {
                        return false;
                    }
                    String dateOnly = dateText.length() >= 10 ? dateText.substring(0, 10) : dateText;
                    LocalDate itemDate = LocalDate.parse(dateOnly, formatter);
                    return (itemDate.isEqual(start) || itemDate.isAfter(start))
                            && (itemDate.isEqual(end) || itemDate.isBefore(end));
                } catch (DateTimeParseException e) {
                    return false;
                }
            }
        };
    }

    // ============================================================
    // МАТЧЕР ДЛЯ ПРОВЕРКИ КОЛИЧЕСТВА ЭЛЕМЕНТОВ В RECYCLERVIEW
    // ============================================================

    public static Matcher<View> withRecyclerViewSize(final int expectedSize) {
        return new BoundedMatcher<View, RecyclerView>(RecyclerView.class) {
            @Override
            public void describeTo(Description description) {
                description.appendText("список должен содержать количество элементов: " + expectedSize);
            }

            @Override
            protected boolean matchesSafely(RecyclerView recyclerView) {
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                return adapter != null && adapter.getItemCount() == expectedSize;
            }
        };
    }

    public static Matcher<View> withRecyclerViewSizeGreaterThan(final int expectedSize) {
        return new BoundedMatcher<View, RecyclerView>(RecyclerView.class) {
            @Override
            public void describeTo(Description description) {
                description.appendText("размер списка должен быть больше: " + expectedSize);
            }

            @Override
            protected boolean matchesSafely(RecyclerView recyclerView) {
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                return adapter != null && adapter.getItemCount() > expectedSize;
            }
        };
    }

    // ============================================================
    // МАТЧЕР ДЛЯ ПРОВЕРКИ DRAWABLE В IMAGEVIEW
    // ============================================================

    public static Matcher<View> withDrawable(@DrawableRes final int drawableId) {
        return new BoundedMatcher<View, ImageView>(ImageView.class) {
            @Override
            public void describeTo(Description description) {
                description.appendText("с drawable из ресурса: " + drawableId);
            }

            @Override
            protected boolean matchesSafely(ImageView imageView) {
                if (imageView.getDrawable() == null) {
                    return false;
                }
                try {
                    android.graphics.drawable.Drawable expectedDrawable =
                            androidx.core.content.ContextCompat.getDrawable(imageView.getContext(), drawableId);

                    if (expectedDrawable == null) {
                        return false;
                    }

                    return Objects.equals(
                            expectedDrawable.getConstantState(),
                            imageView.getDrawable().getConstantState()
                    );
                } catch (Exception e) {
                    return false;
                }
            }
        };
    }

    public static ViewAssertion checkAllItemsInList(
            @IdRes final int iconViewId,
            @RawRes final int expectedRawIconId,
            @IdRes final int dateViewId,
            final LocalDate startDate,
            final LocalDate endDate,
            @IdRes final int statusViewId,
            final String expectedStatus) {

        return new ViewAssertion() {
            @Override
            public void check(View view, NoMatchingViewException noViewFoundException) {
                if (noViewFoundException != null) throw noViewFoundException;
                if (!(view instanceof RecyclerView))
                    throw new IllegalStateException("Not a RecyclerView");

                RecyclerView recyclerView = (RecyclerView) view;
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (adapter == null || adapter.getItemCount() == 0) {
                    throw new AssertionError("Список пуст, нечего проверять!");
                }

                for (int i = 0; i < adapter.getItemCount(); i++) {
                    recyclerView.scrollToPosition(i);
                    RecyclerView.ViewHolder holder = recyclerView.findViewHolderForAdapterPosition(i);

                    if (holder != null) {

                        boolean hasIcon = hasDescendant(allOf(
                                withId(iconViewId),
                                withDrawable(expectedRawIconId)
                        )).matches(holder.itemView);

                        boolean hasDate = hasDescendant(allOf(
                                withId(dateViewId),
                                withDateInInterval(startDate, endDate)
                        )).matches(holder.itemView);

                        boolean hasStatus = hasDescendant(allOf(
                                withId(statusViewId),
                                withText(expectedStatus)
                        )).matches(holder.itemView);

                        if (!hasIcon || !hasDate || !hasStatus) {
                            throw new AssertionError("Ошибка на позиции " + i +
                                    ". Карточка не соответствует параметрам фильтра. " +
                                    "hasIcon=" + hasIcon + ", hasDate=" + hasDate + ", hasStatus=" + hasStatus);
                        }
                    }
                }
            }
        };
    }
}