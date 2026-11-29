package com.poly.sof309.ui.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.poly.sof309.ui.pages.CartPage;
import com.poly.sof309.ui.pages.ProductPage;

/** Web không có CRUD sản phẩm nên "luồng nghiệp vụ" ở đây là: xem skin -> thêm vào giỏ -> xóa -> thanh toán. */
public class CartTest extends BaseTest {

    /** Giữ nguyên session giữa các test để các test phụ thuộc nhau dùng chung 1 giỏ hàng. */
    @Override
    protected boolean isolateSession() {
        return false;
    }

    @Test(groups = "smoke", description = "Trang Skin hiển thị danh sách sản phẩm")
    public void testViewProductList() {
        ProductPage page = new ProductPage(driver()).goTo();
        Assert.assertTrue(page.getProductCount() > 0, "Phải có ít nhất 1 skin");
    }

    @Test(groups = "regression", description = "Tìm từ khóa không có -> báo không tìm thấy")
    public void testSearchNoResult() {
        ProductPage page = new ProductPage(driver()).goTo();
        page.search("zzzz-khong-co-skin-nay");

        Assert.assertTrue(page.isEmptyMessageShown());
        Assert.assertEquals(page.getProductCount(), 0);
    }

    @Test(groups = "smoke", description = "Thêm skin đầu tiên vào giỏ")
    public void testAddToCart() {
        ProductPage products = new ProductPage(driver()).goTo();
        String name = products.getFirstProductName();
        products.addFirstToCart();

        Assert.assertEquals(products.acceptAlert(), "Đã thêm skin vào giỏ trade!");
        Assert.assertEquals(products.getCartLabel(), "Giỏ trade (1)");

        CartPage cart = new CartPage(driver()).goTo();
        Assert.assertEquals(cart.getRowCount(), 1);
        Assert.assertTrue(cart.getFirstRowText().contains(name), "Giỏ phải chứa skin vừa thêm");
    }

    @Test(groups = "regression", dependsOnMethods = "testAddToCart", description = "Xóa skin khỏi giỏ")
    public void testRemoveFromCart() {
        CartPage cart = new CartPage(driver()).goTo();
        cart.removeFirst();

        Assert.assertTrue(cart.waitUntilEmpty(), "Giỏ phải trống sau khi xóa");
        Assert.assertEquals(cart.getRowCount(), 0);
    }

    @Test(groups = "regression", dependsOnMethods = "testRemoveFromCart", description = "Thêm lại rồi thanh toán")
    public void testCheckout() {
        ProductPage products = new ProductPage(driver()).goTo();
        products.addFirstToCart();
        products.acceptAlert();

        CartPage cart = new CartPage(driver()).goTo();
        cart.checkout();

        Assert.assertEquals(cart.acceptAlert(), "Thanh toán thành công!");
        Assert.assertEquals(cart.getCartLabel(), "Giỏ trade (0)");
    }
}
