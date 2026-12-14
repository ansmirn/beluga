package qa.mentor.tests;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import qa.mentor.pages.BulgakovPage;
import qa.mentor.pages.LavaTopPage;
import qa.pages.yandex.SearchPage;
import qa.webshop.TestBase;

import static com.codeborne.selenide.Selenide.open;


public class CoursePriceTest extends TestBase {
    @BeforeAll
    static void setUp() {
        Configuration.timeout = 6000; // таймаут прогрузки элементов
    }

    @Test@Severity(SeverityLevel.NORMAL)
    @Owner("Andrey")
    @Link(name = "TASK-121", url = "https://tms.by")
    @DisplayName("Проверка цены курса ментора")
    void studyPriceShouldBe47000Test() {
        open("https://ya.ru/", SearchPage.class)
                .search("bulgakov qa")
                .clickSearch()
                .clickResults("ivanbulgakovqa.ru")
                .switchToWindow(1, BulgakovPage.class)
                .clickPrice()
                .clickWantToQa()
                .goPay()
                .switchToWindow(2, LavaTopPage.class)
                .openCurrencyDropdown()
                .selectRub()
                .checkSum("₽ 47 000.00");
    }

}
