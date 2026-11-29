package com.poly.sof309.ui.pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.poly.sof309.ui.utils.TestConfig;

/** Chứa hàm dùng chung và locator của header (có ở mọi trang). Không dùng Thread.sleep(). */
public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    // ----- Locator header -----
    private final By cartLink = By.cssSelector(".nav a[href='giohang']");
    private final By logoutLink = By.cssSelector(".nav a[href='dangxuat']");
    private final By greeting = By.xpath("//div[contains(@class,'nav')]//a[starts-with(normalize-space(.),'Xin chào')]");

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected void openPath(String path) {
        driver.get(TestConfig.BASE_URL + path);
    }

    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        WebElement e = waitVisible(locator);
        e.clear();
        e.sendKeys(text == null ? "" : text);
    }

    protected String textOf(By locator) {
        return waitVisible(locator).getText().trim();
    }

    protected boolean isPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    // ----- Alert: web hiển thị thông báo bằng alert() nên phải bắt tường minh -----
    /** Chờ alert xuất hiện, đọc nội dung rồi bấm OK. */
    public String acceptAlert() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String text = alert.getText();
        alert.accept();
        return text;
    }

    public void acceptAlertIfPresent() {
        try {
            driver.switchTo().alert().accept();
        } catch (NoAlertPresentException ignored) {
            // không có alert
        }
    }

    // ----- Header -----
    /** Ví dụ "Giỏ trade (2)". */
    public String getCartLabel() {
        return textOf(cartLink);
    }

    public boolean isLoggedIn() {
        return isPresent(greeting);
    }

    public String getGreeting() {
        return textOf(greeting);
    }

    public void logout() {
        click(logoutLink);
    }

    /** Chờ trang tải lại xong và không còn lời chào "Xin chào, ..." trên header. */
    public boolean waitUntilLoggedOut() {
        return wait.until(d -> d.findElements(greeting).isEmpty());
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
