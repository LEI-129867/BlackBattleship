package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.BasePage;
import iscteiul.ista.blackbattleship.pages.UserStory2Page;
import io.qameta.allure.Epic;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.title;
import static com.codeborne.selenide.WebDriverConditions.url;


/** Testes da US02: navegar para o jogo a partir do menu. */
@Epic("E1 Página do jogo e navegação")
@Story("US02 Navegar para o jogo a partir do menu")
class UserStory2SelenideTest extends BaseTest {

    @Test
    @DisplayName("UserStoryTest2 - Menu: Battleship e Home")
    void navegarPeloMenu() {
        UserStory2Page p = page(UserStory2Page.class).abrirHome();
        p.irParaBattleship();
        webdriver().shouldHave(url(BasePage.BATTLESHIP_URL));
        p.irParaHome();
        webdriver().shouldHave(url(BasePage.HOME_URL));
        webdriver().shouldHave(title("2 Player Games, IO Games and Paper Games - papergames.io"));
    }
}
