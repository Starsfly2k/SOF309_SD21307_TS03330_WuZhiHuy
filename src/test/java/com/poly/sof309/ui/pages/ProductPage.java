package com.poly.sof309.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Trang danh sách skin (/sanpham): tìm kiếm, lọc và thêm vào giỏ. */
public class ProductPage extends BasePage {
    private final By searchInput = By.cssSelector("form.filters input[name='q']");
    private final By searchButton = By.cssSelector("form.filters button[type='submit']");
    private final By productCards = By.cssSelector(".product");
    private final By firstProductName = By.cssSelector(".product h3");
    private final By firstAddButton = By.cssSelector(".product form button.btn");
    private final By emptyMessage = By.xpath("//p[contains(.,'Không tìm thấy skin phù hợp')]");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public ProductPage goTo() {
        openPath("sanpham");
        return this;
    }

    public int getProductCount() {
        return driver.findElements(productCards).size();
    }

    public String getFirstProductName() {
        return textOf(firstProductName);
    }

    public void search(String keyword) {
        type(searchInput, keyword);
        click(searchButton);
    }

    public boolean isEmptyMessageShown() {
        return isPresent(emptyMessage);
    }

    /** Bấm "Thêm vào giỏ" của skin đầu tiên; trang sẽ tải lại và hiện alert. */
    public void addFirstToCart() {
        click(firstAddButton);
    }
}
