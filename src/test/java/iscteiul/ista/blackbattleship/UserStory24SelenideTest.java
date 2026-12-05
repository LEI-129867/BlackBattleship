package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Classe de teste JUnit 5, em Selenide, do cenário <b>UserStoryTest24 — Consultar o
 * changelog</b>.
 *
 * <p>Testes de aceitação (caixa-preta) aos critérios da US24 do product backlog, usando os
 * métodos do Page Object {@link UserStory24Selenide}.</p>
 */
@Epic("Test suite 129888 — Selenide")
@Feature("US24 — Consultar o changelog")
@DisplayName("US24 (Selenide) — Consultar o changelog")
class UserStory24SelenideTest {

    private UserStory24Selenide pagina;

    /**
     * Configura o Selenide e abre a página da Batalha Naval.
     */
    @BeforeEach
    void setUp() {
        ConfiguracaoSelenide.aplicar();
        pagina = new UserStory24Selenide();
        pagina.abrir();
    }

    /**
     * Fecha o browser gerido pelo Selenide.
     */
    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    /**
     * Critério 1: "Changelog" no menu "Resources" abre a página do changelog.
     */
    @Test
    @DisplayName("\"Changelog\" no menu abre a página do changelog")
    void changelogAbrePaginaDoChangelog() {
        pagina.abrirChangelogNoMenuResources();

        assertEquals("/en/changelog", pagina.caminhoAtual());
        assertEquals("Changelog - papergames.io", pagina.tituloAtual());
    }

    /**
     * Critério 2: cada entrada do changelog tem número de versão e data.
     */
    @Test
    @DisplayName("As entradas têm número de versão e data")
    void entradasTemVersaoEData() {
        pagina.abrirChangelogNoMenuResources();

        pagina.verificarEntradasComVersaoEData();
    }
}
