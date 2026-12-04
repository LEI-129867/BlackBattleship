import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class responsável por encapsular os elementos e interações
 * referentes à User Story 11 (seleção do grande míssil no arsenal durante uma
 * partida de Batalha Naval).
 */
public class UserStory11 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String URL_BATALHA_NAVAL = "https://papergames.io/pt-br/batalha-naval";

    private final By botaoJogarRobo = By.cssSelector(".w-100:nth-child(2) > .btn > .front");
    private final By botaoGrandeMissil = By.cssSelector(".weapon-button:nth-child(3) > img");
    private final By grandeMissilSelecionado = By.cssSelector(".weapon-button:nth-child(3).is-selected");

    /**
     * Construtor da classe Page Object UserStory11.
     *
     * @param driver instância ativa do {@link WebDriver}.
     */
    public UserStory11(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Abre a página da Batalha Naval e define a dimensão da janela.
     */
    public void abrirPaginaBatalhaNaval() {
        driver.get(URL_BATALHA_NAVAL);
        driver.manage().window().setSize(new Dimension(1710, 1073));
    }

    /**
     * Inicia uma partida contra o robô para aceder ao arsenal de armas.
     */
    public void iniciarPartidaContraRobo() {
        wait.until(ExpectedConditions.elementToBeClickable(botaoJogarRobo)).click();
    }

    /**
     * Seleciona o grande míssil (terceira arma) no painel de armamento.
     */
    public void selecionarGrandeMissil() {
        wait.until(ExpectedConditions.elementToBeClickable(botaoGrandeMissil)).click();
    }

    /**
     * Verifica se o grande míssil se encontra assinalado como arma ativa ({@code .is-selected}).
     *
     * @return {@code true} se o elemento da arma selecionada estiver presente e visível.
     */
    public boolean isGrandeMissilSelecionado() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(grandeMissilSelecionado)).isDisplayed();
    }
}