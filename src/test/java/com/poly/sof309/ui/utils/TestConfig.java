package com.poly.sof309.ui.utils;

public final class TestConfig {
    /** URL gốc của web chạy trên Tomcat (Eclipse). Đổi bằng: mvn test -Dbase.url=http://localhost:8080/FischSkinTrade/ */
    public static final String BASE_URL = normalize(
            System.getProperty("base.url", "http://localhost:8080/FischSkinTrade/"));

    private TestConfig() {
    }

    private static String normalize(String url) {
        if (url == null || url.isEmpty() || url.startsWith("${")) {
            url = "http://localhost:8080/FischSkinTrade/";
        }
        return url.endsWith("/") ? url : url + "/";
    }
}
