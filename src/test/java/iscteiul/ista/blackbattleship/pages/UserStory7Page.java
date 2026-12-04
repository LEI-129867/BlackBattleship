package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Classe Page Object correspondente ao cenário {@code UserStoryTest7} do
 * projeto {@code TestSuite_129865} na página do jogo Battleship em
 * {@code papergames.io}. Encapsula os localizadores e métodos de consulta para
 * validar a secção de regras do jogo.
 */
public class UserStory7 {

    /**
     * URL da página principal do jogo Battleship.
     */
    public static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    /**
     * Título esperado para a secção de regras do jogo.
     */
    public static final String TITULO_REGRAS_ESPERADO = "Rules of Battleship game online";

    private static final By CABECALHO_REGRAS =
            By.xpath("//h2[contains(.,'Rules of Battleship game online')]");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Constrói a instância da página-objeto com o {@link WebDriver} ativo.
     *
     * @param driver instância do WebDriver usada para controlar o navegador
     */
    public UserStory7(WebDriver driver) {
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
     * Aguarda que o cabeçalho das regras esteja visível e devolve o respetivo
     * texto.
     *
     * @return texto visível do cabeçalho da secção de regras
     */
    public String obterTextoCabecalhoRegras() {
        WebElement cabecalho = wait.until(
                ExpectedConditions.visibilityOfElementLocated(CABECALHO_REGRAS)
        );
        return cabecalho.getText().trim();
    }

    /**
     * Verifica se o cabeçalho das regras está visível na página.
     *
     * @return {@code true} se o cabeçalho estiver visível, {@code false} caso
     * contrário
     */
    public boolean estaCabecalhoRegrasVisivel() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(CABECALHO_REGRAS)
        ).isDisplayed();
    }
}