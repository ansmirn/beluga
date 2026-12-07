package qa.webshop.tests;

import com.codeborne.selenide.Configuration;
import net.datafaker.Faker;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.EnumSource;
import qa.webshop.TestBase;
import qa.webshop.config.Browser;
import qa.webshop.pages.WSLoginPage;
import qa.webshop.pages.WSRegistrationPage;

import java.util.Locale;

import static com.codeborne.selenide.Selenide.*;
import static qa.webshop.config.Config.WEB_SHOP_REGISTRATION_URL;
import static qa.webshop.config.Config.WEB_SHOP_URL;

public class LoginTest extends TestBase {
    private static final Faker faker = new Faker();
    private static final String email = faker.internet().emailAddress();
    private static final String password = faker.credentials().password();

    @BeforeAll
    static void registration() {
        open(WEB_SHOP_REGISTRATION_URL, WSRegistrationPage.class)
                .register(faker.name().firstName(),
                        faker.name().lastName(),
                        email,
                        password);
        cookies().clear();

    }

    @Test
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

    @Test
    @Disabled("Дубль теста")
    @Tag("positive")
    void successLogin2() {
        open(WEB_SHOP_URL, WSLoginPage.class)
                .openLoginPage()
                .enterEmail(email)
                .enterPassword(password)
                .clickLoginButton()
                .verifyEmailInHeader(email);
        cookies().clear();
    }


    @ParameterizedTest
    @Tag("negative")
    @DisplayName("Авторизация с невалидным email")
    @CsvFileSource(resources = "/invalidEmail")
    void loginWithInvalidEmail(String email) {
        open(WEB_SHOP_URL, WSLoginPage.class)
                .openLoginPage()
                .enterEmail(email)
                .clickLoginButton()
                .verifyValidationError();
    }

    @ParameterizedTest
    @EnumSource(value = Browser.class, names ={"SAFARI"})
    @Tag("crossBrowser")
    @DisplayName("Кроссбраузерный запуск теста авторизации")
    void crossBrowserLoginWebShop(Browser browser) {
        Configuration.browser = browser.name().toLowerCase();
        open(WEB_SHOP_URL, WSLoginPage.class)
                .openLoginPage()
                .enterEmail(email)
                .enterPassword(password)
                .clickLoginButton()
                .verifyEmailInHeader(email);
    }

}
