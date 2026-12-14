package qa.mentor.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import qa.pages.BasePage;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;


public class BulgakovPage extends BasePage {

    private final SelenideElement wantToQaButton = $(byText("Хочу вкатиться в QA"));
    private final SelenideElement goPayButton = $(byText("Бегу оплачивать"));
    private final SelenideElement costLink = $("[href='#cost']");

    @Step("Перейти в меню стоимость")
    public BulgakovPage clickPrice() {
        costLink.click();
        return this;
    }

    @Step("Нажать на кнопку хочу вкатиться")
    public BulgakovPage clickWantToQa() {
        wantToQaButton.click();
        return this;
    }

    @Step("Нажать кнопку бегу оплачивать")
    public BulgakovPage goPay() {
        goPayButton.click();
        return this;
    }


}
