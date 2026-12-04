

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class responsável por encapsular os elementos e interações
 * referentes à User Story 13 (navegação até à área "Meus torneios", verificação
 * do estado vazio e acesso à página de criação de torneio).
 */
public class UserStory13 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String URL_INICIAL = "https://papergames.io/pt-br/";

    private final By menuMeusTorneios = By.xpath("//span[contains(.,'Meus torneios')]");
    private final By cabecalhoMeusTorneios = By.cssSelector(".mb-0");
    private final By mensagemListaVazia = By.cssSelector(".lead");
    private final By botaoCriarTorneio = By.cssSelector(".btn");
    private final By cabecalhoCriacaoTorneio = By.cssSelector("h1");

    /**
     * Construtor da classe Page Object UserStory13.
     *
     * @param driver instância ativa do {@link WebDriver}.
     */
    public UserStory13(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Abre a página inicial do PaperGames e define a dimensão da janela.
     */
    public void abrirPaginaInicial() {
        driver.get(URL_INICIAL);
        driver.manage().window().setSize(new Dimension(1710, 1073));
    }

    /**
     * Clica na opção "Meus torneios" no menu lateral.
     */
    public void clicarMeusTorneios() {
        wait.until(ExpectedConditions.elementToBeClickable(menuMeusTorneios)).click();
    }

    /**
     * Obtém o título principal da página "Meus torneios".
     *
     * @return texto do cabeçalho.
     */
    public String obterCabecalhoMeusTorneios() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cabecalhoMeusTorneios)).getText().trim();
    }

    /**
     * Obtém a mensagem apresentada quando o utilizador ainda não possui torneios.
     *
     * @return texto da mensagem de lista vazia.
     */
    public String obterMensagemListaVazia() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mensagemListaVazia)).getText().trim();
    }

    /**
     * Clica no botão para criar um novo torneio.
     */
    public void clicarCriarTorneio() {
        wait.until(ExpectedConditions.elementToBeClickable(botaoCriarTorneio)).click();
    }

    /**
     * Obtém o título da página de criação de torneio.
     *
     * @return texto do elemento {@code h1}.
     */
    public String obterCabecalhoCriacaoTorneio() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cabecalhoCriacaoTorneio)).getText().trim();
    }
}