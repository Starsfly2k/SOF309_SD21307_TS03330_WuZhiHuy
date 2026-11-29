# FischSkinTrade – Selenium POM + TestNG (Tuần 3 + 4)

## Chạy thử
1. Chạy web trên Tomcat trong Eclipse (Run on Server) -> mở được `http://localhost:8080/FischSkinTrade/`.
2. Mở terminal tại thư mục project (có `pom.xml`):
   - Unit test JUnit (như cũ): `mvn test`
   - Selenium + TestNG, toàn bộ: `mvn test -Pselenium`
   - Chỉ nhóm smoke: `mvn test -Pselenium -DsuiteFile=testng-smoke.xml`
   - Khác cổng/context: `mvn test -Pselenium -Dbase.url=http://localhost:8081/FischSkinTrade/`
3. Test fail -> ảnh lưu ở `screenshots/`.

Cần: JDK 17, Maven, Chrome (Selenium 4 tự tải chromedriver).

## Cấu trúc
- `pages/`: BasePage, LoginPage, RegisterPage, ProductPage, CartPage (chỉ chứa locator + hành động) – Tuần 3
- `tests/`: RegisterTest, LoginTest, CartTest (chỉ chứa kịch bản + assert) – Tuần 3, 4
- `utils/`: DriverManager, TestConfig, TestData, TestListener (chụp ảnh lỗi) – Tuần 4
- `testng.xml`: suite đầy đủ + listener; `testng-smoke.xml`: chỉ nhóm smoke

## Tuần 4 nằm ở đâu
- Groups smoke/regression + `dependsOnMethods`: RegisterTest, LoginTest, CartTest
- `@DataProvider`: `RegisterTest.invalidRegisterData`, `LoginTest.loginAccounts`
- `ITestListener` chụp ảnh: `utils/TestListener.java`, khai báo trong `testng.xml`

## Lưu ý về web này
- Thông báo kết quả là `alert()` (footer.jspf) nên page object có `acceptAlert()`.
- Người dùng lưu trong bộ nhớ, mất khi restart Tomcat -> `TestData` tạo phone/email riêng mỗi lần chạy.
