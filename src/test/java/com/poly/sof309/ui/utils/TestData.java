package com.poly.sof309.ui.utils;

/**
 * Danh sách người dùng của web lưu trong bộ nhớ (mất khi tắt Tomcat) và không cho trùng phone/email,
 * nên mỗi lần chạy test tạo tài khoản có số/email riêng theo RUN_ID.
 */
public final class TestData {
    public static final String RUN_ID = String.format("%08d", System.currentTimeMillis() % 100000000L);
    public static final String PASSWORD = "Pass@1234";

    // Tài khoản dùng cho LoginTest
    public static final String LOGIN_NAME = "Tester" + RUN_ID;
    public static final String LOGIN_PHONE = "09" + RUN_ID;
    public static final String LOGIN_EMAIL = "login" + RUN_ID + "@fisch.test";

    // Tài khoản dùng cho RegisterTest
    public static final String REG_NAME = "Newbie" + RUN_ID;
    public static final String REG_PHONE = "08" + RUN_ID;
    public static final String REG_EMAIL = "reg" + RUN_ID + "@fisch.test";

    private TestData() {
    }
}
