package com.ngtest.core.config;

import com.ngtest.core.constants.Timeout;
import io.appium.java_client.android.AndroidDriver;

import java.time.Duration;

public final class DriverManager {

    private static final ThreadLocal<AndroidDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
    }

    public static void startDriver() {
        if (DRIVER.get() != null) {
            return;
        }

        AndroidDriver driver = new AndroidDriver(
                AppiumConfig.getServerUrl(),
                AppiumConfig.buildAndroidOptions()
        );

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Timeout.implicitWaitSeconds()));
        DRIVER.set(driver);
    }

    public static AndroidDriver getDriver() {
        AndroidDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("El driver no ha sido inicializado");
        }
        return driver;
    }

    public static AndroidDriver getDriverOrNull() {
        return DRIVER.get();
    }

    public static void quitDriver() {
        AndroidDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }
}
