package iscteiul.ista.blackbattleship.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.pages.UserStory16Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de teste JUnit 5 para validar a User Story 16 em Selenide
 * utilizando o padrão Page Object Model ({@link UserStory16Selenide}).
 */
public class UserStory16SelenideTest {

    private UserStory16Selenide userStory16Page;

    /**
     * Configura as dimensões da janela no Selenide e instancia o Page Object antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(true));
        Configuration.browserSize = "1710x1073";
        userStory16Page = new UserStory16Selenide();
    }

    /**
     * Encerra a sessão do navegador gerida pelo Selenide após cada teste.
     */
    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    /**
     * Valida a secção "SIGA-NOS" e os links das redes sociais no rodapé.
     */
    @Test
    void testUserStory16() {
        userStory16Page.abrirPaginaInicial();
        userStory16Page.verificarSecaoSigaNos();
        userStory16Page.verificarLinkDiscord();
        userStory16Page.verificarOutrasRedesSociais();
    }
}