package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Classe Page Object correspondente ao cenário {@code UserStoryTest5} do
 * projeto {@code TestSuite_129865} na página do jogo Battleship em
 * {@code papergames.io}. Encapsula os localizadores e ações para consultar a
 * listagem completa através da ligação {@code See all}.
 */
public class UserStory5 {

    /**
     * URL da página principal do jogo Battleship.
     */
    public static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    private static final By LIGACAO_SEE_ALL_XPATH =
            By.xpath("//a[contains(.,'See all')]");
    private static final By LIGACAO_SEE_ALL_CSS =
            By.cssSelector(".text-end > .btn");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Constrói a instância da página-objeto com o {@link WebDriver} ativo.
     *
     * @param driver instância do WebDriver usada para controlar o navegador
     */
    public UserStory5(WebDriver driver) {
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
     * Clica na ligação {@code See all} para abrir a vista completa e aguarda a
     * alteração do URL.
     */
    public void clicarEmSeeAll() {
        WebElement ligacao = wait.until(
                ExpectedConditions.elementToBeClickable(LIGACAO_SEE_ALL_XPATH)
        );
        ligacao.click();
        wait.until(ExpectedConditions.not(ExpectedConditions.urlToBe(BATTLESHIP_URL)));
    }

    /**
     * Clica na ligação {@code See all} usando o seletor CSS registado no
     * cenário e aguarda a alteração do URL.
     */
    public void clicarEmSeeAllPorCss() {
        WebElement ligacao = wait.until(
                ExpectedConditions.elementToBeClickable(LIGACAO_SEE_ALL_CSS)
        );
        ligacao.click();
        wait.until(ExpectedConditions.not(ExpectedConditions.urlToBe(BATTLESHIP_URL)));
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