package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.BasePage;
import iscteiul.ista.blackbattleship.pages.UserStory5Page;
import io.qameta.allure.Epic;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.matchText;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.url;

/** Testes da US05: ver a classificação diária. */
@Epic("E6 Classificações e torneios")
@Story("US05 Ver a classificação diária")
class UserStory5SelenideTest extends BaseTest {

    @Test
    @DisplayName("UserStoryTest5 - Classificação diária")
    void verClassificacaoDiaria() {
        UserStory5Page p = page(UserStory5Page.class).abrir();
        p.titulo().shouldHave(text("Daily leaderboard"));
        p.bloco().shouldHave(matchText("\\d{1,2}:\\d{2}:\\d{2}"));
        p.clicarVerTudo();
        webdriver().shouldNotHave(url(BasePage.BATTLESHIP_URL));
    }
}
