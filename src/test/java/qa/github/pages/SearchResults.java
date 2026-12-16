package qa.github.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class SearchResults {
    private final SelenideElement selenideLink = $("[href = '/selenide/selenide']");

    @Step("Открыть репозиторий селенида")
    public SelenideCodeTab openSelenideRepository() {
        selenideLink.click();
        return new SelenideCodeTab();
    }
}
