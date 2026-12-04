package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import java.util.List;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class do cenário <b>UserStoryTest24 — Consultar o changelog</b>.
 *
 * <p>Testes de aceitação (caixa-preta) aos critérios da US24 do product backlog,
 * usando os métodos do Page Object {@link UserStory24}.</p>
 */
@DisplayName("US24 — Consultar o changelog")
class UserStory24Test {

    /** Formato de uma entrada: número de versão seguido da data, ex. "6.15.0 (2026-12-01)". */
    private static final Pattern VERSAO_E_DATA = Pattern.compile("\\d+\\.\\d+\\.\\d+ \\(\\d{4}-\\d{2}-\\d{2}\\)");

    private WebDriver driver;
    private UserStory24 pagina;

    /**
     * Abre o browser na página da Batalha Naval.
     */
    @BeforeEach
    void abrirPagina() {
        driver = Navegador.criar();
        pagina = new UserStory24(driver);
        pagina.abrir();
    }

    /**
     * Fecha o browser.
     */
    @AfterEach
    void fecharBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Critério 1 (primeira parte): escolher "Changelog" no menu abre {@code /en/changelog}.
     */
    @Test
    @DisplayName("\"Changelog\" no menu abre a página do changelog")
    void changelogAbrePaginaDoChangelog() {
        pagina.abrirChangelogNoMenuResources();

        assertEquals("/en/changelog", pagina.caminhoAtual());
        assertEquals("Changelog - papergames.io", pagina.tituloAtual());
    }

    /**
     * Critério 1 (segunda parte): as entradas do changelog estão identificadas por número
     * de versão e data.
     */
    @Test
    @DisplayName("As entradas têm número de versão e data")
    void entradasTemVersaoEData() {
        pagina.abrirChangelogNoMenuResources();

        List<String> entradas = pagina.entradas();

        assertFalse(entradas.isEmpty(), "O changelog não tem entradas");
        for (String entrada : entradas) {
            assertTrue(VERSAO_E_DATA.matcher(entrada).matches(), "Entrada fora do formato: " + entrada);
        }
    }
}
