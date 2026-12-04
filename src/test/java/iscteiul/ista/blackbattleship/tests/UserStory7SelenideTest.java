package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory7Page;
import io.qameta.allure.Epic;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.page;

/** Testes da US07: ler as regras do jogo. */
@Epic("E7 Ajuda e regras")
@Story("US07 Ler as regras do jogo")
class UserStory7SelenideTest extends BaseTest {

    @Test
    @DisplayName("UserStoryTest7 - Regras do jogo")
    void lerRegras() {
        UserStory7Page p = page(UserStory7Page.class).abrir();
        p.regras().should(exist).shouldHave(exactText("Rules of Battleship game online"));
        p.gifts().should(exist);
        p.weapons().should(exist);
    }
}
