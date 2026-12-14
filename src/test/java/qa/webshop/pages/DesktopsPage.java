package qa.webshop.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class DesktopsPage {
    private final SelenideElement cheapComputer = $("[href='/build-your-cheap-own-computer']");

    @Step("Выбрать компьютер для ручной сборки")
    public CheapComputerPage openCheapComputer() {
        cheapComputer.click();
        return new CheapComputerPage();
    }
}
