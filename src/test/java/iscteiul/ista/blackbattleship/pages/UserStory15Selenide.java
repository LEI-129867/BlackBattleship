package iscteiul.ista.blackbattleship.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;

import java.util.Set;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byLinkText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.switchTo;

/**
 * Page Object Class em Selenide para a User Story 15.
 * Encapsula os localizadores e interações de abertura da secção "Guias de jogo"
 * e validação do título "Game Guides".
 */
public class UserStory15Selenide {

    private static final String URL_INICIAL = "https://papergames.io/pt-br/";

    private final SelenideElement linkGuiasDeJogo = $(byLinkText("Guias de jogo"));
    private final SelenideElement tituloGameGuides = $("h1");

    /**
     * Abre a página inicial do PaperGames no navegador gerido pelo Selenide.
     */
    public void abrirPaginaInicial() {
        open(URL_INICIAL);
    }

    /**
     * Clica em "Guias de jogo" e muda o foco para o novo separador caso seja aberto.
     */
    public void abrirGuiasDeJogo() {
        String janelaOriginal = WebDriverRunner.getWebDriver().getWindowHandle();
        Set<String> janelasAntes = WebDriverRunner.getWebDriver().getWindowHandles();

        linkGuiasDeJogo.shouldBe(visible).click();

        Set<String> janelasDepois = WebDriverRunner.getWebDriver().getWindowHandles();
        if (janelasDepois.size() > janelasAntes.size()) {
            for (String handle : janelasDepois) {
                if (!handle.equals(janelaOriginal)) {
                    switchTo().window(handle);
                    break;
                }
            }
        }
    }

    /**
     * Verifica se o cabeçalho principal da página de guias corresponde a "Game Guides".
     */
    public void verificarTituloGameGuides() {
        tituloGameGuides.shouldBe(visible).shouldHave(exactText("Game Guides"));
    }
}