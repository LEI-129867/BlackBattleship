package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Classe Page Object correspondente ao cenário {@code UserStoryTest3} do
 * projeto {@code TestSuite_129865} na página do jogo Battleship em
 * {@code papergames.io}. Encapsula os localizadores e interações relacionadas
 * com a navegação para jogos semelhantes.
 */
public class UserStory3 {

    /**
     * URL da página principal do jogo Battleship.
     */
    public static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    private static final By LIGACAO_CONNECT4_CSS =
            By.cssSelector("p:nth-child(11) > a:nth-child(1)");
    private static final By LIGACAO_CONNECT4_HREF =
            By.xpath("//a[contains(@href, 'https://papergames.io/en/connect4')]");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Constrói a instância da página-objeto com o {@link WebDriver} ativo.
     *
     * @param driver instância do WebDriver usada para controlar o navegador
     */
    public UserStory3(WebDriver driver) {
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
     * Executa o deslocamento vertical para o topo da janela através de
     * JavaScript.
     */
    public void deslocarParaTopo() {
        if (driver instanceof JavascriptExecutor js) {
            js.executeScript("window.scrollTo(0,0)");
        }
    }

    /**
     * Clica na ligação para o jogo {@code Connect 4} e aguarda que o URL da
     * página inclua {@code /connect4}.
     */
    public void clicarEmConnect4() {
        WebElement elemento = wait.until(
                ExpectedConditions.elementToBeClickable(LIGACAO_CONNECT4_HREF)
        );
        elemento.click();
        wait.until(ExpectedConditions.urlContains("/connect4"));
    }

    /**
     * Clica na ligação para o jogo {@code Connect 4} usando o seletor CSS
     * gravado no cenário e aguarda a navegação para {@code /connect4}.
     */
    public void clicarEmConnect4PorCss() {
        WebElement elemento = wait.until(
                ExpectedConditions.elementToBeClickable(LIGACAO_CONNECT4_CSS)
        );
        elemento.click();
        wait.until(ExpectedConditions.urlContains("/connect4"));
    }

    /**
     * Devolve o URL atual carregado no navegador.
     *
     * @return o URL atual da página
     */
    public String obterUrlAtual() {
        return driver.getCurrentUrl();
    }
}