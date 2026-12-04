

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class responsável por encapsular os elementos e interações
 * referentes à User Story 9 (iniciar partida de Batalha Naval contra o robô
 * e efetuar uma jogada na grelha).
 */
public class UserStory9 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String URL_BATALHA_NAVAL = "https://papergames.io/pt-br/batalha-naval";

    private final By botaoJogarRobo = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final By celulaGrelha = By.cssSelector("svg.intersection");
    private final By alvoCelula = By.cssSelector(".target");

    /**
     * Construtor da classe Page Object UserStory9.
     *
     * @param driver instância ativa do {@link WebDriver}.
     */
    public UserStory9(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Abre diretamente a página da Batalha Naval e define a dimensão da janela.
     */
    public void abrirPaginaBatalhaNaval() {
        driver.get(URL_BATALHA_NAVAL);
        driver.manage().window().setSize(new Dimension(1710, 1073));
    }

    /**
     * Clica no botão para iniciar uma partida contra o robô.
     */
    public void clicarJogarContraRobo() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(botaoJogarRobo));
        btn.click();
    }

    /**
     * Aguarda que a grelha do adversário carregue e seleciona a primeira célula disponível.
     *
     * @return {@code true} se a célula da grelha estiver visível e clicável.
     */
    public boolean selecionarCelulaGrelha() {
        WebElement celula = wait.until(ExpectedConditions.elementToBeClickable(celulaGrelha));
        celula.click();
        return celula.isDisplayed();
    }

    /**
     * Dispara um tiro na célula selecionada caso o marcador de alvo esteja presente.
     */
    public void dispararTiroSeAlvoVisivel() {
        if (!driver.findElements(alvoCelula).isEmpty()) {
            wait.until(ExpectedConditions.elementToBeClickable(alvoCelula)).click();
        }
    }
}