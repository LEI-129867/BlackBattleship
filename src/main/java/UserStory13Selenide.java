import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class em Selenide para a User Story 13.
 * Encapsula os localizadores e interações de navegação para "Meus torneios",
 * validação do estado sem torneios e abertura do formulário de criação de torneio.
 */
public class UserStory13Selenide {

    private static final String URL_INICIAL = "https://papergames.io/pt-br/";

    private final SelenideElement menuMeusTorneios = $(byXpath("//span[contains(.,'Meus torneios')]"));
    private final SelenideElement tituloMeusTorneios = $(".mb-0");
    private final SelenideElement mensagemSemTorneios = $(".lead");
    private final SelenideElement botaoCriarTorneio = $(".btn");
    private final SelenideElement tituloCriacaoTorneio = $("h1");

    /**
     * Abre a página inicial do PaperGames no navegador gerido pelo Selenide.
     */
    public void abrirPaginaInicial() {
        open(URL_INICIAL);
    }

    /**
     * Aguarda que a opção "Meus torneios" esteja visível e clica para navegar.
     */
    public void clicarMeusTorneios() {
        menuMeusTorneios.shouldBe(visible).click();
    }

    /**
     * Verifica se o cabeçalho "Meus torneios" corresponde exatamente ao texto esperado.
     */
    public void verificarCabecalhoMeusTorneios() {
        tituloMeusTorneios.shouldBe(visible).shouldHave(exactText("Meus torneios"));
    }

    /**
     * Verifica a mensagem apresentada quando o utilizador ainda não tem torneios.
     */
    public void verificarMensagemSemTorneios() {
        mensagemSemTorneios.shouldBe(visible)
                .shouldHave(exactText("Você ainda não tem nenhum torneio. Por que você não cria um?\nSaiba mais."));
    }

    /**
     * Clica no botão para iniciar a criação de um torneio.
     */
    public void clicarCriarTorneio() {
        botaoCriarTorneio.shouldBe(visible).click();
    }

    /**
     * Verifica se o título da página corresponde a "Criação do torneio".
     */
    public void verificarCabecalhoCriacaoTorneio() {
        tituloCriacaoTorneio.shouldBe(visible).shouldHave(exactText("Criação do torneio"));
    }
}