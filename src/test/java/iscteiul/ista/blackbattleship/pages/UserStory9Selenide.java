package iscteiul.ista.blackbattleship.pages;

import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class em Selenide para a User Story 9.
 */
public class UserStory9Selenide {

    private static final String URL_BATALHA_NAVAL = "https://papergames.io/pt-br/batalha-naval";
    private static final Duration TIMEOUT_PADRAO = Duration.ofSeconds(15);

    private final SelenideElement botaoConsentimentoCookies = $(".fc-cta-consent");
    private final SelenideElement overlayCookies = $(".fc-dialog-overlay");
    private final SelenideElement botaoJogarRobo = $(byText("Jogar contra robô"));
    private final SelenideElement celulaGrelha = $("svg.intersection");
    private final SelenideElement alvoCelula = $(".target");
    private final SelenideElement campoNickname = $(".input-xl, input[placeholder*='Apelido'], input[aria-label*='Apelido']");
    private final SelenideElement botaoConfirmarNickname = $(".p-3 > .btn");

    public void abrirPaginaBatalhaNaval() {
        open(URL_BATALHA_NAVAL);
        aceitarCookiesSeVisivel();
    }

    public void aceitarCookiesSeVisivel() {
        if (botaoConsentimentoCookies.is(visible, Duration.ofSeconds(5))) {
            botaoConsentimentoCookies.shouldBe(enabled).click();
            overlayCookies.shouldNotBe(visible, TIMEOUT_PADRAO);
        }
    }

    public void fecharOverlayConsentimentoSeExistir() {
        aceitarCookiesSeVisivel();
    }

    public void clicarJogarContraRobo() {
        botaoJogarRobo.shouldBe(visible, TIMEOUT_PADRAO).shouldBe(enabled).click();

        if (campoNickname.is(visible, Duration.ofSeconds(4))) {
            preencherEConfirmarNickname("Joana");

            if (botaoJogarRobo.is(visible, Duration.ofSeconds(4))) {
                botaoJogarRobo.shouldBe(enabled).click();
            }
        }
    }

    public void preencherEConfirmarNickname(String nickname) {
        if (!campoNickname.is(visible, Duration.ofSeconds(3))) {
            return;
        }
        campoNickname.setValue(nickname);

        if (botaoConfirmarNickname.is(visible, Duration.ofSeconds(3))) {
            botaoConfirmarNickname.click();
        } else if ($(byText("Continuar")).is(visible, Duration.ofSeconds(3))) {
            $(byText("Continuar")).click();
        }
    }

    public boolean selecionarCelulaGrelha() {
        celulaGrelha.shouldBe(visible, TIMEOUT_PADRAO).click();
        return celulaGrelha.exists();
    }

    public void dispararTiroSeAlvoVisivel() {
        if (alvoCelula.is(visible, Duration.ofSeconds(3))) {
            alvoCelula.shouldBe(enabled).click();
        }
    }

    public void verificarGrelhaPresente() {
        celulaGrelha.should(exist, TIMEOUT_PADRAO);
    }
}