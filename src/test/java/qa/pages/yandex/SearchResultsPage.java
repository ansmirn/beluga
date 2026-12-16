package qa.pages.yandex;

import io.qameta.allure.Step;
import qa.pages.BasePage;

import static com.codeborne.selenide.Selenide.$;


public class SearchResultsPage extends BasePage {

    @Step("Нажать на искомую ссылку на странице выдачи результата")
    public SearchResultsPage clickResults(String queryResults) {
        $("[href*='" + queryResults + "']").click();
        return this;
    }
}
