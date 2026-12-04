package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object Class do cenário <b>UserStoryTest20 — Consultar as perguntas frequentes</b>.
 *
 * <p><i>Como</i> visitante, <i>quero</i> consultar as perguntas frequentes, <i>para</i>
 * esclarecer dúvidas sem contactar ninguém.</p>
 *
 * <p>Na página, a secção "Frequently asked questions" é um cabeçalho {@code h2} seguido
 * de pares pergunta ({@code h3}) / resposta ({@code p}). As respostas estão sempre
 * visíveis: não há acordeão para abrir.</p>
 */
public class UserStory20 extends PaginaBatalhaNaval {

    /** Cabeçalho da secção de perguntas frequentes. */
    private static final By CABECALHO_PERGUNTAS =
            By.xpath("//h2[normalize-space()='Frequently asked questions']");

    /** Perguntas da secção (cabeçalhos {@code h3} a seguir ao cabeçalho da secção). */
    private static final By PERGUNTAS =
            By.xpath("//h2[normalize-space()='Frequently asked questions']/following-sibling::h3");

    /**
     * Cria o Page Object.
     *
     * @param driver driver do Selenium WebDriver já criado
     */
    public UserStory20(WebDriver driver) {
        super(driver);
    }

    /**
     * Indica se a página tem a secção "Frequently asked questions".
     *
     * @return {@code true} se a secção existe
     */
    public boolean temSecaoPerguntasFrequentes() {
        return !driver.findElements(CABECALHO_PERGUNTAS).isEmpty();
    }

    /**
     * Devolve o texto das perguntas da secção, pela ordem em que aparecem.
     *
     * @return lista de perguntas
     */
    public List<String> perguntas() {
        return driver.findElements(PERGUNTAS).stream()
                .map(WebElement::getText)
                .map(String::trim)
                .toList();
    }

    /**
     * Seleciona (clica) uma pergunta.
     *
     * @param pergunta texto exato da pergunta
     */
    public void selecionarPergunta(String pergunta) {
        deslocarEClicar(localizadorPergunta(pergunta));
    }

    /**
     * Indica se a resposta a uma pergunta está visível e tem texto.
     *
     * @param pergunta texto exato da pergunta
     * @return {@code true} se a resposta está visível e não está vazia
     */
    public boolean respostaEstaVisivel(String pergunta) {
        List<WebElement> respostas = driver.findElements(
                By.xpath(xpathPergunta(pergunta) + "/following-sibling::*[1][self::p]"));
        return !respostas.isEmpty()
                && respostas.get(0).isDisplayed()
                && !respostas.get(0).getText().isBlank();
    }

    private static By localizadorPergunta(String pergunta) {
        return By.xpath(xpathPergunta(pergunta));
    }

    private static String xpathPergunta(String pergunta) {
        return "//h2[normalize-space()='Frequently asked questions']/following-sibling::h3[normalize-space()="
                + literalXPath(pergunta) + "]";
    }
}
