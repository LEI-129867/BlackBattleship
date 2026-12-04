package iscteiul.ista.blackbattleship.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.ClickOptions.usingJavaScript;
import java.time.Duration;

/** Page Object da US04: convidar um amigo por ligação. */
public class UserStory4Page extends BasePage {
    @FindBy(css = ".w-100:nth-child(1) > .btn-lg .flex-grow-1") private SelenideElement jogarAmigo;
    @FindBy(css = ".fa-copy") private SelenideElement iconeCopiar;
    @FindBy(css = "app-copy-text .copy-text span") private SelenideElement campoLigacao;
    @FindBy(css = "input[placeholder*='ick' i], input[name*='ick' i], .modal input[type='text']") private SelenideElement campoNick;

    @Step("Abrir a página do Battleship")
    public UserStory4Page abrir() { abrirUrl(BATTLESHIP_URL); return this; }

    @Step("Clicar em Play with a friend")
    public void clicarJogarComAmigo() { jogarAmigo.shouldBe(visible).click(usingJavaScript()); }

    @Step("Introduzir nickname: {nick}")
    public void introduzirNick(String nick) {
        try {
            campoNick.shouldBe(visible, Duration.ofSeconds(5)).setValue(nick).pressEnter();
        } catch (Throwable ignored) {
            // não pediu nickname
        }
    }

    @Step("Obter a ligação de convite")
    public String obterLigacao() {
        return campoLigacao.shouldBe(visible, Duration.ofSeconds(20)).getText().trim();
    }

    public SelenideElement iconeCopiar() { return iconeCopiar; }
}
