import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class em Selenide para a User Story 13.
 */
public class UserStory13Selenide {

    private static final String URL_INICIAL = "https://papergames.io/pt-br/";

    private final SelenideElement menuMeusTorneios = $(byXpath("//span[contains(.,'Meus torneios')]"));
    private final SelenideElement tituloMeusTorneios = $(".mb-0");
    private final SelenideElement mensagemSemTorneios = $(".lead");
    private final SelenideElement botaoCriarTorneio = $(".btn");
    private final SelenideElement tituloCriacaoTorneio = $("h1");

    /**
     * Abre a página inicial e remove overlays bloqueantes.
     */
    public void abrirPaginaInicial() {
        open(URL_INICIAL);
        executeJavaScript(
                "const btn = document.querySelector('.fc-cta-consent');" +
                        "if (btn) { btn.click(); }" +
                        "document.querySelectorAll('.fc-dialog-overlay, .fc-consent-root, .cdk-overlay-backdrop').forEach(el => el.remove());"
        );
    }

    /**
     * Clica em "Meus torneios".
     */
    public void clicarMeusTorneios() {
        menuMeusTorneios.shouldBe(visible).click();
    }

    /**
     * Verifica o cabeçalho "Meus torneios".
     */
    public void verificarCabecalhoMeusTorneios() {
        tituloMeusTorneios.shouldBe(visible).shouldHave(exactText("Meus torneios"));
    }

    /**
     * Verifica a mensagem quando não existem torneios.
     */
    public void verificarMensagemSemTorneios() {
        mensagemSemTorneios.shouldBe(visible)
                .shouldHave(exactText("Você ainda não tem nenhum torneio. Por que você não cria um?\nSaiba mais."));
    }

    /**
     * Clica no botão para criar torneio.
     */
    public void clicarCriarTorneio() {
        botaoCriarTorneio.shouldBe(visible).click();
    }

    /**
     * Verifica o título da página de criação do torneio.
     */
    public void verificarCabecalhoCriacaoTorneio() {
        tituloCriacaoTorneio.shouldBe(visible).shouldHave(exactText("Criação do torneio"));
    }
}