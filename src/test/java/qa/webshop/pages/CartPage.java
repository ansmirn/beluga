package qa.webshop.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class CartPage {
    private final SelenideElement productName = $(".product-name");
    private final SelenideElement productSubTotal = $(".product-subtotal");
    private final SelenideElement itemQuantity = $(".qty-input");
    private final SelenideElement productUnitPrice = $(".product-unit-price");

    @Step("Получить количество товаров в корзине")
    public String getQuantity() {
        return itemQuantity.getAttribute("value");
    }

    @Step("Получить цену за штуку в корзине")
    public String getUnitPrice() {
        return productUnitPrice.getText();
    }

    @Step("Получить сумму товаров в корзине")
    public String getSubtotal() {
        return productSubTotal.getText();
    }

    @Step("Проверка наименования товаров в корзине")
    public CartPage shouldHaveName(String itemName) {
        productName.shouldHave(text(itemName));
        return this;
    }

}
