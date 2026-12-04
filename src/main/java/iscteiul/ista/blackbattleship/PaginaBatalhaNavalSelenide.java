package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;

import java.net.URI;
import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class base, em Selenide, da página da Batalha Naval do
 * <a href="https://papergames.io/en/battleship">papergames.io</a>, para os cenários que
 * consultam o conteúdo da página e navegam a partir dela (US20 a US24).
 *
 * <p>Versão Selenide de {@link PaginaBatalhaNaval}: abrir a página, esperar por um
 * cabeçalho, clicar numa ligação e saber em que endereço o browser está.</p>
 */
public class PaginaBatalhaNavalSelenide {

    /** Endereço da página da Batalha Naval. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Tempo máximo de espera das operações desta página. */
    protected static final Duration TIMEOUT_PADRAO = Duration.ofSeconds(15);

    /** Tempo que se espera pela janela de cookies ao abrir a página. */
    private static final Duration ESPERA_COOKIES = Duration.ofSeconds(5);

    /**
     * Abre a página da Batalha Naval e, se a janela de cookies aparecer, aceita-os.
     */
    public void abrir() {
        open(URL);
        ConsentimentoCookiesSelenide.esperarEAceitar(ESPERA_COOKIES);
    }

    /**
     * Devolve o caminho do endereço atual do browser (por exemplo {@code /en/changelog}).
     *
     * @return caminho do endereço atual
     */
    public String caminhoAtual() {
        return URI.create(WebDriverRunner.url()).getPath();
    }

    /**
     * Devolve o título do separador atual.
     *
     * @return título da página
     */
    public String tituloAtual() {
        return Selenide.title();
    }

    /**
     * Espera que a página mostre um cabeçalho principal ({@code h1}) com o texto indicado.
     *
     * <p>O site é uma aplicação de página única: ao clicar numa ligação o endereço muda sem
     * recarregar a página, por isso espera-se pelo conteúdo novo.</p>
     *
     * @param texto texto exato do cabeçalho
     */
    public void esperarPeloCabecalho(String texto) {
        $(byXpath("//h1[normalize-space()=" + literalXPath(texto) + "]")).should(exist, TIMEOUT_PADRAO);
    }

    /**
     * Ligação do menu lateral "Resources" (Changelog, Developers, …).
     *
     * <p>Há ligações com o mesmo texto no rodapé; este elemento só corresponde à do menu.</p>
     *
     * @param texto texto exato da ligação
     * @return elemento da ligação
     */
    protected static SelenideElement ligacaoNoMenuResources(String texto) {
        return $(byXpath("//caption[normalize-space()='Resources']/parent::*//a[normalize-space()="
                + literalXPath(texto) + "]"));
    }

    /**
     * Desloca a página até o elemento ficar visível e clica nele, como faria uma pessoa.
     *
     * <p>Antes de clicar, aceita os cookies se a janela de consentimento tiver aparecido.</p>
     *
     * @param elemento elemento a clicar
     */
    protected static void deslocarEClicar(SelenideElement elemento) {
        ConsentimentoCookiesSelenide.aceitarSeVisivel();
        elemento.should(exist, TIMEOUT_PADRAO)
                .scrollIntoView("{block: 'center'}")
                .shouldBe(visible)
                .shouldBe(enabled);
        ConsentimentoCookiesSelenide.clicar(elemento);
    }

    /**
     * Converte um texto num literal XPath, tratando aspas simples.
     *
     * @param texto texto a converter
     * @return literal XPath equivalente
     */
    protected static String literalXPath(String texto) {
        if (!texto.contains("'")) {
            return "'" + texto + "'";
        }
        return "concat('" + texto.replace("'", "', \"'\", '") + "')";
    }
}
