package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object correspondente ao cenário {@code UserStoryTest1} do projeto
 * {@code TestSuite_129865} para a página do jogo Battleship Online em
 * {@code papergames.io}.
 */
public class UserStory1 {

    /**
     * URL base da página do jogo Battleship Online.
     */
    public static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Inicializa o Page Object com a instância ativa do {@link WebDriver}.
     *
     * @param driver instância do WebDriver utilizada para interagir com o browser
     */
    public UserStory1(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página principal do Battleship Online e aguarda que o título
     * do separador esteja disponível.
     */
    public void abrirPaginaBattleship() {
        driver.get(BATTLESHIP_URL);
        wait.until(d -> d.getTitle() != null && !d.getTitle().isBlank());
    }

    /**
     * Aguarda até que o título do separador corresponda ao valor esperado e
     * devolve o título atual da página.
     *
     * @param tituloEsperado título esperado do separador do browser
     * @return o título atual do separador após o carregamento
     */
    public String obterTituloSeparador(String tituloEsperado) {
        wait.until(ExpectedConditions.titleIs(tituloEsperado));
        return driver.getTitle();
    }
}