package iscteiul.ista.blackbattleship.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.pages.UserStory9Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de teste JUnit 5 para a User Story 9 em Selenide.
 */
public class UserStory9SelenideTest {

    private UserStory9Selenide userStory9Page;

    /**
     * Configura timeout e dimensões do navegador antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(true));
        Configuration.timeout = 15000;
        Configuration.browserSize = "1710x1073";
        userStory9Page = new UserStory9Selenide();
    }

    /**
     * Fecha o navegador gerido pelo Selenide após cada teste.
     */
    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    /**
     * Executa o fluxo da User Story 9 em Selenide.
     */
    @Test
    void testUserStory9() {
        userStory9Page.abrirPaginaBatalhaNaval();
        userStory9Page.clicarJogarContraRobo();
        boolean celulaSelecionada = userStory9Page.selecionarCelulaGrelha();
        userStory9Page.dispararTiroSeAlvoVisivel();
        userStory9Page.verificarGrelhaPresente();

        assertTrue(celulaSelecionada,
                "A célula da grelha deve estar visível e disponível para interação.");
    }
}