package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory1Page;
import io.qameta.allure.Epic;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.title;

/** Testes da US01: abrir a página do jogo. */
@Epic("E1 Página do jogo e navegação")
@Story("US01 Abrir a página do jogo")
class UserStory1SelenideTest extends BaseTest {

    @Test
    @DisplayName("UserStoryTest1 - Abrir a página do jogo")
    void abrirPaginaDoJogo() {
        UserStory1Page p = page(UserStory1Page.class).abrir();
        webdriver().shouldHave(title("Battleships: Battleship Online, Free Online Battleship Game"));
        p.cabecalho().shouldHave(text("Battleship Online"));
        p.subtitulo().shouldBe(visible);
        p.jogarAmigo().shouldBe(visible);
        p.jogarRobot().shouldBe(visible);
        p.criarTorneio().shouldBe(visible);
        p.jogarAleatorio().shouldBe(visible);
    }
}
