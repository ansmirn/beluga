package qa.github.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.url;

public class SoftAssertionsPages {
    private static final String PAGE_URL = "https://github.com/selenide/selenide/wiki/SoftAssertions";

    private final SelenideElement pageContent = $(".markdown-body");

    @Step("Проверить наличие примеров использования")
    public SoftAssertionsPages checkText(String expectedText) {
        pageContent.shouldHave(text(expectedText));
        return this;
    }

    @Step("Проверить URL страницы SoftAssertions")
    public SoftAssertionsPages checkUrl() {
        webdriver().shouldHave(url(PAGE_URL));
        return this;
    }

}
