package qa.webshop.tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import qa.webshop.TestBase;
import qa.webshop.pages.CartPage;
import qa.webshop.pages.CheapComputerPage;
import qa.webshop.pages.WSMainPage;
import qa.webshop.steps.AuthSteps;

import java.util.Locale;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CartTest extends TestBase {

    private static final String ITEM_QUANTITY = "2";
    private static final String PRODUCT_NAME = "Build your own cheap computer";
    private static final Map<String, Double> PROCESSOR_EXTRA =
            Map.of("Slow", 0.0, "Medium", 15.0, "Fast", 100.0);

    private final AuthSteps authSteps = new AuthSteps();
    private final WSMainPage wsMainPage = new WSMainPage();
    private final CheapComputerPage productPage = new CheapComputerPage();

    @BeforeEach
    @Description("Регистрация нового пользователя")
    void registerNewUser() {
        authSteps.registrationNewUser();
    }

    @ParameterizedTest(name = "Процессор: {0}")
    @ValueSource(strings = {"Slow", "Medium", "Fast"})
    @Severity(SeverityLevel.CRITICAL)
    @Owner("Andrey")
    @Link(name = "TASK-122", url = "https://tms.by")
    @DisplayName("Добавление копьютера в корзину и проверка суммы и колчиества товара в корзине")
    void addProductToCart_shouldShowCorrectQuantityAndSubtotal(String processor) {
        wsMainPage.hoverMenuItem("Computers")
                .openDesktopsCategory()
                .openCheapComputer();

        double basePrice = Double.parseDouble(productPage.getProductPrice());
        double expectedUnitPrice = basePrice + PROCESSOR_EXTRA.get(processor);
        String expectedUnit = String.format(Locale.US, "%.2f", expectedUnitPrice);
        String expectedSubtotal = String.format(Locale.US, "%.2f",
                expectedUnitPrice * Integer.parseInt(ITEM_QUANTITY));

        CartPage cart = productPage.shouldHaveName(PRODUCT_NAME)
                .selectProcessor(processor)
                .setProductQuantity(ITEM_QUANTITY)
                .addToCart()
                .shouldShowSuccessNotification()
                .shouldHaveCartQuantityInHeader(ITEM_QUANTITY)
                .openCart();

        assertAll(
                () -> assertEquals(PRODUCT_NAME, productPage.getProductName()),
                () -> assertEquals(ITEM_QUANTITY, cart.getQuantity()),
                () -> assertEquals(expectedUnit, cart.getUnitPrice()),
                () -> assertEquals(expectedSubtotal, cart.getSubtotal())
        );
    }
}
