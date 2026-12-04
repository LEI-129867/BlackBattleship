package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Classe Page Object para o cenário {@code UserStoryTest4} / {@code US04}
 * na página do jogo Battleship em {@code papergames.io}. Encapsula a criação
 * de partida com um amigo, a cópia da ligação de convite e a entrada de um
 * segundo jogador noutra instância do {@link WebDriver}.
 */
public class UserStory4 {

    /**
     * URL da página principal do jogo Battleship.
     */
    public static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    private static final By OPCAO_JOGAR_COM_AMIGO =
            By.cssSelector(".w-100:nth-child(1) > .btn-lg .flex-grow-1");
    private static final By BOTAO_COPIAR_LINK =
            By.cssSelector(".fa-copy > path");
    private static final By CAMPO_LIGACAO_CONVITE =
            By.xpath("//input[contains(@value,'papergames.io')]");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Inicializa a página-objeto com a instância do {@link WebDriver} do
     * primeiro jogador.
     *
     * @param driver instância do WebDriver do jogador que cria a partida
     */
    public UserStory4(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página do Battleship e aguarda que o corpo da página esteja
     * visível.
     */
    public void abrirPaginaBattleship() {
        driver.get(BATTLESHIP_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
    }

    /**
     * Clica na opção para jogar com um amigo e aguarda que a ligação de
     * convite fique disponível.
     */
    public void clicarJogarComAmigo() {
        WebElement botao = wait.until(
                ExpectedConditions.elementToBeClickable(OPCAO_JOGAR_COM_AMIGO)
        );
        botao.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(BOTAO_COPIAR_LINK));
    }

    /**
     * Clica no controlo para copiar a ligação de jogo.
     */
    public void copiarLinkDeJogo() {
        WebElement copiar = wait.until(
                ExpectedConditions.elementToBeClickable(BOTAO_COPIAR_LINK)
        );
        copiar.click();
    }

    /**
     * Obtém a ligação única gerada para convidar outro jogador.
     *
     * @return o URL de convite da partida
     */
    public String obterLigacaoConvite() {
        WebElement campoLink = wait.until(
                ExpectedConditions.visibilityOfElementLocated(CAMPO_LIGACAO_CONVITE)
        );
        String valor = campoLink.getAttribute("value");
        if (valor != null && !valor.isBlank()) {
            return valor.trim();
        }
        return driver.getCurrentUrl();
    }

    /**
     * Abre a ligação de convite num segundo {@link WebDriver} para simular a
     * entrada do segundo jogador sem criação de conta.
     *
     * @param segundoDriver instância de WebDriver do segundo jogador
     * @param ligacaoConvite ligação única da partida
     */
    public void entrarComoSegundoJogador(WebDriver segundoDriver, String ligacaoConvite) {
        segundoDriver.get(ligacaoConvite);
        new WebDriverWait(segundoDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
    }

    /**
     * Devolve o texto visível da página do {@link WebDriver} indicado para
     * validar o estado da partida e a indicação de vez.
     *
     * @param driverAlvo instância de WebDriver a consultar
     * @return texto visível no corpo da página
     */
    public String obterTextoEstadoPartida(WebDriver driverAlvo) {
        return new WebDriverWait(driverAlvo, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")))
                .getText();
    }
}