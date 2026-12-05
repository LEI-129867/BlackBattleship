package iscteiul.ista.blackbattleship.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.pages.UserStory12Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de teste JUnit 5 para validar a User Story 12 em Selenide
 * utilizando o padrão Page Object Model ({@link UserStory12Selenide}).
 */
public class UserStory12SelenideTest {

    private UserStory12Selenide userStory12Page;

    /**
     * Configura as dimensões da janela no Selenide e instancia o Page Object antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(true));
        Configuration.browserSize = "1710x1073";
        userStory12Page = new UserStory12Selenide();
    }

    /**
     * Encerra a sessão do navegador gerida pelo Selenide após cada teste.
     */
    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    /**
     * Valida a mensagem da secção RANKA e a pontuação do primeiro lugar na Batalha Naval.
     */
    @Test
    void testUserStory12() {
        userStory12Page.abrirPaginaInicial();
        userStory12Page.selecionarBatalhaNaval();
        userStory12Page.verificarTextoSecaoRanka("Classificação geral nos últimos 30 dias. Saiba mais");
        userStory12Page.clicarSaibaMais();
        userStory12Page.verificarPontuacaoPrimeiroLugar("1st: +1000");
    }
}
