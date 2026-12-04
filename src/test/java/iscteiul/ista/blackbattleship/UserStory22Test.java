package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class do cenário <b>UserStoryTest22 — Integrar o jogo num site</b>.
 *
 * <p>Testes de aceitação (caixa-preta) aos critérios da US22 do product backlog,
 * usando os métodos do Page Object {@link UserStory22}.</p>
 */
@DisplayName("US22 — Integrar o jogo num site")
class UserStory22Test {

    private WebDriver driver;
    private UserStory22 pagina;

    /**
     * Abre o browser na página da Batalha Naval.
     */
    @BeforeEach
    void abrirPagina() {
        driver = Navegador.criar();
        pagina = new UserStory22(driver);
        pagina.abrir();
    }

    /**
     * Fecha o browser (e todos os separadores).
     */
    @AfterEach
    void fecharBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Critério 1: existe a ligação "Integrate this game". Ao segui-la, abre a página de
     * integração "Games as a Service".
     */
    @Test
    @DisplayName("A ligação \"Integrate this game\" leva à página de integração")
    void ligacaoIntegrarJogoLevaAPaginaDeIntegracao() {
        assertTrue(pagina.temLigacaoIntegrarJogo(), "Falta a ligação \"Integrate this game\"");

        pagina.abrirIntegrarJogo();

        assertEquals("/en/pricing/games-as-a-service", pagina.caminhoAtual());
        assertEquals("Games as a Service Pricing", pagina.tituloAtual());
    }

    /**
     * Critério 2: escolher "Developers" no menu "Resources" abre {@code https://developers.papergames.io}.
     */
    @Test
    @DisplayName("\"Developers\" no menu \"Resources\" abre developers.papergames.io")
    void developersAbrePortalDeProgramadores() {
        pagina.abrirDevelopersNoMenuResources();

        assertEquals("developers.papergames.io", pagina.dominioAtual());
    }
}
