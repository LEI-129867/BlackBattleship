package iscteiul.ista.blackbattleship.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byLinkText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class em Selenide para a User Story 16.
 * Encapsula os localizadores e verificações das redes sociais no rodapé,
 * incluindo a ligação do Discord para {@code discord.gg}.
 */
public class UserStory16Selenide {

    private static final String URL_INICIAL = "https://papergames.io/pt-br/";

    private final SelenideElement tituloSigaNos = $(".col-md-6:nth-child(2) > .h6");
    private final SelenideElement linkDiscord = $("footer a[href*=\"discord.gg\"]");
    private final SelenideElement linkX = $(byLinkText("𝕏"));
    private final SelenideElement linkFacebook = $(byLinkText("Facebook"));
    private final SelenideElement linkYoutube = $(byLinkText("YouTube"));
    private final SelenideElement linkInstagram = $(byLinkText("Instagram"));

    /**
     * Abre a página inicial do PaperGames no navegador gerido pelo Selenide.
     */
    public void abrirPaginaInicial() {
        open(URL_INICIAL);
    }

    /**
     * Verifica se o título da secção de redes sociais no rodapé é "SIGA-NOS".
     */
    public void verificarSecaoSigaNos() {
        tituloSigaNos.shouldBe(visible).shouldHave(exactText("SIGA-NOS"));
    }

    /**
     * Verifica a presença da ligação do Discord apontando para {@code discord.gg}.
     */
    public void verificarLinkDiscord() {
        linkDiscord.should(exist);
    }

    /**
     * Verifica a presença das restantes ligações de redes sociais no rodapé.
     */
    public void verificarOutrasRedesSociais() {
        linkX.should(exist);
        linkFacebook.should(exist);
        linkYoutube.should(exist);
        linkInstagram.should(exist);
    }
}