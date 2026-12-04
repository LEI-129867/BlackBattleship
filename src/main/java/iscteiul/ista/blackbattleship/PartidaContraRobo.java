package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object base da página da Batalha Naval do
 * <a href="https://papergames.io/en/battleship">papergames.io</a>
 * quando se joga uma partida contra o robô.
 *
 * <p>Reúne o que é comum aos cenários jogados contra o robô (US17, US18 e US19):
 * abrir a página, iniciar a partida e, se for pedido, escolher o nickname de convidado.
 * Os cenários concretos estendem esta classe e acrescentam as operações próprias.</p>
 *
 * <p>Corresponde aos passos 1 a 10 dos cenários UserStoryTest17 a UserStoryTest19
 * do ficheiro {@code TestSuite_129888.side}.</p>
 */
public class PartidaContraRobo {

    /** Endereço da página da Batalha Naval. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Botão "Play vs robot". */
    protected static final By BOTAO_JOGAR_CONTRA_ROBO = By.xpath("//button[contains(.,'Play vs robot')]");

    /** Campo de texto da janela "Who are you?", onde se escreve o nickname. */
    protected static final By CAMPO_NICKNAME = By.cssSelector("input[placeholder='Nickname']");

    /** Botão "Continue" da janela "Who are you?". */
    protected static final By BOTAO_CONTINUAR = By.xpath("//button[contains(.,'Continue')]");

    /** Grelha do adversário: só existe depois de a partida começar. */
    protected static final By GRELHA_ADVERSARIO = By.cssSelector(".opponent table.table-board");

    /** Número máximo de tentativas para iniciar a partida. */
    private static final int TENTATIVAS_INICIO = 3;

    /** Driver do Selenium WebDriver que controla o browser. */
    protected final WebDriver driver;

    /** Espera explícita usada nas operações desta página. */
    protected final WebDriverWait espera;

    /**
     * Cria o Page Object.
     *
     * @param driver driver do Selenium WebDriver já criado
     */
    public PartidaContraRobo(WebDriver driver) {
        this.driver = driver;
        this.espera = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Abre a página da Batalha Naval.
     */
    public void abrir() {
        driver.get(URL);
    }

    /**
     * Inicia uma partida contra o robô: clica em "Play vs robot" e, se aparecer a janela
     * "Who are you?", escreve o nickname e confirma.
     *
     * <p>Num browser novo o site pede sempre o nickname. Num browser que já jogou,
     * o nickname fica guardado em cookies e a janela não aparece.</p>
     *
     * <p>Quando se criam vários convidados seguidos, o site às vezes fica com o botão
     * "Play vs robot" a carregar para sempre. Nesse caso a página é recarregada e o clique
     * é repetido, até {@value #TENTATIVAS_INICIO} vezes.</p>
     *
     * @param nickname nickname de convidado a usar se o site o pedir
     * @throws TimeoutException se a partida não começar depois de todas as tentativas
     */
    public void iniciarPartida(String nickname) {
        for (int tentativa = 1; tentativa <= TENTATIVAS_INICIO; tentativa++) {
            if (tentativa > 1) {
                abrir();
            }
            espera.until(ExpectedConditions.elementToBeClickable(BOTAO_JOGAR_CONTRA_ROBO)).click();

            espera.until(ExpectedConditions.or(
                    ExpectedConditions.presenceOfElementLocated(CAMPO_NICKNAME),
                    ExpectedConditions.presenceOfElementLocated(GRELHA_ADVERSARIO)));

            if (!driver.findElements(CAMPO_NICKNAME).isEmpty()) {
                escolherNickname(nickname);
            }

            if (partidaComecou(Duration.ofSeconds(8))) {
                return;
            }
        }
        throw new TimeoutException("A partida contra o robô não começou depois de "
                + TENTATIVAS_INICIO + " tentativas");
    }

    /**
     * Escreve o nickname na janela "Who are you?" e confirma com "Continue".
     *
     * @param nickname nickname a escrever
     */
    private void escolherNickname(String nickname) {
        espera.until(ExpectedConditions.visibilityOfElementLocated(CAMPO_NICKNAME)).sendKeys(nickname);
        espera.until(ExpectedConditions.elementToBeClickable(BOTAO_CONTINUAR)).click();
    }

    /**
     * Indica se a partida começou, esperando no máximo o tempo indicado.
     *
     * @param tempoMaximo tempo máximo de espera
     * @return {@code true} se a grelha do adversário apareceu dentro do tempo
     */
    private boolean partidaComecou(Duration tempoMaximo) {
        try {
            new WebDriverWait(driver, tempoMaximo)
                    .until(ExpectedConditions.presenceOfElementLocated(GRELHA_ADVERSARIO));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
