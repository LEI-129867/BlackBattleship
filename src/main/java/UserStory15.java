

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

/**
 * Page Object Class responsável por encapsular os elementos e interações
 * referentes à User Story 15 (abertura da opção "Guias de jogo" e validação
 * do título da página de documentação).
 */
public class UserStory15 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String URL_INICIAL = "https://papergames.io/pt-br/";

    private final By linkGuiasDeJogo = By.linkText("Guias de jogo");
    private final By tituloGameGuides = By.cssSelector("h1");

    /**
     * Construtor da classe Page Object UserStory15.
     *
     * @param driver instância ativa do {@link WebDriver}.
     */
    public UserStory15(WebDriver driver) {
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
     * Clica na opção "Guias de jogo" e muda o foco para o novo separador/janela, caso seja aberto.
     */
    public void abrirGuiasDeJogo() {
        String janelaOriginal = driver.getWindowHandle();
        Set<String> janelasAntes = driver.getWindowHandles();

        wait.until(ExpectedConditions.elementToBeClickable(linkGuiasDeJogo)).click();

        if (driver.getWindowHandles().size() > janelasAntes.size()) {
            for (String handle : driver.getWindowHandles()) {
                if (!handle.equals(janelaOriginal)) {
                    driver.switchTo().window(handle);
                    break;
                }
            }
        }
    }

    /**
     * Obtém o título principal da página de guias de jogo.
     *
     * @return texto do cabeçalho {@code h1}.
     */
    public String obterTituloPaginaGuias() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(tituloGameGuides)).getText().trim();
    }
}