import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class em Selenide para a User Story 9.
 * Encapsula os localizadores e interações da partida de Batalha Naval contra o robô
 * e a seleção de célula na grelha, seguindo o padrão Page Object Model.
 */
public class UserStory9Selenide {

    private static final String URL_BATALHA_NAVAL = "https://papergames.io/pt-br/batalha-naval";

    private final SelenideElement botaoConsentimentoCookies = $(".fc-cta-consent");
    private final SelenideElement botaoJogarRobo = $(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final SelenideElement celulaGrelha = $("svg.intersection");
    private final SelenideElement alvoCelula = $(".target");
    private final SelenideElement campoNickname = $(".input-xl");
    private final SelenideElement botaoConfirmarNickname = $(".p-3 > .btn");
    /**
     * Abre a página da Batalha Naval e tenta fechar avisos de consentimento.
     */
    public void abrirPaginaBatalhaNaval() {
        open(URL_BATALHA_NAVAL);
        aceitarCookiesSeVisivel();
        fecharOverlayConsentimentoSeExistir();
    }

    /**
     * Clica no botão de consentimento de cookies se ficar visível num curto intervalo.
     */
    public void aceitarCookiesSeVisivel() {
        if (botaoConsentimentoCookies.is(visible, Duration.ofSeconds(5))) {
            botaoConsentimentoCookies.click();
        }
    }

    /**
     * Remove overlays de consentimento que possam interceptar cliques.
     */
    public void fecharOverlayConsentimentoSeExistir() {
        executeJavaScript(
                "document.querySelectorAll('.fc-dialog-overlay, .fc-consent-root, .cdk-overlay-backdrop')" +
                        ".forEach(el => el.remove());"
        );
    }

    /**
     * Aguarda que o botão de jogar contra o robô esteja visível e clica para iniciar a partida.
     */
    public void clicarJogarContraRobo() {
        fecharOverlayConsentimentoSeExistir();
        botaoJogarRobo.shouldBe(visible).click();
    }

    /**
     * Preenche e confirma o nickname caso o campo exista.
     *
     * @param nickname nome de convidado a utilizar.
     */
    public void preencherEConfirmarNickname(String nickname) {
        if (campoNickname.exists()) {
            campoNickname.should(exist);
            executeJavaScript(
                    "const el = document.querySelector('.input-xl');" +
                            "if (el) { el.focus(); el.value = arguments[0]; el.dispatchEvent(new Event('input', { bubbles: true })); }",
                    nickname
            );
            botaoConfirmarNickname.shouldBe(visible).click();
        }
    }

    /**
     * Aguarda que a grelha do jogo esteja visível e seleciona a célula alvo.
     *
     * @return {@code true} se a célula da grelha estiver visível após a seleção.
     */
    public boolean selecionarCelulaGrelha() {
        celulaGrelha.shouldBe(visible).click();
        return celulaGrelha.is(visible);
    }

    /**
     * Efetua o disparo na célula caso o marcador de alvo exista na página.
     */
    public void dispararTiroSeAlvoVisivel() {
        if (alvoCelula.exists()) {
            alvoCelula.shouldBe(visible).click();
        }
    }

    /**
     * Confirma que a grelha continua presente no DOM da página.
     */
    public void verificarGrelhaPresente() {
        celulaGrelha.should(exist);
    }
}