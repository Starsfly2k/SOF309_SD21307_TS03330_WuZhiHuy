package com.poly.sof309.ui.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

/** Tự chụp ảnh màn hình vào thư mục screenshots/ mỗi khi một test fail. */
public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = DriverManager.getDriver();
        if (driver == null) {
            return;
        }
        try {
            File src = capture(driver);
            Path dest = Paths.get("screenshots",
                    result.getMethod().getMethodName() + "_" + System.currentTimeMillis() + ".png");
            Files.createDirectories(dest.getParent());
            Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Đã lưu ảnh lỗi: " + dest.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Không lưu được ảnh lỗi: " + e.getMessage());
        }
    }

    private File capture(WebDriver driver) {
        try {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        } catch (RuntimeException e) {
            // Web này dùng alert() để báo kết quả: alert đang mở sẽ chặn chụp ảnh -> đóng rồi chụp lại
            try {
                driver.switchTo().alert().accept();
            } catch (NoAlertPresentException ignored) {
                // không có alert, lỗi khác
            }
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        }
    }
}
