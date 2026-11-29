package com.poly.sof309.ui.tests;

import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.UnhandledAlertException;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.poly.sof309.ui.utils.DriverManager;
import com.poly.sof309.ui.utils.TestConfig;

/** Mỗi class test mở 1 trình duyệt riêng (=> session riêng). Test class nào cần giữ session giữa các test thì ghi đè isolateSession(). */
public abstract class BaseTest {

    @BeforeClass(alwaysRun = true)
    public void startBrowser() {
        DriverManager.start();
    }

    @BeforeMethod(alwaysRun = true)
    public void prepareSession() {
        if (isolateSession()) {
            resetSession();
        }
    }

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
        DriverManager.quit();
    }

    protected WebDriver driver() {
        return DriverManager.getDriver();
    }

    /** true: trước mỗi test xóa cookie (đăng xuất, giỏ trống). */
    protected boolean isolateSession() {
        return true;
    }

    private void resetSession() {
        WebDriver d = driver();
        try {
            d.get(TestConfig.BASE_URL + "home");
        } catch (UnhandledAlertException e) {
            // test trước còn alert mở: Selenium đã tự đóng alert, tiếp tục
        }
        try {
            d.switchTo().alert().accept();
        } catch (NoAlertPresentException ignored) {
            // không có alert
        }
        d.manage().deleteAllCookies();
    }
}
