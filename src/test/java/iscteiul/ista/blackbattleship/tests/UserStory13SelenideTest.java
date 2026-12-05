package iscteiul.ista.blackbattleship.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.pages.UserStory13Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de teste JUnit 5 para a User Story 13 em Selenide.
 */
public class UserStory13SelenideTest {

    private UserStory13Selenide userStory13Page;

    /**
     * Configura timeout e dimensões do navegador antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(true));
        Configuration.timeout = 15000;
        Configuration.browserSize = "1710x1073";
        userStory13Page = new UserStory13Selenide();
    }

    /**
     * Fecha o navegador gerido pelo Selenide após cada teste.
     */
    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    /**
     * Executa o fluxo da User Story 13 em Selenide.
     */
    @Test
    void testUserStory13() {
        userStory13Page.abrirPaginaInicial();
        userStory13Page.clicarMeusTorneios();
        userStory13Page.verificarCabecalhoMeusTorneios();
        userStory13Page.verificarMensagemSemTorneios();
        userStory13Page.clicarCriarTorneio();
        userStory13Page.verificarCabecalhoCriacaoTorneio();
    }
}