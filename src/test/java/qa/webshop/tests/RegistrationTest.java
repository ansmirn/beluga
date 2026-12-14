package qa.webshop.tests;

import io.qameta.allure.*;
import net.datafaker.Faker;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import qa.webshop.TestBase;
import qa.webshop.pages.WSMainPage;

import static com.codeborne.selenide.Selenide.open;
import static qa.webshop.config.Config.WEB_SHOP_URL;

public class RegistrationTest extends TestBase {
    private static final Faker faker = new Faker();

    @Test
    @Epic("Авторизация")
    @Feature("Регистрация")
    @Story("Успешная регистрация")
    @Severity(SeverityLevel.NORMAL)
    @Owner("Andrey")
    @Link(name = "TASK-128", url = "https://tms.by")
    @DisplayName("Регистрация нового пользователя")
    void registrationNewUserTest() {
        String password = faker.credentials().password();
        String email = faker.internet().emailAddress();

        open(WEB_SHOP_URL, WSMainPage.class)
                .openRegistration()
                .verifyRegistrationPageTitle()
                .selectGenderMale()
                .enterFirstName(faker.name().firstName())
                .enterLastName(faker.name().lastName())
                .enterEmail(email)
                .enterPassword(password)
                .confirmPassword(password)
                .clickRegisterButton()
                .verifyRegistrationResult()
                .verifyEmailInHeader(email);

    }
}
