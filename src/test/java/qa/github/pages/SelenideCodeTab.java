package qa.github.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class SelenideCodeTab {
    private final SelenideElement wikiTab = $("[href='/selenide/selenide/wiki']");

    @Step("Перейти на таб Wiki")
    public SelenideWikiTab goToWikiTab() {
        wikiTab.click();
        return new SelenideWikiTab();
    }
}
