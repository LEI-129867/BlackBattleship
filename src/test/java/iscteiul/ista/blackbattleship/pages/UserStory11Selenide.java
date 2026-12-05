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
 * Page Object Class em Selenide para a User Story 11.
 */
public class UserStory11Selenide {

    private static final String URL_BATALHA_NAVAL = "https://papergames.io/pt-br/batalha-naval";
    private static final Duration TIMEOUT_PADRAO = Duration.ofSeconds(10);

    private final SelenideElement botaoConsentimentoCookies = $(".fc-cta-consent");
    private final SelenideElement overlayCookies = $(".fc-dialog-overlay");
    private final SelenideElement botaoJogarRobo = $(".w-100:nth-child(2) > .btn > .front, .w-100:nth-child(2) > .btn .flex-grow-1");
    private final SelenideElement campoNickname = $(".input-xl");
    private final SelenideElement botaoConfirmarNickname = $(".p-3 > .btn");

    // Seletores das armas baseados no HTML real
    private final SelenideElement botaoMissilSimples = $(".weapon-button:nth-child(1)");
    private final SelenideElement botaoGrandeMissil = $("button.weapon-button:has(img[alt='default'])");
    private final SelenideElement grandeMissilSelecionado = $("button.weapon-button.is-selected:has(img[alt='default'])");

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

    public void preencherEConfirmarNicknameSeVisivel(String nickname) {
        if (campoNickname.is(visible, Duration.ofSeconds(5))) {
            campoNickname.shouldBe(visible, enabled).setValue(nickname);

            if (botaoConfirmarNickname.is(visible, Duration.ofSeconds(3))) {
                botaoConfirmarNickname.shouldBe(enabled).click();
            } else {
                $(byText("Continuar")).shouldBe(visible, enabled).click();
            }
        }
    }

    public void iniciarPartidaContraRobo() {
        botaoJogarRobo.shouldBe(visible, TIMEOUT_PADRAO).click();
        preencherEConfirmarNicknameSeVisivel("Joana");
    }

    public boolean isMissilSimplesDisponivel() {
        return botaoMissilSimples.shouldBe(visible, TIMEOUT_PADRAO).is(enabled);
    }

    public boolean isGrandeMissilDisponivel() {
        return botaoGrandeMissil.shouldBe(visible, TIMEOUT_PADRAO).is(enabled);
    }

    public String obterQuantidadeGrandeMissil() {
        return botaoGrandeMissil.shouldBe(visible, TIMEOUT_PADRAO).$(".badge").getText().trim();
    }

    public void selecionarGrandeMissil() {
        botaoGrandeMissil.shouldBe(visible, TIMEOUT_PADRAO)
                .shouldBe(enabled, TIMEOUT_PADRAO)
                .click();
    }

    public boolean isGrandeMissilSelecionado() {
        grandeMissilSelecionado.should(exist, TIMEOUT_PADRAO);
        return grandeMissilSelecionado.exists();
    }
}