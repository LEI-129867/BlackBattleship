import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class em Selenide para a User Story 10.
 */
public class UserStory10Selenide {

    private static final String URL_INICIAL = "https://papergames.io/pt-br/";

    private final SelenideElement jogoBatalhaNaval = $(".game-item:nth-child(1) .img-fluid");
    private final SelenideElement botaoConsentimentoCookies = $(".fc-cta-consent > .fc-button-label");
    private final SelenideElement botaoIniciarPartida = $(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final SelenideElement botaoIniciarSegundaPartida = $(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final SelenideElement campoNickname = $(".input-xl");
    private final SelenideElement botaoConfirmarNickname = $(".p-3 > .btn");
    private final SelenideElement botaoDesistirOuAbortar = $(".btn");
    private final SelenideElement botaoConfirmarSaida = $(".btn-danger");
    private final SelenideElement labelNicknameJogador = $(".text-end > .text-truncate");

    /**
     * Abre a página inicial do PaperGames.
     */
    public void abrirPaginaInicial() {
        open(URL_INICIAL);
        aceitarCookiesSeVisivel();
        limparOverlaysBloqueantes();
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
     * Trata diálogos de consentimento e remove overlays que bloqueiem cliques.
     */
    public void limparOverlaysBloqueantes() {
        executeJavaScript(
                "const btn = document.querySelector('.fc-cta-consent');" +
                        "if (btn) { btn.click(); }" +
                        "document.querySelectorAll('.fc-dialog-overlay, .fc-consent-root, .cdk-overlay-backdrop').forEach(el => el.remove());"
        );
    }

    /**
     * Seleciona o jogo Batalha Naval.
     */
    public void selecionarBatalhaNaval() {
        limparOverlaysBloqueantes();
        jogoBatalhaNaval.shouldBe(visible).click();
    }
    /**
     * Clica para iniciar a primeira partida.
     */
    public void clicarIniciarPrimeiraPartida() {
        limparOverlaysBloqueantes();
        botaoIniciarPartida.shouldBe(visible).click();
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
     * Aceita cookies caso o botão esteja presente.
     */
    public void aceitarCookiesSePresente() {
        if (botaoConsentimentoCookies.exists()) {
            botaoConsentimentoCookies.shouldBe(visible).click();
        }
        limparOverlaysBloqueantes();
    }
    /**
     * Sai da partida atual e confirma no diálogo.
     */
    public void sairDaPartidaAtual() {

        botaoDesistirOuAbortar.shouldBe(visible).click();
        botaoConfirmarSaida.shouldBe(visible).click();
    }

    /**
     * Inicia uma segunda partida na mesma sessão.
     */
    public void iniciarSegundaPartida() {
        limparOverlaysBloqueantes();
        botaoIniciarSegundaPartida.shouldBe(visible).click();
    }

    /**
     * Verifica se o nickname é exibido para o jogador.
     *
     * @param nicknameEsperado nome esperado.
     */
    public void verificarNicknameExibido(String nicknameEsperado) {
        labelNicknameJogador.shouldBe(visible).shouldHave(text(nicknameEsperado));
    }
}