package qa.webshop.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class CheapComputerPage {
    private final SelenideElement productName = $(".product-name");
    private final SelenideElement quantityInput = $(".qty-input");
    private final SelenideElement productPrice = $(".price-value-72");
    private final SelenideElement addToCartButton = $("#add-to-cart-button-72");
    private final SelenideElement barNotification = $("#bar-notification");
    private final SelenideElement cartQuantityInHeader = $(".cart-qty");
    private final SelenideElement cartLink = $(".ico-cart");
    private final ElementsCollection processorLabels =
            $$("label[for^='product_attribute_72_5_18_']");

    @Step("Получить название страницы продукта")
    public String getProductName() {
        return productName.getText();
    }

    @Step("Получить цену продукта")
    public String getProductPrice() {
        return productPrice.getText();
    }

    @Step("Проверить наименование страницы продукта")
    public CheapComputerPage shouldHaveName(String itemName) {
        productName.shouldHave(text(itemName));
        return this;
    }

    @Step("Выбрать конфигурацию процессора: {processor}")
    public CheapComputerPage selectProcessor(String processor) {
        processorLabels.findBy(text(processor)).click();
        return this;
    }

    @Step("Выбрать количество продукта")
    public CheapComputerPage setProductQuantity(String itemQuantity) {
        quantityInput.setValue(itemQuantity);
        return this;
    }

    @Step("Нажать кнопку добавления продукта в корзину")
    public CheapComputerPage addToCart() {
        addToCartButton.click();
        return this;
    }

    @Step("Проверить уведомление об успешном добавлении товара в корзину")
    public CheapComputerPage shouldShowSuccessNotification() {
        barNotification.shouldBe(visible).shouldHave(cssClass("success")).shouldHave(text("The product has been added to your shopping cart"));
        return this;
    }

    @Step("Проверить количество добавленных продуктов в шапке")
    public CheapComputerPage shouldHaveCartQuantityInHeader(String itemQuantity) {
        cartQuantityInHeader.shouldHave(text("(" + itemQuantity + ")"));
        return this;
    }

    @Step("Перейти в корзину")
    public CartPage openCart() {
        cartLink.click();
        return new CartPage();
    }
}
