package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory3Page;
import io.qameta.allure.Epic;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.url;

/** Testes da US03: ver jogos semelhantes. */
@Epic("E1 Página do jogo e navegação")
@Story("US03 Ver jogos semelhantes")
class UserStory3SelenideTest extends BaseTest {

    @Test
    @DisplayName("UserStoryTest3 - Jogos semelhantes")
    void verJogosSemelhantes() {
        UserStory3Page p = page(UserStory3Page.class).abrir();
        p.seccao().should(exist);
        p.connect4().should(exist);
        p.gomoku().should(exist);
        p.ticTacToe().should(exist);
        p.clicarConnect4();
        webdriver().shouldHave(url("https://papergames.io/en/connect4"));
    }
}
