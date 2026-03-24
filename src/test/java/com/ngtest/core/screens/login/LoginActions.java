package com.ngtest.core.screens.login;

import com.ngtest.core.hooks.ScenarioContext;

public class LoginActions {

    public static final String LOGIN_DATA_KEY = "loginData";
    private static final long ALERT_WAIT_SECONDS = 12;

    private final ScenarioContext scenarioContext;
    private final LoginScreen loginScreen;

    public LoginActions(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
        this.loginScreen = new LoginScreen();
    }

    public void openAppAndNavigateToLogin() {
        loginScreen.openLoginFlow();
    }

    public void enterDni(String dni) {
        LoginData loginData = getOrCreateLoginData();
        loginData.setDni(dni);
        loginScreen.enterDni(dni);
    }

    public String getEnteredDni() {
        return loginScreen.getEnteredDni();
    }

    public void setPassword(String password) {
        LoginData loginData = getOrCreateLoginData();
        loginData.setPassword(password);
    }

    public void submitCredentials() {
        LoginData loginData = getOrCreateLoginData();
        loginScreen.continueAfterDni();
        loginScreen.enterPassword(loginData.getPassword());
        loginScreen.tapLoginButton();
    }

    public boolean isUserOnHome() {
        return loginScreen.isHomeVisible();
    }

    public void waitForInitialAlertWindow() {
        // Espera corta previa a cierre de popups/alertas de arranque de AppClientes.
        try {
            Thread.sleep(2000L);
        } catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("La espera de alerta inicial fue interrumpida", interruptedException);
        }
    }

    public boolean closeInitialAlertWithXIfPresent() {
        return loginScreen.closeInitialAlertWithX(ALERT_WAIT_SECONDS);
    }

    private LoginData getOrCreateLoginData() {
        LoginData loginData = scenarioContext.get(LOGIN_DATA_KEY, LoginData.class);
        if (loginData == null) {
            loginData = new LoginData();
            scenarioContext.set(LOGIN_DATA_KEY, loginData);
        }
        return loginData;
    }
}
