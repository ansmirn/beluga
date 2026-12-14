package qa.github.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class SelenideWikiTab {
    private final SelenideElement softAssertionsLink = $("[href='/selenide/selenide/wiki/SoftAssertions']");


    @Step("Нажать на пункт Soft Assertions")
    public SoftAssertionsPages goToPagesSoftAssertions() {
        softAssertionsLink.click();
        return new SoftAssertionsPages();
    }
}
