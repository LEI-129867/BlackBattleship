package iscteiul.ista.blackbattleship.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.pages.UserStory11Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de teste JUnit 5 para a User Story 11 em Selenide.
 */
public class UserStory11SelenideTest {

    private UserStory11Selenide userStory11Page;

    @BeforeEach
    void setUp() {
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(true));
        Configuration.timeout = 15000;
        Configuration.browserSize = "1710x1073";
        userStory11Page = new UserStory11Selenide();
    }

    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    @Test
    void testUserStory11() {
        userStory11Page.abrirPaginaBatalhaNaval();
        userStory11Page.iniciarPartidaContraRobo();

        assertTrue(userStory11Page.isMissilSimplesDisponivel(),
                "O míssil simples deve estar disponível no início da partida.");

        assertTrue(userStory11Page.isGrandeMissilDisponivel(),
                "A arma deve estar disponível no início da partida.");

        userStory11Page.selecionarGrandeMissil();

        assertTrue(userStory11Page.isGrandeMissilSelecionado(),
                "A arma deve ficar assinalada com '.is-selected' após ser escolhida.");
    }
}