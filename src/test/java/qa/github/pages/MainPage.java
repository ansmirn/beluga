package qa.github.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class MainPage {
    private final SelenideElement searchButton = $("[aria-label = 'Search or jump to, type / to search']");
    private final SelenideElement searchInput = $("[aria-label='Search or jump to']");

    @Step("Нажать кнопку поиска")
    public MainPage clickSearch() {
        searchButton.click();
        return this;
    }

    @Step("Ввести в строку поиска {query}")
    public SearchResults input(String query) {
        searchInput.setValue(query).pressEnter();
        return new SearchResults();
    }


}
