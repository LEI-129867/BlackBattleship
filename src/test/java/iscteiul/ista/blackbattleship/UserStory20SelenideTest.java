package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

/**
 * Classe de teste JUnit 5, em Selenide, do cenário <b>UserStoryTest20 — Consultar as
 * perguntas frequentes</b>.
 *
 * <p>Testes de aceitação (caixa-preta) aos critérios da US20 do product backlog, usando os
 * métodos do Page Object {@link UserStory20Selenide}.</p>
 */
@Epic("Test suite 129888 — Selenide")
@Feature("US20 — Consultar as perguntas frequentes")
@DisplayName("US20 (Selenide) — Consultar as perguntas frequentes")
class UserStory20SelenideTest {

    /** Perguntas que a secção deve ter, pela ordem em que aparecem. */
    private static final List<String> PERGUNTAS_ESPERADAS = List.of(
            "How do you win at Battleship?",
            "How many ships are in Battleship?",
            "What is the best Battleship strategy?",
            "What weapons can I use in Battleship?",
            "Can I play Battleship against the computer?",
            "How big is the Battleship board?",
            "Is Battleship free on papergames.io?");

    private UserStory20Selenide pagina;

    /**
     * Configura o Selenide e abre a página da Batalha Naval.
     */
    @BeforeEach
    void setUp() {
        ConfiguracaoSelenide.aplicar();
        pagina = new UserStory20Selenide();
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
     * Critério 1: a página tem a secção "Frequently asked questions" com as 7 perguntas.
     */
    @Test
    @DisplayName("A secção tem as 7 perguntas frequentes")
    void secaoTemSetePerguntas() {
        pagina.verificarSecaoPerguntasFrequentes();
        pagina.verificarPerguntas(PERGUNTAS_ESPERADAS);
    }

    /**
     * Critério 2: ao selecionar cada pergunta, a resposta respetiva fica visível.
     */
    @Test
    @DisplayName("Ao selecionar uma pergunta, a resposta fica visível")
    void selecionarPerguntaMostraResposta() {
        for (String pergunta : PERGUNTAS_ESPERADAS) {
            pagina.selecionarPergunta(pergunta);
            pagina.verificarRespostaVisivel(pergunta);
        }
    }
}
