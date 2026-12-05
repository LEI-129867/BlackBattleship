package iscteiul.ista.blackbattleship.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.pages.UserStory14Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de teste JUnit 5 para validar a User Story 14 em Selenide
 * utilizando o padrão Page Object Model ({@link UserStory14Selenide}).
 */
public class UserStory14SelenideTest {

    private UserStory14Selenide userStory14Page;

    /**
     * Configura as dimensões da janela no Selenide e instancia o Page Object antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(true));
        Configuration.browserSize = "1710x1073";
        userStory14Page = new UserStory14Selenide();
    }

    /**
     * Encerra a sessão do navegador gerida pelo Selenide após cada teste.
     */
    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    /**
     * Valida os títulos e subtítulos da secção de estratégias e táticas na Batalha Naval.
     */
    @Test
    void testUserStory14() {
        userStory14Page.abrirPaginaInicial();
        userStory14Page.selecionarBatalhaNaval();
        userStory14Page.verificarTituloPrincipalEstrategias();
        userStory14Page.verificarSubtituloInicioJogo();
        userStory14Page.verificarSubtituloMiraPrecisao();
    }
}