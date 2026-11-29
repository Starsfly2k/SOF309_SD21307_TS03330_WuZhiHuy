package com.poly.sof309.ui.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.poly.sof309.ui.pages.RegisterPage;
import com.poly.sof309.ui.utils.TestData;

public class RegisterTest extends BaseTest {

    @Test(groups = "smoke", description = "Đăng ký hợp lệ -> alert thành công và chuyển sang trang đăng nhập")
    public void testRegisterSuccess() {
        RegisterPage page = new RegisterPage(driver()).goTo();
        page.register(TestData.REG_NAME, TestData.REG_PHONE, TestData.REG_EMAIL,
                TestData.PASSWORD, TestData.PASSWORD);

        Assert.assertEquals(page.acceptAlert(), "Tài khoản đăng ký thành công");
        Assert.assertTrue(page.getCurrentUrl().contains("dangnhap"), "Phải chuyển sang /dangnhap");
    }

    @Test(groups = "regression", dependsOnMethods = "testRegisterSuccess",
            description = "Đăng ký lại đúng tài khoản vừa tạo -> báo trùng")
    public void testRegisterDuplicate() {
        RegisterPage page = new RegisterPage(driver()).goTo();
        page.register(TestData.REG_NAME, TestData.REG_PHONE, TestData.REG_EMAIL,
                TestData.PASSWORD, TestData.PASSWORD);

        Assert.assertTrue(page.hasError());
        Assert.assertEquals(page.getError(), "Tài khoản này đã đăng ký");
    }

    @DataProvider(name = "invalidRegisterData")
    public Object[][] invalidRegisterData() {
        return new Object[][] {
            // name, phone, email, password, confirm, thông báo lỗi mong đợi
            {"", "0912345678", "a@fisch.test", "Pass@1234", "Pass@1234", "Bạn chưa nhập tên"},
            {"Valid", "abc123", "a@fisch.test", "Pass@1234", "Pass@1234", "Số phone phải là kiểu số"},
            {"Valid", "0912345678", "abcfisch.test", "Pass@1234", "Pass@1234", "Email không đúng định dạng"},
            {"Valid", "0912345678", "a@fisch.test", "", "", "Bạn chưa nhập mật khẩu"},
            {"Valid", "0912345678", "a@fisch.test", "Pass@1234", "Khac@5678", "Mật khẩu và mật khẩu nhập lại không khớp"}
        };
    }

    @Test(groups = "regression", dataProvider = "invalidRegisterData",
            description = "Kiểm tra validation form đăng ký với nhiều bộ dữ liệu sai")
    public void testRegisterValidation(String name, String phone, String email,
            String password, String confirm, String expectedError) {
        RegisterPage page = new RegisterPage(driver()).goTo();
        page.register(name, phone, email, password, confirm);

        Assert.assertTrue(page.hasError(), "Phải hiện thông báo lỗi");
        Assert.assertEquals(page.getError(), expectedError);
    }
}
