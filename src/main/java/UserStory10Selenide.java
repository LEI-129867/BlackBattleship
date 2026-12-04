import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class em Selenide para a User Story 10.
 * Encapsula os localizadores e interações de registo de nickname de convidado
 * e da respetiva persistência numa segunda partida dentro da mesma sessão.
 */
public class UserStory10Selenide {

    private static final String URL_INICIAL = "https://papergames.io/pt-br/";

    private final SelenideElement jogoBatalhaNaval = $(".game-item:nth-child(1) .img-fluid");
    private final SelenideElement botaoConsentimentoCookies = $(".fc-cta-consent > .fc-button-label");
    private final SelenideElement botaoIniciarPartida = $(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final SelenideElement botaoIniciarSegundaPartida = $(".w-100:nth-child(2) > .btn > .front");
    private final SelenideElement campoNickname = $(".input-xl");
    private final SelenideElement botaoConfirmarNickname = $(".p-3 > .btn");
    private final SelenideElement botaoDesistirOuAbortar = $(".btn");
    private final SelenideElement botaoConfirmarSaida = $(".btn-danger");
    private final SelenideElement labelNicknameJogador = $(".text-end > .text-truncate");

    /**
     * Abre a página inicial do PaperGames no navegador gerido pelo Selenide.
     */
    public void abrirPaginaInicial() {
        open(URL_INICIAL);
    }

    /**
     * Aguarda que o cartão do jogo Batalha Naval esteja visível e clica para o selecionar.
     */
    public void selecionarBatalhaNaval() {
        jogoBatalhaNaval.shouldBe(visible).click();
    }

    /**
     * Aceita o banner de consentimento de cookies caso o botão exista na página.
     */
    public void aceitarCookiesSePresente() {
        if (botaoConsentimentoCookies.exists()) {
            botaoConsentimentoCookies.shouldBe(visible).click();
        }
    }

    /**
     * Clica no botão para iniciar a primeira partida.
     */
    public void clicarIniciarPrimeiraPartida() {
        botaoIniciarPartida.shouldBe(visible).click();
    }

    /**
     * Preenche o nickname de convidado e confirma o registo caso o campo esteja presente.
     *
     * @param nickname nome de jogador convidado a utilizar.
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
     * Abandona a partida em curso e confirma a saída no diálogo apresentado.
     */
    public void sairDaPartidaAtual() {
        botaoDesistirOuAbortar.shouldBe(visible).click();
        botaoConfirmarSaida.shouldBe(visible).click();
    }

    /**
     * Inicia uma segunda partida na mesma sessão após sair da anterior.
     */
    public void iniciarSegundaPartida() {
        botaoIniciarSegundaPartida.shouldBe(visible).click();
    }

    /**
     * Verifica se o nickname indicado é exibido associado ao lado do jogador.
     *
     * @param nicknameEsperado nome que deve aparecer no elemento do jogador.
     */
    public void verificarNicknameExibido(String nicknameEsperado) {
        labelNicknameJogador.shouldBe(visible).shouldHave(text(nicknameEsperado));
    }
}