package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory4Page;
import com.codeborne.selenide.SelenideConfig;
import com.codeborne.selenide.SelenideDriver;
import io.qameta.allure.Epic;
import io.qameta.allure.Story;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

import static com.codeborne.selenide.ClickOptions.usingJavaScript;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.refresh;
import java.time.Duration;

/** Testes da US04: convidar um amigo (duas sessões Selenide). */
@Epic("E2 Modos de jogo e acesso")
@Story("US04 Convidar um amigo por ligação")
class UserStory4SelenideTest extends BaseTest {
    private SelenideDriver jogador2;

    @AfterEach
    void fecharJogador2() {
        if (jogador2 != null) jogador2.close();
    }

    @Test
    @DisplayName("UserStoryTest4 - Convidar amigo por ligação")
    void convidarAmigo() {
        UserStory4Page p = page(UserStory4Page.class).abrir();
        p.clicarJogarComAmigo();
        p.introduzirNick("alexa");
        String ligacao = p.obterLigacao();
        assertTrue(ligacao != null && ligacao.startsWith("http"));

        // Jogador 2: abre a ligação, carrega em Jogar e indica o nick
        jogador2 = new SelenideDriver(new SelenideConfig().browser("chrome").pageLoadStrategy("eager"));
        jogador2.open(ligacao);
        recusarCookies(jogador2);
        jogador2.$("app-join-private-room").shouldBe(visible);
        jogador2.$("app-join-private-room button.btn-secondary")
                .shouldBe(visible).click(usingJavaScript());
        try {
            jogador2.$("input[placeholder*='ick' i], input[name*='ick' i], .modal input[type='text']")
                    .shouldBe(visible, Duration.ofSeconds(5)).setValue("bruno").pressEnter();
        } catch (Throwable ignored) {
            // não pediu nickname
        }
        jogador2.$("app-join-private-room").shouldNot(exist, Duration.ofSeconds(15));

        // Jogador 1: o ecrã de convite tem de desaparecer (com refresh, se necessário)
        try {
            $("app-invite-friend").shouldNot(exist, Duration.ofSeconds(10));
        } catch (Throwable e) {
            refresh();
            $("app-invite-friend").shouldNot(exist, Duration.ofSeconds(20));
        }
    }

    private void recusarCookies(SelenideDriver d) {
        try {
            d.$(".fc-cta-do-not-consent").shouldBe(visible, Duration.ofSeconds(8))
                    .click(usingJavaScript());
        } catch (Throwable ignored) {
            // sem banner
        }
        d.executeJavaScript("var s=document.createElement('style');"
                + "s.textContent='.fc-consent-root{display:none!important}body{overflow:auto!important}';"
                + "document.head.appendChild(s);");
    }
}

