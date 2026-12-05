package iscteiul.ista.blackbattleship.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.pages.UserStory15Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de teste JUnit 5 para validar a User Story 15 em Selenide
 * utilizando o padrão Page Object Model ({@link UserStory15Selenide}).
 */
public class UserStory15SelenideTest {

    private UserStory15Selenide userStory15Page;

    /**
     * Configura as dimensões da janela no Selenide e instancia o Page Object antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(true));
        Configuration.browserSize = "1710x1073";
        userStory15Page = new UserStory15Selenide();
    }

    /**
     * Encerra a sessão do navegador gerida pelo Selenide após cada teste.
     */
    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    /**
     * Valida a navegação para "Guias de jogo" e a apresentação do título "Game Guides".
     */
    @Test
    void testUserStory15() {
        userStory15Page.abrirPaginaInicial();
        userStory15Page.abrirGuiasDeJogo();
        userStory15Page.verificarTituloGameGuides();
    }
}