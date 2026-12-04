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
 * Classe de teste JUnit 5, em Selenide, do cenário <b>UserStoryTest22 — Integrar o jogo num
 * site</b>.
 *
 * <p>Testes de aceitação (caixa-preta) aos critérios da US22 do product backlog, usando os
 * métodos do Page Object {@link UserStory22Selenide}.</p>
 */
@Epic("Test suite 129888 — Selenide")
@Feature("US22 — Integrar o jogo num site")
@DisplayName("US22 (Selenide) — Integrar o jogo num site")
class UserStory22SelenideTest {

    private UserStory22Selenide pagina;

    /**
     * Configura o Selenide e abre a página da Batalha Naval.
     */
    @BeforeEach
    void setUp() {
        ConfiguracaoSelenide.aplicar();
        pagina = new UserStory22Selenide();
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
     * Critério 1: a ligação "Integrate this game" leva à página de integração
     * ("Games as a Service").
     */
    @Test
    @DisplayName("A ligação \"Integrate this game\" leva à página de integração")
    void ligacaoIntegrarJogoLevaAPaginaDeIntegracao() {
        pagina.verificarLigacaoIntegrarJogo();

        pagina.abrirIntegrarJogo();

        assertEquals("/en/pricing/games-as-a-service", pagina.caminhoAtual());
        assertEquals("Games as a Service Pricing", pagina.tituloAtual());
    }

    /**
     * Critério 2: "Developers" no menu "Resources" abre o portal de programadores num
     * separador novo.
     */
    @Test
    @DisplayName("\"Developers\" no menu \"Resources\" abre developers.papergames.io")
    void developersAbrePortalDeProgramadores() {
        pagina.abrirDevelopersNoMenuResources();

        assertEquals("developers.papergames.io", pagina.dominioAtual());
    }
}
