package qa.webshop.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class WSMainPage {

    private final SelenideElement registrationLink = $("a.ico-register");
    private final ElementsCollection menuItems = $$(".top-menu>li");
    private final SelenideElement desktopsItem = $("[href='/desktops']");

    @Step("Открыть странцу регистрации")
    public WSRegistrationPage openRegistration() {
        registrationLink.click();
        return new WSRegistrationPage();

    }

    @Step("Навести курсор на {name} в основном меню")
    public WSMainPage hoverMenuItem(String name) {
        menuItems.findBy(text(name)).hover();
        return this;
    }

    @Step("Открыть категорию desktops")
    public DesktopsPage openDesktopsCategory() {
        desktopsItem.click();
        return new DesktopsPage();
    }

}
