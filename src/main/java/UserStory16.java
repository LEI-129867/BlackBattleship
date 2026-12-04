
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class responsável por encapsular os elementos e interações
 * referentes à User Story 16 (verificação da secção de redes sociais no rodapé
 * e da hiperligação do Discord para {@code discord.gg}).
 */
public class UserStory16 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String URL_INICIAL = "https://papergames.io/pt-br/";

    private final By tituloSecaoRedesSociais = By.cssSelector(".col-md-6:nth-child(2) > .h6");
    private final By linkDiscord = By.cssSelector("footer a[href*=\"discord.gg\"]");
    private final By linkX = By.linkText("𝕏");
    private final By linkFacebook = By.linkText("Facebook");
    private final By linkYouTube = By.linkText("YouTube");
    private final By linkInstagram = By.linkText("Instagram");

    /**
     * Construtor da classe Page Object UserStory16.
     *
     * @param driver instância ativa do {@link WebDriver}.
     */
    public UserStory16(WebDriver driver) {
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
     * Obtém o título da secção de redes sociais no rodapé.
     *
     * @return texto da secção (ex.: "SIGA-NOS").
     */
    public String obterTituloSecaoRedesSociais() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(tituloSecaoRedesSociais)).getText().trim();
    }

    /**
     * Verifica se a ligação para o Discord com domínio {@code discord.gg} está presente no rodapé.
     *
     * @return {@code true} se o elemento estiver presente.
     */
    public boolean isLinkDiscordValidoPresente() {
        return !driver.findElements(linkDiscord).isEmpty();
    }

    /**
     * Verifica se a ligação para a rede social X está presente no rodapé.
     *
     * @return {@code true} se o elemento estiver presente.
     */
    public boolean isLinkXPresente() {
        return !driver.findElements(linkX).isEmpty();
    }

    /**
     * Verifica se a ligação para o Facebook está presente no rodapé.
     *
     * @return {@code true} se o elemento estiver presente.
     */
    public boolean isLinkFacebookPresente() {
        return !driver.findElements(linkFacebook).isEmpty();
    }

    /**
     * Verifica se a ligação para o YouTube está presente no rodapé.
     *
     * @return {@code true} se o elemento estiver presente.
     */
    public boolean isLinkYouTubePresente() {
        return !driver.findElements(linkYouTube).isEmpty();
    }

    /**
     * Verifica se a ligação para o Instagram está presente no rodapé.
     *
     * @return {@code true} se o elemento estiver presente.
     */
    public boolean isLinkInstagramPresente() {
        return !driver.findElements(linkInstagram).isEmpty();
    }
}