package iscteiul.ista.blackbattleship.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.pages.UserStory10Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de teste JUnit 5 para a User Story 10 em Selenide.
 */
public class UserStory10SelenideTest {

    private UserStory10Selenide userStory10Page;

    /**
     * Configura timeout e dimensões do navegador antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(true));
        Configuration.timeout = 15000;
        Configuration.browserSize = "1710x1073";
        userStory10Page = new UserStory10Selenide();
    }

    /**
     * Fecha o navegador gerido pelo Selenide após cada teste.
     */
    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    /**
     * Executa o fluxo da User Story 10 em Selenide.
     */
    @Test
    void testUserStory10() {
        userStory10Page.abrirPaginaInicial();
        userStory10Page.selecionarBatalhaNaval();
        userStory10Page.clicarIniciarPrimeiraPartida();
        userStory10Page.preencherEConfirmarNickname("Joana");
        userStory10Page.sairDaPartidaAtual();
        userStory10Page.iniciarSegundaPartida();
        userStory10Page.verificarNicknameExibido("Joana");
        userStory10Page.sairDaPartidaAtual();
    }
}