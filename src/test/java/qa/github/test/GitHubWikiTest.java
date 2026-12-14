package qa.github.test;

import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import qa.github.pages.MainPage;
import qa.webshop.TestBase;

import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.url;

public class GitHubWikiTest extends TestBase {

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Owner("Andrey")
    @Link(name = "TASK-120", url = "https://tms.by")
    @DisplayName("Проверка наличия примеров использования JUnit5")
    void softAssertionsWikiShouldMentionJUnit5Test() {
        open("https://github.com", MainPage.class)
                .clickSearch()
                .input("Selenide")
                .openSelenideRepository()
                .goToWikiTab()
                .goToPagesSoftAssertions()
                .checkText("Using JUnit5 extend test class")
                .checkUrl();
    }
}
