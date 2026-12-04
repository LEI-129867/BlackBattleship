package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Classe Page Object correspondente ao cenário {@code UserStoryTest2} do
 * projeto {@code TestSuite_129865} na aplicação web {@code papergames.io}.
 * Encapsula os localizadores e interações de navegação a partir da página inicial.
 */
public class UserStory2 {

    /**
     * URL inicial da aplicação {@code papergames.io}.
     */
    public static final String HOME_URL = "https://papergames.io/en/";

    private static final By OPCAO_BATTLESHIP_MENU =
            By.xpath("//span[contains(.,'Battleship')]");
    private static final By OPCAO_HOME_MENU =
            By.xpath("//span[contains(.,'Home')]");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Constrói a instância da página-objeto com o {@link WebDriver} ativo.
     *
     * @param driver instância do WebDriver usada para controlar o navegador
     */
    public UserStory2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página inicial do URL configurado e aguarda que o corpo da página
     * esteja visível.
     */
    public void abrirPaginaInicial() {
        driver.get(HOME_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
    }

    /**
     * Clica na opção {@code Battleship} do menu lateral e aguarda a alteração
     * do endereço para a página do jogo.
     */
    public void clicarBattleshipNoMenuLateral() {
        WebElement elemento = wait.until(
                ExpectedConditions.elementToBeClickable(OPCAO_BATTLESHIP_MENU)
        );
        elemento.click();
        wait.until(ExpectedConditions.urlContains("/battleship"));
    }

    /**
     * Clica na opção {@code Home} do menu lateral para regressar à página
     * inicial e aguarda o regresso ao URL base.
     */
    public void clicarHomeNoMenuLateral() {
        WebElement elemento = wait.until(
                ExpectedConditions.elementToBeClickable(OPCAO_HOME_MENU)
        );
        elemento.click();
        wait.until(ExpectedConditions.urlToBe(HOME_URL));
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
