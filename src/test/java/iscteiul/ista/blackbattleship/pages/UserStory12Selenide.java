package iscteiul.ista.blackbattleship.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byLinkText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class em Selenide para a User Story 12.
 * Encapsula os localizadores e interações relacionadas com o sistema de classificação RANKA
 * e a consulta da pontuação do primeiro lugar.
 */
public class UserStory12Selenide {

    private static final String URL_INICIAL = "https://papergames.io/pt-br/";

    private final SelenideElement jogoBatalhaNaval = $(".game-item:nth-child(1) .img-fluid");
    private final SelenideElement textoSecaoRanka = $(".area-ranka > .c-gray-700");
    private final SelenideElement linkSaibaMais = $(byLinkText("Saiba mais"));
    private final SelenideElement itemPrimeiroLugar = $("ul:nth-child(10) > li:nth-child(1)");

    /**
     * Abre a página inicial do PaperGames no navegador gerido pelo Selenide.
     */
    public void abrirPaginaInicial() {
        open(URL_INICIAL);
    }

    /**
     * Aguarda que o cartão da Batalha Naval esteja visível e clica para o selecionar.
     */
    public void selecionarBatalhaNaval() {
        jogoBatalhaNaval.shouldBe(visible).click();
    }

    /**
     * Verifica se o texto apresentado na secção RANKA corresponde exatamente ao esperado.
     *
     * @param textoEsperado texto esperado na secção RANKA.
     */
    public void verificarTextoSecaoRanka(String textoEsperado) {
        textoSecaoRanka.shouldBe(visible).shouldHave(exactText(textoEsperado));
    }

    /**
     * Clica na ligação "Saiba mais" para abrir os detalhes da classificação RANKA.
     */
    public void clicarSaibaMais() {
        linkSaibaMais.shouldBe(visible).click();
    }

    /**
     * Verifica se o texto do primeiro lugar corresponde exatamente à pontuação esperada.
     *
     * @param pontuacaoEsperada texto esperado do primeiro lugar (ex.: {@code "1st: +1000"}).
     */
    public void verificarPontuacaoPrimeiroLugar(String pontuacaoEsperada) {
        itemPrimeiroLugar.shouldBe(visible).shouldHave(exactText(pontuacaoEsperada));
    }
}