package com.ngtest.core.screens.login;

import com.ngtest.core.base.BaseScreen;
import com.ngtest.core.config.EnvironmentConfig;
import org.openqa.selenium.WebElement;

public class LoginScreen extends BaseScreen {

    private final Locator welcomeRegisterButton = locatorFromPrefix("locator.login.welcome.register");
    private final Locator optionalPermissionAllowButton = locatorFromPrefix("locator.login.permission.allow");
    private final Locator dniField = locatorFromPrefix("locator.login.dni.field");
    private final Locator continueButton = locatorFromPrefix("locator.login.continue.button");
    private final Locator passwordField = locatorFromPrefix("locator.login.password.field");
    private final Locator loginButton = locatorFromPrefix("locator.login.submit.button");
    private final Locator homeIdentifier = locatorFromPrefix("locator.login.home.identifier");
    private final Locator appAlertCloseXButton = locatorFromPrefix("locator.alert.initial.close");

    public void openLoginFlow() {
        click(welcomeRegisterButton);
        clickIfVisible(optionalPermissionAllowButton);
    }

    public void enterDni(String dni) {
        type(dniField, dni);
    }

    public String getEnteredDni() {
        WebElement element = waitForVisible(dniField);
        String value = element.getAttribute("text");
        if (value == null || value.isBlank()) {
            value = element.getText();
        }
        return value == null ? "" : value.trim();
    }

    public void continueAfterDni() {
        click(continueButton);
    }

    public void enterPassword(String password) {
        type(passwordField, password);
    }

    public void tapLoginButton() {
        click(loginButton);
    }

    public boolean isHomeVisible() {
        return isVisible(homeIdentifier);
    }

    public boolean closeInitialAlertWithX(long waitSeconds) {
        return clickIfVisible(appAlertCloseXButton, waitSeconds);
    }

    private Locator locatorFromPrefix(String keyPrefix) {
        return locator(
                EnvironmentConfig.getOptional(keyPrefix + ".accessibilityId"),
                EnvironmentConfig.getOptional(keyPrefix + ".resourceId"),
                EnvironmentConfig.getOptional(keyPrefix + ".uiSelector"),
                EnvironmentConfig.getOptional(keyPrefix + ".xpath")
        );
    }
}
