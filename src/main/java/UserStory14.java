

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class responsável por encapsular os elementos e interações
 * referentes à User Story 14 (verificação das secções e subsecções de
 * estratégias e táticas na página da Batalha Naval).
 */
public class UserStory14 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String URL_INICIAL = "https://papergames.io/pt-br/";

    private final By jogoBatalhaNaval = By.cssSelector(".game-item:nth-child(1) .img-fluid");
    private final By tituloEstrategias = By.cssSelector("h2:nth-child(14)");
    private final By subtituloAumentarChances = By.cssSelector("h3:nth-child(16)");
    private final By subtituloMirandoPrecisao = By.cssSelector("h3:nth-child(18)");

    /**
     * Construtor da classe Page Object UserStory14.
     *
     * @param driver instância ativa do {@link WebDriver}.
     */
    public UserStory14(WebDriver driver) {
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
     * Obtém o texto da secção principal de estratégias e táticas.
     *
     * @return texto do cabeçalho {@code h2}.
     */
    public String obterTituloEstrategias() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(tituloEstrategias)).getText().trim();
    }

    /**
     * Obtém o texto da primeira subsecção sobre aumentar as chances de acertar ao iniciar o jogo.
     *
     * @return texto do cabeçalho {@code h3}.
     */
    public String obterSubtituloAumentarChances() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(subtituloAumentarChances)).getText().trim();
    }

    /**
     * Obtém o texto da subsecção sobre mirar com precisão.
     *
     * @return texto do cabeçalho {@code h3}.
     */
    public String obterSubtituloMirandoPrecisao() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(subtituloMirandoPrecisao)).getText().trim();
    }
}