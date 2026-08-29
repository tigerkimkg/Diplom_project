package ru.iteco.fmhandroid.utils;

import android.graphics.Bitmap;
import android.util.Log;

import androidx.test.runner.screenshot.Screenshot;

import org.junit.rules.TestWatcher;
import org.junit.runner.Description;

import java.io.ByteArrayOutputStream;
import java.io.File;

import io.qameta.allure.kotlin.Allure;


public class ScreenshotOnFailureListener extends TestWatcher {

    private static final String TAG = "SCREENSHOT";

    private static final String ALLURE_RESULTS_DIR = "/data/data/ru.iteco.fmhandroid/files/allure-results";

    @Override
    protected void failed(Throwable e, Description description) {
        String testName = description.getMethodName();
        Log.d(TAG, "Тест упал: " + testName + ". Делаем скриншот...");
        createAllureResultsDirectory();
        takeScreenshot(testName);
    }

    private void createAllureResultsDirectory() {
        try {
            File dir = new File(ALLURE_RESULTS_DIR);
            if (!dir.exists()) {
                boolean created = dir.mkdirs();
                if (created) {
                    Log.d(TAG, "Папка создана: " + ALLURE_RESULTS_DIR);
                } else {
                    Log.w(TAG, "Не удалось создать папку: " + ALLURE_RESULTS_DIR);
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "Ошибка при создании папки: " + ALLURE_RESULTS_DIR, e);
        }
    }

    private void takeScreenshot(String testName) {
        try {
            Bitmap screenshot = Screenshot.capture().getBitmap();

            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            screenshot.compress(Bitmap.CompressFormat.PNG, 100, stream);
            byte[] screenshotBytes = stream.toByteArray();


            Allure.attachment(
                    testName + "_screenshot",
                    new java.io.ByteArrayInputStream(screenshotBytes),
                    "image/png",
                    "png"
            );

            Log.d(TAG, "Скриншот успешно добавлен в Allure-отчёт: " + testName);

        } catch (Exception e) {
            Log.e(TAG, "Не удалось сделать скриншот для теста: " + testName, e);

            takeScreenshotAlternative(testName);
        }
    }

    private void takeScreenshotAlternative(String testName) {
        try {
            android.app.Instrumentation instrumentation =
                    androidx.test.platform.app.InstrumentationRegistry.getInstrumentation();
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.P) {
                android.app.UiAutomation uiAutomation = instrumentation.getUiAutomation();
                Bitmap screenshot = uiAutomation.takeScreenshot();

                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                screenshot.compress(Bitmap.CompressFormat.PNG, 100, stream);
                byte[] screenshotBytes = stream.toByteArray();

                Allure.attachment(
                        testName + "_screenshot",
                        new java.io.ByteArrayInputStream(screenshotBytes),
                        "image/png",
                        "png"
                );

                Log.d(TAG, "Скриншот (альтернативный) добавлен в Allure-отчёт: " + testName);
            }
        } catch (Exception e) {
            Log.e(TAG, "Не удалось сделать скриншот альтернативным способом", e);
        }
    }
}