package com.poly.sof309.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private final By phoneInput = By.name("phone");
    private final By passwordInput = By.name("password");
    private final By submitButton = By.cssSelector("form[action='dangnhap'] input[type='submit']");
    private final By errorBox = By.cssSelector(".loi");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage goTo() {
        openPath("dangnhap");
        return this;
    }

    /** @param user số phone hoặc email */
    public void login(String user, String pass) {
        type(phoneInput, user);
        type(passwordInput, pass);
        click(submitButton);
    }

    public boolean hasError() {
        return isPresent(errorBox);
    }

    public String getError() {
        return textOf(errorBox);
    }
}
