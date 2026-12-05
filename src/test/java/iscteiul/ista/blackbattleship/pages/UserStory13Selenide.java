package iscteiul.ista.blackbattleship.pages;

import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class em Selenide para a User Story 13.
 */
public class UserStory13Selenide {

    private static final String URL_INICIAL = "https://papergames.io/pt-br/";
    private static final Duration TIMEOUT_PADRAO = Duration.ofSeconds(15);

    private final SelenideElement botaoConsentimentoCookies = $(".fc-cta-consent");
    private final SelenideElement overlayCookies = $(".fc-dialog-overlay");
    private final SelenideElement campoNickname = $(".input-xl, input[placeholder*='Apelido'], input[aria-label*='Apelido']");
    private final SelenideElement botaoConfirmarNickname = $(".p-3 > .btn");

    private final SelenideElement menuMeusTorneios = $(byXpath("//*[self::span or self::a or self::button][contains(normalize-space(.), 'Meus torneios')]"));
    private final SelenideElement tituloMeusTorneios = $("h1, h2, h3, h4");
    private final SelenideElement avisoNaoAutenticado = $(byText("Você não está autenticado"));
    private final SelenideElement mensagemSemTorneios = $(".lead");
    private final SelenideElement botaoCriarTorneio = $(byText("Criar torneio"));
    private final SelenideElement tituloCriacaoTorneio = $("h1, h2");

    public void abrirPaginaInicial() {
        open(URL_INICIAL);
        aceitarCookiesSeVisivel();
    }

    public void aceitarCookiesSeVisivel() {
        if (botaoConsentimentoCookies.is(visible, Duration.ofSeconds(5))) {
            botaoConsentimentoCookies.shouldBe(enabled).click();
            overlayCookies.shouldNotBe(visible, TIMEOUT_PADRAO);
        }
    }

    public void preencherEConfirmarNicknameSeVisivel(String nickname) {
        if (campoNickname.is(visible, Duration.ofSeconds(4))) {
            campoNickname.shouldBe(enabled).setValue(nickname);

            if (botaoConfirmarNickname.is(visible, Duration.ofSeconds(3))) {
                botaoConfirmarNickname.shouldBe(enabled).click();
            } else if ($(byText("Continuar")).is(visible, Duration.ofSeconds(3))) {
                $(byText("Continuar")).shouldBe(enabled).click();
            }
        }
    }

    public void clicarMeusTorneios() {
        menuMeusTorneios.shouldBe(visible, TIMEOUT_PADRAO).shouldBe(enabled).click();
        preencherEConfirmarNicknameSeVisivel("Joana");
    }

    public boolean isAvisoNaoAutenticadoVisivel() {
        return avisoNaoAutenticado.is(visible, Duration.ofSeconds(5));
    }

    public void verificarCabecalhoMeusTorneios() {
        if (!isAvisoNaoAutenticadoVisivel()) {
            tituloMeusTorneios.shouldBe(visible, TIMEOUT_PADRAO).shouldHave(exactText("Meus torneios"));
        }
    }

    public void verificarMensagemSemTorneios() {
        if (!isAvisoNaoAutenticadoVisivel()) {
            mensagemSemTorneios.shouldBe(visible, TIMEOUT_PADRAO)
                    .shouldHave(exactText("Você ainda não tem nenhum torneio. Por que você não cria um?\nSaiba mais."));
        }
    }

    public void clicarCriarTorneio() {
        botaoCriarTorneio.shouldBe(visible, TIMEOUT_PADRAO).shouldBe(enabled).click();
    }

    public void verificarCabecalhoCriacaoTorneio() {
        tituloCriacaoTorneio.shouldBe(visible, TIMEOUT_PADRAO).shouldHave(exactText("Criação do torneio"));
    }
}