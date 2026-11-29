package com.poly.sof309.ui.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.poly.sof309.ui.pages.LoginPage;
import com.poly.sof309.ui.pages.RegisterPage;
import com.poly.sof309.ui.utils.TestData;

public class LoginTest extends BaseTest {

    /** Tạo sẵn tài khoản để đăng nhập (web lưu user trong bộ nhớ nên phải đăng ký trong mỗi lần chạy). */
    @BeforeClass(alwaysRun = true)
    public void createAccount() {
        RegisterPage page = new RegisterPage(driver()).goTo();
        page.register(TestData.LOGIN_NAME, TestData.LOGIN_PHONE, TestData.LOGIN_EMAIL,
                TestData.PASSWORD, TestData.PASSWORD);
        Assert.assertEquals(page.acceptAlert(), "Tài khoản đăng ký thành công");
    }

    @DataProvider(name = "loginAccounts")
    public Object[][] loginAccounts() {
        return new Object[][] {
            // user (phone/email), password, đăng nhập được?, thông báo lỗi mong đợi
            {TestData.LOGIN_PHONE, TestData.PASSWORD, true, null},
            {TestData.LOGIN_EMAIL, TestData.PASSWORD, true, null},
            {TestData.LOGIN_EMAIL.toUpperCase(), TestData.PASSWORD, true, null},
            {TestData.LOGIN_PHONE, "SaiMatKhau", false, "Mật khẩu không đúng"},
            {"0000000000", TestData.PASSWORD, false, "Tài khoản chưa đăng ký"}
        };
    }

    @Test(groups = "smoke", dataProvider = "loginAccounts",
            description = "Đăng nhập hàng loạt bằng DataProvider (hợp lệ và không hợp lệ)")
    public void testLoginDataDriven(String user, String pass, boolean expectedSuccess, String expectedError) {
        LoginPage page = new LoginPage(driver()).goTo();
        page.login(user, pass);

        if (expectedSuccess) {
            Assert.assertEquals(page.acceptAlert(), "Đăng nhập thành công");
            Assert.assertTrue(page.isLoggedIn(), "Header phải hiện lời chào");
            Assert.assertTrue(page.getGreeting().contains(TestData.LOGIN_NAME));
        } else {
            Assert.assertTrue(page.hasError(), "Phải hiện thông báo lỗi");
            Assert.assertEquals(page.getError(), expectedError);
            Assert.assertFalse(page.isLoggedIn());
        }
    }

    @Test(groups = "regression", dependsOnMethods = "testLoginDataDriven",
            description = "Đăng nhập xong thì đăng xuất được")
    public void testLogout() {
        LoginPage page = new LoginPage(driver()).goTo();
        page.login(TestData.LOGIN_PHONE, TestData.PASSWORD);
        page.acceptAlert();

        page.logout();
        Assert.assertTrue(page.waitUntilLoggedOut(), "Sau đăng xuất không còn lời chào");
    }
}
