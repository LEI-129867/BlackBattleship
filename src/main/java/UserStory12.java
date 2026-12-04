

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class responsável por encapsular os elementos e interações
 * referentes à User Story 12 (consulta da secção RANKA na página do jogo e
 * navegação para a página explicativa de pontuação).
 */
public class UserStory12 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String URL_INICIAL = "https://papergames.io/pt-br/";

    private final By jogoBatalhaNaval = By.cssSelector(".game-item:nth-child(1) .img-fluid");
    private final By textoSecaoRanka = By.cssSelector(".area-ranka > .c-gray-700");
    private final By linkSaibaMais = By.linkText("Saiba mais");
    private final By itemPontuacaoPrimeiroLugar = By.cssSelector("ul:nth-child(10) > li:nth-child(1)");

    /**
     * Construtor da classe Page Object UserStory12.
     *
     * @param driver instância ativa do {@link WebDriver}.
     */
    public UserStory12(WebDriver driver) {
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
     * Seleciona o jogo Batalha Naval na página inicial.
     */
    public void selecionarBatalhaNaval() {
        wait.until(ExpectedConditions.elementToBeClickable(jogoBatalhaNaval)).click();
    }

    /**
     * Obtém o texto informativo da secção RANKA na página do jogo.
     *
     * @return texto da secção RANKA.
     */
    public String obterTextoSecaoRanka() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(textoSecaoRanka)).getText().trim();
    }

    /**
     * Clica na ligação "Saiba mais" para abrir a página explicativa do RANKA.
     */
    public void clicarSaibaMais() {
        wait.until(ExpectedConditions.elementToBeClickable(linkSaibaMais)).click();
    }

    /**
     * Obtém o texto relativo à pontuação atribuída ao primeiro lugar na página RANKA.
     *
     * @return texto do primeiro item da lista de pontuação.
     */
    public String obterPontuacaoPrimeiroLugar() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(itemPontuacaoPrimeiroLugar)).getText().trim();
    }
}