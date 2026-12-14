package qa.pages.yandex;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class SearchPage {
    private final SelenideElement inputSearch = $("textarea.search3__input");
    private final SelenideElement buttonSearch = $("button.search3__button");

    @Step("Ввести в строку поиска яедекса {query}")
    public SearchPage search(String query) {
        inputSearch.setValue(query);
        return this;
    }

    @Step("Нажать на кнопку посика")
    public SearchResultsPage clickSearch() {
        buttonSearch.click();
        return new SearchResultsPage();
    }

}
