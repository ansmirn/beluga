package qa.webshop.tests;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.*;
import net.datafaker.Faker;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.EnumSource;
import qa.webshop.TestBase;
import qa.webshop.config.Browser;
import qa.webshop.pages.WSLoginPage;
import qa.webshop.pages.WSRegistrationPage;

import static com.codeborne.selenide.Selenide.*;
import static qa.webshop.config.Config.*;

public class LoginTest extends TestBase {
    private static final Faker faker = new Faker();
    private static final String email = faker.internet().emailAddress();
    private static final String password = faker.credentials().password();

    @Nested
    public class PositiveTests {
        @BeforeEach
        void registration() {
            open(WEB_SHOP_REGISTRATION_URL, WSRegistrationPage.class)
                    .register(faker.name().firstName(),
                            faker.name().lastName(),
                            email,
                            password);
            cookies().clear();

        }

        @Test
        @Severity(SeverityLevel.NORMAL)
        @Owner("Andrey")
        @Link(name = "TASK-124", url = "https://tms.by")
        @Tag("positive")
        @DisplayName("Успешная авторизация в магизине")
        void successLogin() {
            open(WEB_SHOP_URL, WSLoginPage.class)
                    .openLoginPage()
                    .enterEmail(email)
                    .enterPassword(password)
                    .clickLoginButton()
                    .verifyEmailInHeader(email);
            cookies().clear();
        }

        @ParameterizedTest
        @EnumSource(value = Browser.class, names = {"CHROME"})
        @Tag("crossBrowser")
        @DisplayName("Кроссбраузерный запуск теста авторизации")
        @Severity(SeverityLevel.NORMAL)
        @Owner("Andrey")
        @Link(name = "TASK-127", url = "https://tms.by")
        void crossBrowserLoginWebShop(Browser browser) {
            Configuration.browser = browser.name().toLowerCase();
            open(WEB_SHOP_LOGIN_URL, WSLoginPage.class)
                    .enterEmail(email)
                    .enterPassword(password)
                    .clickLoginButton()
                    .verifyEmailInHeader(email);
            cookies().clear();
        }
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Owner("Andrey")
    @Link(name = "TASK-125", url = "https://tms.by")
    @Disabled("Дубль теста")
    @Tag("positive")
    void successLogin2() {
        open(WEB_SHOP_URL, WSLoginPage.class)
                .openLoginPage()
                .enterEmail(email)
                .enterPassword(password)
                .clickLoginButton()
                .verifyEmailInHeader(email);
    }


    @ParameterizedTest
    @DisplayName("Авторизация с невалидным email")
    @Tag("negative")
    @Severity(SeverityLevel.NORMAL)
    @Owner("Andrey")
    @Link(name = "TASK-126", url = "https://tms.by")
    @CsvFileSource(resources = "/invalidEmail")
    void loginWithInvalidEmail(String email) {
        open(WEB_SHOP_LOGIN_URL, WSLoginPage.class)
                .enterEmail(email)
                .clickLoginButton()
                .verifyValidationError();
    }



}
