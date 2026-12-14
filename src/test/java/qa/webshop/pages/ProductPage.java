package qa.webshop.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class ProductPage {
    private final SelenideElement productName = $(".product-name");
    private final ElementsCollection processorOptions = $$("input[name='product_attribute_72_5_18']");
    private final SelenideElement quantityInput = $(".qty-input");
    private final SelenideElement productPrice = $(".price-value-72");
    private final SelenideElement addToCartButton = $("#add-to-cart-button-72");
    private final SelenideElement barNotification = $("#bar-notification");
    private final SelenideElement cartQuantityInHeader = $(".cart-qty");
    private final SelenideElement cartLink = $(".ico-cart");

    @Step("Получить название страницы продукта")
    public String getProductName() {
        return productName.getText();
    }

    @Step("Получить цену продукта")
    public String getProductPrice() {
        return productPrice.getText();
    }

    @Step("Проверить наименование страницы продукта")
    public ProductPage shouldHaveName(String itemName) {
        productName.shouldHave(text(itemName));
        return this;
    }

    // index 0 = slow, 1 = medium, 2 = fast
    @Step("Выбрать конфигурацию процессора")
    public ProductPage selectProcessor(int index) {
        processorOptions.get(index).click();
        return this;
    }

    @Step("Выбрать количество продукта")
    public ProductPage setProductQuantity(String itemQuantity) {
        quantityInput.setValue(itemQuantity);
        return this;
    }

    @Step("Проверить цену на странице продукта")
    public ProductPage shouldHavePrice(String itemPrice) {
        productPrice.shouldHave(text(itemPrice));
        return this;
    }

    @Step("Нажать кнопку добавления продукта в корзину")
    public ProductPage addToCart() {
        addToCartButton.click();
        return this;
    }

    @Step("Проверить уведомление об успешном добавлении товара в корзину")
    public ProductPage shouldShowSuccessNotification() {
        barNotification.shouldBe(visible);
        return this;
    }

    @Step("Проверить количество добавленных продуктов в шапке")
    public ProductPage shouldHaveCartQuantityInHeader(String itemQuantity) {
        cartQuantityInHeader.shouldHave(text("(" + itemQuantity + ")"));
        return this;
    }

    @Step("Перейти в корзину")
    public CartPage openCart() {
        cartLink.click();
        return new CartPage();
    }
}
