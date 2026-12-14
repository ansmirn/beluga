package qa.webshop.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class WSRegistrationPage {
    private final SelenideElement pageTitle = $("div.page-title");
    private final SelenideElement maleGenderRadio = $("#gender-male");
    private final SelenideElement firstNameInput = $("#FirstName");
    private final SelenideElement lastNameInput = $("#LastName");
    private final SelenideElement emailInput = $("#Email");
    private final SelenideElement passwordInput = $("#Password");
    private final SelenideElement confirmPasswordInput = $("#ConfirmPassword");
    private final SelenideElement registerButton = $("#register-button");
    private final SelenideElement registrationResultMessage = $("div.result");
    private final SelenideElement emailInHeader = $("div.header-links ul li");

    @Step("Регистрация нового пользователя")
    public void register(String firstName, String lastName, String email, String password) {
        selectGenderMale()
                .enterFirstName(firstName)
                .enterLastName(lastName)
                .enterEmail(email)
                .enterPassword(password)
                .confirmPassword(password)
                .clickRegisterButton();
    }

    @Step("Проверка заголовка страницы")
    public WSRegistrationPage verifyRegistrationPageTitle() {
        pageTitle.shouldHave(text("Register"));
        return this;
    }

    @Step("Выбор мужского пола")
    public WSRegistrationPage selectGenderMale() {
        maleGenderRadio.click();
        return this;
    }

    @Step("Ввод имени пользователя")
    public WSRegistrationPage enterFirstName(String firstName) {
        firstNameInput.setValue(firstName);
        return this;
    }

    @Step("Ввод фамилии пользователя")
    public WSRegistrationPage enterLastName(String lastName) {
        lastNameInput.setValue(lastName);
        return this;
    }

    @Step("Ввод email пользователя")
    public WSRegistrationPage enterEmail(String email) {
        emailInput.setValue(email);
        return this;
    }

    @Step("Ввод пароля")
    public WSRegistrationPage enterPassword(String password) {
        passwordInput.setValue(password);
        return this;
    }

    @Step("Подтверждение пароля")
    public WSRegistrationPage confirmPassword(String password) {
        confirmPasswordInput.setValue(password);
        return this;
    }

    @Step("Нажать кнопку регистрации")
    public WSRegistrationPage clickRegisterButton() {
        registerButton.click();
        return this;
    }

    @Step("Проверка результата регистрации")
    public WSRegistrationPage verifyRegistrationResult() {
        registrationResultMessage.shouldHave(text("Your registration completed"));
        return this;
    }

    @Step("Проверить наличие email в шапке")
    public void verifyEmailInHeader(String email) {
        emailInHeader.shouldHave(text(email));
    }


}
