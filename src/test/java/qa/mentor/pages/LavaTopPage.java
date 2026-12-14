package qa.mentor.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class LavaTopPage {
    private final SelenideElement currencyDropdown = $("[data-at='BuyPanel/price/currency']");
    private final ElementsCollection currencyOptions = $$("[role='option']");
    private final SelenideElement price = $("h3[data-at='H3']");

    @Step("Открыть выпадающий список выбора валюты")
    public LavaTopPage openCurrencyDropdown() {
        currencyDropdown.click();
        return this;
    }

    @Step("Выбрать российский рубль")
    public LavaTopPage selectRub() {
        currencyOptions.filterBy(visible).findBy(exactText("RUB")).click();
        return this;
    }

    @Step("Проверить стоимость курсов")
    public LavaTopPage checkSum(String expectedSum) {
        price.shouldHave(exactText(expectedSum));
        return this;
    }
}
