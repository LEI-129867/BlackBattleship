import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class responsável por encapsular os elementos e interações
 * referentes à User Story 10 (registo de nickname de convidado e persistência
 * do mesmo numa segunda partida dentro da mesma sessão).
 */
public class UserStory10 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String URL_INICIAL = "https://papergames.io/pt-br/";

    private final By jogoBatalhaNaval = By.cssSelector(".game-item:nth-child(1) .img-fluid");
    private final By botaoConsentimentoCookies = By.cssSelector(".fc-cta-consent > .fc-button-label");
    private final By botaoIniciarPartida = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final By botaoIniciarSegundaPartida = By.cssSelector(".w-100:nth-child(2) > .btn > .front");
    private final By campoNickname = By.cssSelector(".input-xl");
    private final By botaoConfirmarNickname = By.cssSelector(".p-3 > .btn");
    private final By botaoDesistirOuAbortar = By.cssSelector(".btn");
    private final By botaoConfirmarSaida = By.cssSelector(".btn-danger");
    private final By labelNicknameJogador = By.cssSelector(".text-end > .text-truncate");

    /**
     * Construtor da classe Page Object UserStory10.
     *
     * @param driver instância ativa do {@link WebDriver}.
     */
    public UserStory10(WebDriver driver) {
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
     * Seleciona o jogo Batalha Naval na lista de jogos da página inicial.
     */
    public void selecionarBatalhaNaval() {
        wait.until(ExpectedConditions.elementToBeClickable(jogoBatalhaNaval)).click();
    }

    /**
     * Aceita o aviso de cookies caso o banner esteja visível no ecrã.
     */
    public void aceitarCookiesSePresente() {
        if (!driver.findElements(botaoConsentimentoCookies).isEmpty()) {
            driver.findElement(botaoConsentimentoCookies).click();
        }
    }

    /**
     * Clica para iniciar a primeira partida.
     */
    public void clicarIniciarPrimeiraPartida() {
        wait.until(ExpectedConditions.elementToBeClickable(botaoIniciarPartida)).click();
    }

    /**
     * Introduz o nickname de convidado no modal e confirma o registo, caso o modal seja apresentado.
     *
     * @param nickname nome de jogador convidado a utilizar.
     */
    public void preencherEConfirmarNickname(String nickname) {
        if (!driver.findElements(campoNickname).isEmpty()) {
            WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(campoNickname));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript(
                    "arguments[0].focus(); arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input', { bubbles: true }));",
                    input,
                    nickname
            );
            wait.until(ExpectedConditions.elementToBeClickable(botaoConfirmarNickname)).click();
        }
    }

    /**
     * Abandona a partida atual clicando no botão de desistir/abortar e confirmando no diálogo.
     */
    public void sairDaPartidaAtual() {
        wait.until(ExpectedConditions.elementToBeClickable(botaoDesistirOuAbortar)).click();
        wait.until(ExpectedConditions.elementToBeClickable(botaoConfirmarSaida)).click();
    }

    /**
     * Inicia uma segunda partida na mesma sessão sem novo pedido de nickname.
     */
    public void iniciarSegundaPartida() {
        wait.until(ExpectedConditions.elementToBeClickable(botaoIniciarSegundaPartida)).click();
    }

    /**
     * Obtém o nickname apresentado associado ao lado do jogador na partida.
     *
     * @return texto do nickname visível no ecrã.
     */
    public String obterNicknameExibido() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(labelNicknameJogador)).getText().trim();
    }
}