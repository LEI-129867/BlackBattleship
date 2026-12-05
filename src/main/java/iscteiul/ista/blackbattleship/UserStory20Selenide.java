package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import java.util.List;

import static com.codeborne.selenide.CollectionCondition.exactTexts;
import static com.codeborne.selenide.Condition.empty;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

/**
 * Page Object Class em Selenide do cenário <b>UserStoryTest20 — Consultar as perguntas
 * frequentes</b>.
 *
 * <p><i>Como</i> visitante, <i>quero</i> consultar as perguntas frequentes, <i>para</i>
 * esclarecer dúvidas sem contactar ninguém.</p>
 *
 * <p>Versão Selenide de {@link UserStory20}. Na página, a secção "Frequently asked questions"
 * é um cabeçalho {@code h2} seguido de pares pergunta ({@code h3}) / resposta ({@code p}).</p>
 */
public class UserStory20Selenide extends PaginaBatalhaNavalSelenide {

    /** XPath do cabeçalho da secção de perguntas frequentes. */
    private static final String XPATH_SECCAO = "//h2[normalize-space()='Frequently asked questions']";

    private final SelenideElement cabecalhoPerguntas = $(byXpath(XPATH_SECCAO));
    private final ElementsCollection perguntas = $$(byXpath(XPATH_SECCAO + "/following-sibling::h3"));

    /**
     * Verifica que a página tem a secção "Frequently asked questions".
     */
    public void verificarSecaoPerguntasFrequentes() {
        cabecalhoPerguntas.should(exist, TIMEOUT_PADRAO);
    }

    /**
     * Verifica que a secção tem exatamente estas perguntas, por esta ordem.
     *
     * @param esperadas perguntas esperadas
     */
    public void verificarPerguntas(List<String> esperadas) {
        perguntas.shouldHave(exactTexts(esperadas));
    }

    /**
     * Seleciona (clica) uma pergunta.
     *
     * @param pergunta texto exato da pergunta
     */
    public void selecionarPergunta(String pergunta) {
        deslocarEClicar(pergunta(pergunta));
    }

    /**
     * Verifica que a resposta a uma pergunta está visível e tem texto.
     *
     * @param pergunta texto exato da pergunta
     */
    public void verificarRespostaVisivel(String pergunta) {
        pergunta(pergunta).$(byXpath("following-sibling::*[1][self::p]"))
                .shouldBe(visible)
                .shouldNotBe(empty);
    }

    private static SelenideElement pergunta(String pergunta) {
        return $(byXpath(XPATH_SECCAO + "/following-sibling::h3[normalize-space()="
                + literalXPath(pergunta) + "]"));
    }
}
