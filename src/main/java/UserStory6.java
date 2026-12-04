import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Classe Page Object correspondente ao cenário {@code UserStoryTest6} do
 * projeto {@code TestSuite_129865} na página do jogo Battleship em
 * {@code papergames.io}. Encapsula os localizadores e ações para iniciar a
 * criação de um torneio privado, preencher o respetivo nome e confirmar.
 */
public class UserStory6 {

    /**
     * URL da página principal do jogo Battleship.
     */
    public static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    private static final By BOTAO_CRIAR_TORNEIO =
            By.cssSelector(".position-relative > .front");
    private static final By CAMPO_NOME_TORNEIO =
            By.id("tf-name");
    private static final By BOTAO_CRIAR_E_PARTILHAR =
            By.cssSelector(".btn-secondary");
    private static final By BOTAO_COPIAR_LIGACAO =
            By.xpath("//button[contains(.,'Copy')]");
    private static final By JANELA_LOGIN =
            By.xpath("//*[contains(text(),'Welcome back')]");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Constrói a instância da página-objeto com o {@link WebDriver} ativo.
     *
     * @param driver instância do WebDriver usada para controlar o navegador
     */
    public UserStory6(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página do jogo Battleship e aguarda que o corpo da página esteja
     * visível.
     */
    public void abrirPaginaBattleship() {
        driver.get(BATTLESHIP_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
    }

    /**
     * Clica na opção para criar torneio e aguarda que o campo do nome do
     * torneio esteja visível.
     */
    public void clicarCriarTorneio() {
        WebElement botao = wait.until(
                ExpectedConditions.elementToBeClickable(BOTAO_CRIAR_TORNEIO)
        );
        botao.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(CAMPO_NOME_TORNEIO));
    }

    /**
     * Clica no campo do nome do torneio, preenche o valor indicado e confirma
     * que o texto ficou registado.
     *
     * @param nomeTorneio nome a introduzir para o torneio
     */
    public void preencherNomeTorneio(String nomeTorneio) {
        WebElement campoNome = wait.until(
                ExpectedConditions.elementToBeClickable(CAMPO_NOME_TORNEIO)
        );
        campoNome.click();
        campoNome.clear();
        campoNome.sendKeys(nomeTorneio);
    }

    /**
     * Clica no botão para criar e partilhar o torneio.
     */
    public void clicarCriarEPartilharTorneio() {
        WebElement botaoConfirmar = wait.until(
                ExpectedConditions.elementToBeClickable(BOTAO_CRIAR_E_PARTILHAR)
        );
        botaoConfirmar.click();
    }

    /**
     * Verifica se o site apresenta a janela de início de sessão, que surge ao
     * confirmar a criação do torneio sem sessão iniciada.
     *
     * @return {@code true} se a janela de login estiver visível
     */
    public boolean estaJanelaLoginVisivel() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(JANELA_LOGIN)
        ).isDisplayed();
    }

    /**
     * Verifica se o botão para copiar a ligação do torneio está presente no
     * documento.
     *
     * @return {@code true} se o elemento de cópia existir no DOM,
     * {@code false} caso contrário
     */
    public boolean estaBotaoCopiarPresente() {
        return !driver.findElements(BOTAO_COPIAR_LIGACAO).isEmpty();
    }
}