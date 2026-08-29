package ru.iteco.fmhandroid.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import io.qameta.allure.kotlin.Allure;
import ru.iteco.fmhandroid.R;

public class AboutPage {

    public void checkAllElementsAreDisplayed() {
        Allure.step("TC-19: Проверка, что все элементы экрана 'О приложении' отображаются");
        checkVersionTitleIsDisplayed();
        checkVersionValueIsDisplayed();
        checkPrivacyPolicyLabelIsDisplayed();
        checkPrivacyPolicyValueIsDisplayed();
        checkTermsOfUseLabelIsDisplayed();
        checkTermsOfUseValueIsDisplayed();
        checkCompanyInfoLabelIsDisplayed();
    }

    public void checkVersionTitleIsDisplayed() {
        Allure.step("Проверка, что заголовок 'Версия:' отображается");
        int versionTitleId = R.id.about_version_title_text_view;
        onView(withId(versionTitleId)).check(matches(isDisplayed()));
    }

    public void checkVersionValueIsDisplayed() {
        Allure.step("Проверка, что значение версии '1.0.0' отображается");
        int versionValueId = R.id.about_version_value_text_view;
        onView(withId(versionValueId)).check(matches(isDisplayed()));
    }

    public void checkPrivacyPolicyLabelIsDisplayed() {
        Allure.step("Проверка, что метка 'Политика конфиденциальности:' отображается");
        int privacyPolicyLabelId = R.id.about_privacy_policy_label_text_view;
        onView(withId(privacyPolicyLabelId)).check(matches(isDisplayed()));
    }

    public void checkPrivacyPolicyValueIsDisplayed() {
        Allure.step("Проверка, что ссылка на политику конфиденциальности отображается");
        int privacyPolicyValueId = R.id.about_privacy_policy_value_text_view;
        onView(withId(privacyPolicyValueId)).check(matches(isDisplayed()));
    }

    public void checkTermsOfUseLabelIsDisplayed() {
        Allure.step("Проверка, что метка 'Пользовательское соглашение:' отображается");
        int termsOfUseLabelId = R.id.about_terms_of_use_label_text_view;
        onView(withId(termsOfUseLabelId)).check(matches(isDisplayed()));
    }

    public void checkTermsOfUseValueIsDisplayed() {
        Allure.step("Проверка, что ссылка на пользовательское соглашение отображается");
        int termsOfUseValueId = R.id.about_terms_of_use_value_text_view;
        onView(withId(termsOfUseValueId)).check(matches(isDisplayed()));
    }

    public void checkCompanyInfoLabelIsDisplayed() {
        Allure.step("Проверка, что информация о компании отображается");
        int companyInfoLabelId = R.id.about_company_info_label_text_view;
        onView(withId(companyInfoLabelId)).check(matches(isDisplayed()));
    }

    public void checkVersionIsCorrect() {
        Allure.step("Проверка, что версия приложения соответствует ожидаемой '1.0.0'");
        //    private final String versionTitleText = "Версия:";
        String versionValueText = "1.0.0";
        onView(withText(versionValueText)).check(matches(isDisplayed()));
    }

    public void checkPrivacyPolicyIsCorrect() {
        Allure.step("Проверка, что ссылка на политику конфиденциальности соответствует ожидаемой");
        String privacyPolicyValueText = "https://vhospice.org/#/privacy-policy";
        onView(withText(privacyPolicyValueText)).check(matches(isDisplayed()));
    }

    public void checkTermsOfUseIsCorrect() {
        Allure.step("Проверка, что ссылка на пользовательское соглашение соответствует ожидаемой");
        //    private final String termsOfUseLabelText = "Пользовательское соглашение:";
        String termsOfUseValueText = "https://vhospice.org/#/terms-of-use";
        onView(withText(termsOfUseValueText)).check(matches(isDisplayed()));
    }

    public void checkCompanyInfoIsCorrect() {
        Allure.step("Проверка, что информация о компании соответствует ожидаемой");
        String companyInfoLabelText = "© Айтеко, 2022";
        onView(withText(companyInfoLabelText)).check(matches(isDisplayed()));
    }
}