package com.poly.sof309.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Trang giỏ trade (/giohang). */
public class CartPage extends BasePage {
    private final By rows = By.cssSelector("tr.dong");
    private final By firstRowName = By.cssSelector("tr.dong td:first-child");
    private final By removeButton = By.cssSelector("tr.dong button.btn");
    private final By checkoutButton = By.cssSelector("button.btn.alt");
    private final By emptyMessage = By.xpath("//p[contains(.,'Giỏ hàng của bạn đang trống')]");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public CartPage goTo() {
        openPath("giohang");
        return this;
    }

    public int getRowCount() {
        return driver.findElements(rows).size();
    }

    public String getFirstRowText() {
        return textOf(firstRowName);
    }

    public void removeFirst() {
        click(removeButton);
    }

    public void checkout() {
        click(checkoutButton);
    }

    /** Chờ trang tải lại và hiện thông báo giỏ trống (sau khi xóa skin cuối cùng). */
    public boolean waitUntilEmpty() {
        return waitVisible(emptyMessage).isDisplayed();
    }
}
