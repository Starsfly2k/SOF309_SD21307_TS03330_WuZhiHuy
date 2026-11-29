package com.poly.sof309.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {
    private final By nameInput = By.name("name");
    private final By phoneInput = By.name("phone");
    private final By emailInput = By.name("email");
    private final By passwordInput = By.name("password");
    private final By confirmInput = By.name("confirm");
    private final By submitButton = By.cssSelector("form[action='dangky'] input[type='submit']");
    private final By errorBox = By.cssSelector(".loi");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public RegisterPage goTo() {
        openPath("dangky");
        return this;
    }

    public void register(String name, String phone, String email, String password, String confirm) {
        type(nameInput, name);
        type(phoneInput, phone);
        type(emailInput, email);
        type(passwordInput, password);
        type(confirmInput, confirm);
        click(submitButton);
    }

    public boolean hasError() {
        return isPresent(errorBox);
    }

    public String getError() {
        return textOf(errorBox);
    }
}
