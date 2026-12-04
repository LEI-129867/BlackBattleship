package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class do cenário <b>UserStoryTest20 — Consultar as perguntas frequentes</b>.
 *
 * <p>Testes de aceitação (caixa-preta) aos critérios da US20 do product backlog,
 * usando os métodos do Page Object {@link UserStory20}.</p>
 */
@DisplayName("US20 — Consultar as perguntas frequentes")
class UserStory20Test {

    /** As 7 perguntas esperadas, pela ordem da página. */
    private static final List<String> PERGUNTAS_ESPERADAS = List.of(
            "How do you win at Battleship?",
            "How many ships are in Battleship?",
            "What is the best Battleship strategy?",
            "What weapons can I use in Battleship?",
            "Can I play Battleship against the computer?",
            "How big is the Battleship board?",
            "Is Battleship free on papergames.io?");

    private WebDriver driver;
    private UserStory20 pagina;

    /**
     * Abre o browser na página da Batalha Naval.
     */
    @BeforeEach
    void abrirPagina() {
        driver = Navegador.criar();
        pagina = new UserStory20(driver);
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
     * Critério 1: existe a secção "Frequently asked questions" com as 7 perguntas.
     */
    @Test
    @DisplayName("A secção tem as 7 perguntas frequentes")
    void secaoTemSetePerguntas() {
        assertTrue(pagina.temSecaoPerguntasFrequentes(), "Falta a secção \"Frequently asked questions\"");
        assertEquals(PERGUNTAS_ESPERADAS, pagina.perguntas());
    }

    /**
     * Critério 2: ao selecionar uma pergunta, a respetiva resposta fica visível.
     * Verifica-se para cada uma das 7 perguntas.
     */
    @Test
    @DisplayName("Ao selecionar uma pergunta, a resposta fica visível")
    void selecionarPerguntaMostraResposta() {
        assertAll(PERGUNTAS_ESPERADAS.stream().map(pergunta -> () -> {
            pagina.selecionarPergunta(pergunta);
            assertTrue(pagina.respostaEstaVisivel(pergunta), "Resposta não visível: " + pergunta);
        }));
    }
}
