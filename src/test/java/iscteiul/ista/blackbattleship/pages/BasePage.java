package iscteiul.ista.blackbattleship.pages;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.ClickOptions.usingJavaScript;
import static com.codeborne.selenide.Selenide.closeWebDriver;

/** Base dos Page Objects: URLs comuns e tratamento do banner de cookies. */
public abstract class BasePage {
    public static final String HOME_URL = "https://papergames.io/en/";
    public static final String BATTLESHIP_URL = HOME_URL + "battleship";

    /** Abre o URL e elimina o banner de consentimento, se existir. */
    protected void abrirUrl(String url) {
        try { open(url); }
        catch (org.openqa.selenium.TimeoutException e) {
            closeWebDriver();   // descarta o browser avariado
            open(url);          // tenta de novo com um browser novo
        } // às vezes o banner bloqueia a abertura da página
        fecharCookies();
    }

    /** Tenta recusar cookies e, em qualquer caso, remove o overlay que bloqueia cliques. */
    protected void fecharCookies() {
        try {
            $(".fc-cta-do-not-consent").shouldBe(visible, Duration.ofSeconds(8)).click(usingJavaScript());
        } catch (Throwable ignored) {
            // sem banner
        }
        executeJavaScript("var s=document.createElement('style');"
                + "s.textContent='.fc-consent-root{display:none!important}body{overflow:auto!important}';"
                + "document.head.appendChild(s);");
    }
}
