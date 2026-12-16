package qa.webshop.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class WSLoginPage {
    private final SelenideElement loginLink = $(".ico-login");
    private final SelenideElement emailInput = $("#Email");
    private final SelenideElement passwordInput = $("#Password");
    private final SelenideElement logInButton = $(".login-button");
    private final SelenideElement emailInHeader = $("div.header-links ul li");
    private final SelenideElement errorMessage = $(".field-validation-error");

    @Step("Открыть страницу авторизации")
    public WSLoginPage openLoginPage() {
        loginLink.click();
        return this;
    }

    @Step("Ввести email {email}")
    public WSLoginPage enterEmail(String email) {
        emailInput.setValue(email);
        return this;
    }

    @Step("Ввести пароль")
    public WSLoginPage enterPassword(String password) {
        passwordInput.setValue(password);
        return this;
    }

    @Step("Нажать кнопку входа")
    public WSLoginPage clickLoginButton() {
        logInButton.click();
        return this;
    }

    @Step("Проверить наличие ошибки валидации")
    public WSLoginPage verifyValidationError() {
        errorMessage.shouldBe(visible);
        return this;
    }

    @Step("Проверить email наличие в шапке")
    public void verifyEmailInHeader(String email) {
        emailInHeader.shouldHave(text(email));
    }
}
