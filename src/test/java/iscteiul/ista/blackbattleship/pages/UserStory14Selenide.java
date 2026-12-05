package iscteiul.ista.blackbattleship.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class em Selenide para a User Story 14.
 * Encapsula os localizadores e verificações das secções de estratégias
 * e táticas na página da Batalha Naval.
 */
public class UserStory14Selenide {

    private static final String URL_INICIAL = "https://papergames.io/pt-br/";

    private final SelenideElement jogoBatalhaNaval = $(".game-item:nth-child(1) .img-fluid");
    private final SelenideElement tituloPrincipalEstrategias = $("h2:nth-child(14)");
    private final SelenideElement subtituloInicioJogo = $("h3:nth-child(16)");
    private final SelenideElement subtituloMiraPrecisao = $("h3:nth-child(18)");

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
     * Verifica se o título principal da secção de estratégias corresponde ao esperado.
     */
    public void verificarTituloPrincipalEstrategias() {
        tituloPrincipalEstrategias.shouldBe(visible)
                .shouldHave(exactText("Estratégias e táticas para vencer na Batalha Naval"));
    }

    /**
     * Verifica se a subsecção inicial de estratégias corresponde ao texto esperado.
     */
    public void verificarSubtituloInicioJogo() {
        subtituloInicioJogo.shouldBe(visible)
                .shouldHave(exactText("Para aumentar suas chances de acertar ao iniciar o jogo"));
    }

    /**
     * Verifica se a subsecção de mira corresponde ao texto esperado.
     */
    public void verificarSubtituloMiraPrecisao() {
        subtituloMiraPrecisao.shouldBe(visible)
                .shouldHave(exactText("Mirando com precisão"));
    }
}