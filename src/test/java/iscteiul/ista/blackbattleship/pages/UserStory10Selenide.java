package iscteiul.ista.blackbattleship.pages;

import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class em Selenide para a User Story 10.
 */
public class UserStory10Selenide {

    private static final String URL_INICIAL = "https://papergames.io/pt-br/";
    private static final Duration TIMEOUT_PADRAO = Duration.ofSeconds(10);

    private final SelenideElement jogoBatalhaNaval = $(".game-item:nth-child(1) .img-fluid");
    private final SelenideElement botaoConsentimentoCookies = $(".fc-cta-consent");
    private final SelenideElement botaoIniciarPartida = $(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final SelenideElement campoNickname = $(".input-xl");
    private final SelenideElement botaoConfirmarNickname = $(".p-3 > .btn");
    private final SelenideElement botaoDesistirOuAbortar = $("button.btn-outline-dark, button[aria-label*='Sair'], button[aria-label*='Desistir'], button[title*='Sair'], button[title*='Desistir']");
    private final SelenideElement botaoConfirmarSaida = $(".btn-danger");
    private final SelenideElement labelNicknameJogador = $("span[appprofileopener].text-truncate.cursor-pointer");

    /**
     * Abre a página inicial do PaperGames e trata o consentimento de cookies.
     */
    public void abrirPaginaInicial() {
        open(URL_INICIAL);
        aceitarCookiesSeVisivel();
    }

    /**
     * Clica no botão de consentimento de cookies se ficar visível.
     */
    public void aceitarCookiesSeVisivel() {
        if (botaoConsentimentoCookies.is(visible, TIMEOUT_PADRAO)) {
            botaoConsentimentoCookies.shouldBe(enabled).click();
            $(".fc-dialog-overlay").shouldNotBe(visible, TIMEOUT_PADRAO);
        }
    }

    /**
     * Mantido por compatibilidade com chamadas existentes no teste.
     */
    public void aceitarCookiesSePresente() {
        aceitarCookiesSeVisivel();
    }

    /**
     * Seleciona o jogo Batalha Naval.
     */
    public void selecionarBatalhaNaval() {
        jogoBatalhaNaval.shouldBe(visible, TIMEOUT_PADRAO).click();
    }

    /**
     * Clica para iniciar a primeira partida.
     */
    public void clicarIniciarPrimeiraPartida() {
        botaoIniciarPartida.shouldBe(visible, TIMEOUT_PADRAO).click();
    }

    /**
     * Preenche e confirma o nickname caso o campo fique visível.
     *
     * @param nickname nome de convidado a utilizar.
     */
    public void preencherEConfirmarNickname(String nickname) {
        if (campoNickname.is(visible, Duration.ofSeconds(5))) {
            campoNickname.shouldBe(visible, enabled).setValue(nickname);

            if (botaoConfirmarNickname.is(visible, Duration.ofSeconds(3))) {
                botaoConfirmarNickname.shouldBe(enabled).click();
            } else {
                $(byText("Continuar")).shouldBe(visible, enabled).click();
            }
        }
    }

    /**
     * Sai da partida atual e confirma no diálogo, se existir.
     */
    public void sairDaPartidaAtual() {
        if (botaoDesistirOuAbortar.is(visible, Duration.ofSeconds(5))) {
            botaoDesistirOuAbortar.shouldBe(enabled).click();
        }
        if (botaoConfirmarSaida.is(visible, Duration.ofSeconds(5))) {
            botaoConfirmarSaida.shouldBe(enabled).click();
        }
    }

    /**
     * Inicia uma segunda partida na mesma sessão e trata o modal de apelido se voltar a abrir.
     */
    public void iniciarSegundaPartida() {
        botaoIniciarPartida.shouldBe(visible, TIMEOUT_PADRAO).click();
        preencherEConfirmarNickname("Joana");
    }

    /**
     * Verifica se o nickname é exibido para o jogador dentro da partida.
     *
     * @param nicknameEsperado nome esperado.
     */
    public void verificarNicknameExibido(String nicknameEsperado) {
        labelNicknameJogador
                .shouldBe(visible, TIMEOUT_PADRAO)
                .shouldHave(text(nicknameEsperado));
    }
}