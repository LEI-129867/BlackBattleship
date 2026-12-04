package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.pagefactory.ByChained;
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

    /** Grelha do adversário quando é a minha vez (sem a classe {@code disable}). */
    protected static final By GRELHA_ADVERSARIO_NA_MINHA_VEZ = By.cssSelector("div.opponent:not(.disable)");

    /** Grelha do adversário quando é a vez do robô (com a classe {@code disable}). */
    protected static final By GRELHA_ADVERSARIO_NA_VEZ_DO_ROBO = By.cssSelector("div.opponent.disable");

    /** Casas da grelha do adversário que já foram atingidas (fogo ou água). */
    protected static final By CASAS_ATINGIDAS_ADVERSARIO = By.cssSelector(".opponent td [class*='hit']");

    /** Número máximo de tentativas para iniciar a partida. */
    private static final int TENTATIVAS_INICIO = 3;

    /** Número máximo de vezes que um tiro é repetido quando o jogo o ignora. */
    private static final int TENTATIVAS_TIRO = 10;

    /**
     * Resultado visível de uma casa da grelha do adversário.
     */
    public enum ResultadoTiro {
        /** O tiro acertou num navio: a casa mostra fogo. */
        FOGO,
        /**
         * O navio desta casa já foi afundado: a casa mostra uma caveira em vez de fogo.
         * Quando um navio é afundado, todas as casas dele passam a este estado.
         */
        AFUNDADO,
        /** O tiro falhou: a casa mostra um salpico de água. */
        AGUA,
        /** A casa ainda não foi atingida. */
        NENHUM
    }

    /**
     * Armas disponíveis no painel de armas, identificadas pelo texto alternativo da imagem.
     */
    public enum Arma {
        /** Míssil simples: atinge 1 casa, sem limite de utilizações. */
        MISSIL_SIMPLES("default"),
        /** Grande míssil: atinge 5 casas em cruz; começa-se com 2. */
        GRANDE_MISSIL("missile");

        private final String alt;

        Arma(String alt) {
            this.alt = alt;
        }

        /**
         * Localizador do botão desta arma no painel de armas.
         *
         * @return localizador XPath do botão
         */
        public By botao() {
            return By.xpath("//div[@id='player_weapons']//button[img[@alt='" + alt + "']]");
        }
    }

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
     * Abre a página da Batalha Naval e, se a janela de cookies aparecer, aceita-os.
     */
    public void abrir() {
        driver.get(URL);
        ConsentimentoCookies.esperarEAceitar(driver, Duration.ofSeconds(5));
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
            ConsentimentoCookies.clicar(driver,
                    espera.until(ExpectedConditions.elementToBeClickable(BOTAO_JOGAR_CONTRA_ROBO)));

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
     * Espera até ser a minha vez de jogar.
     *
     * <p>Logo a seguir a o robô jogar, o site já mostra que é a minha vez mas ignora os
     * cliques durante alguns segundos (sobretudo depois de o robô usar um grande míssil).
     * Por isso, depois de a vez mudar, espera-se mais 3 segundos e confirma-se de novo.</p>
     */
    public void esperarPelaMinhaVez() {
        WebDriverWait esperaLonga = new WebDriverWait(driver, Duration.ofSeconds(30));
        esperaLonga.until(ExpectedConditions.presenceOfElementLocated(GRELHA_ADVERSARIO_NA_MINHA_VEZ));
        pausa(Duration.ofSeconds(3));
        esperaLonga.until(ExpectedConditions.presenceOfElementLocated(GRELHA_ADVERSARIO_NA_MINHA_VEZ));
    }

    /**
     * Espera, no máximo o tempo indicado, que passe a ser a vez do robô.
     *
     * @param tempoMaximo tempo máximo de espera
     * @return {@code true} se a vez passou para o robô dentro do tempo
     */
    public boolean esperarPelaVezDoRobo(Duration tempoMaximo) {
        try {
            new WebDriverWait(driver, tempoMaximo, Duration.ofMillis(50))
                    .until(ExpectedConditions.presenceOfElementLocated(GRELHA_ADVERSARIO_NA_VEZ_DO_ROBO));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Escolhe uma arma no painel de armas e confirma que ficou selecionada.
     *
     * <p>Começa sempre por escolher o míssil simples, para partir de um estado conhecido.</p>
     *
     * @param arma arma a escolher
     */
    public void escolherArma(Arma arma) {
        ConsentimentoCookies.clicar(driver,
                espera.until(ExpectedConditions.elementToBeClickable(Arma.MISSIL_SIMPLES.botao())));
        if (arma != Arma.MISSIL_SIMPLES) {
            ConsentimentoCookies.clicar(driver,
                    espera.until(ExpectedConditions.elementToBeClickable(arma.botao())));
        }
        espera.until(ExpectedConditions.attributeContains(arma.botao(), "class", "is-selected"));
    }

    /**
     * Dispara com a arma indicada sobre uma casa da grelha do robô e espera pelo resultado.
     *
     * <p>Se o jogo ignorar o clique (ver {@link #esperarPelaMinhaVez()}), o tiro é repetido,
     * até {@value #TENTATIVAS_TIRO} vezes. Só se repete depois de esperar 6 segundos sem
     * resposta, para nunca se gastar uma arma duas vezes.</p>
     *
     * @param arma   arma a usar
     * @param linha  linha da casa, de 0 a 9
     * @param coluna coluna da casa, de 0 a 9
     * @return resultado mostrado na casa (fogo ou água)
     * @throws TimeoutException se o tiro nunca ficar registado
     */
    public ResultadoTiro disparar(Arma arma, int linha, int coluna) {
        for (int tentativa = 1; tentativa <= TENTATIVAS_TIRO; tentativa++) {
            esperarPelaMinhaVez();
            escolherArma(arma);
            clicarNaCasaDoAdversario(linha, coluna);
            ResultadoTiro resultado = esperarPeloResultado(linha, coluna, Duration.ofSeconds(6));
            if (resultado != ResultadoTiro.NENHUM) {
                return resultado;
            }
        }
        throw new TimeoutException("O tiro sobre a casa " + linha + "-" + coluna + " nunca ficou registado");
    }

    /**
     * Clica numa casa da grelha do robô, sem esperar pela vez nem pelo resultado.
     *
     * @param linha  linha da casa, de 0 a 9
     * @param coluna coluna da casa, de 0 a 9
     */
    public void clicarNaCasaDoAdversario(int linha, int coluna) {
        ConsentimentoCookies.clicar(driver, driver.findElement(casaDoAdversario(linha, coluna)));
    }

    /**
     * Devolve o que a casa da grelha do robô mostra neste momento.
     *
     * @param linha  linha da casa, de 0 a 9
     * @param coluna coluna da casa, de 0 a 9
     * @return {@link ResultadoTiro#FOGO}, {@link ResultadoTiro#AFUNDADO}, {@link ResultadoTiro#AGUA}
     * ou {@link ResultadoTiro#NENHUM}
     */
    public ResultadoTiro resultadoDaCasa(int linha, int coluna) {
        By casa = casaDoAdversario(linha, coluna);
        if (!driver.findElements(new ByChained(casa, By.cssSelector(".fire"))).isEmpty()) {
            return ResultadoTiro.FOGO;
        }
        if (!driver.findElements(new ByChained(casa, By.cssSelector(".skull"))).isEmpty()) {
            return ResultadoTiro.AFUNDADO;
        }
        if (!driver.findElements(new ByChained(casa, By.cssSelector(".no-hit"))).isEmpty()) {
            return ResultadoTiro.AGUA;
        }
        return ResultadoTiro.NENHUM;
    }

    /**
     * Conta as casas da grelha do robô que já foram atingidas (fogo ou água).
     *
     * @return número de casas atingidas
     */
    public int numeroDeCasasAtingidasNoAdversario() {
        return driver.findElements(CASAS_ATINGIDAS_ADVERSARIO).size();
    }

    /**
     * Espera, no máximo o tempo indicado, que a casa mostre o resultado de um tiro.
     *
     * @param linha       linha da casa, de 0 a 9
     * @param coluna      coluna da casa, de 0 a 9
     * @param tempoMaximo tempo máximo de espera
     * @return resultado mostrado, ou {@link ResultadoTiro#NENHUM} se não houve resposta
     */
    protected ResultadoTiro esperarPeloResultado(int linha, int coluna, Duration tempoMaximo) {
        try {
            return new WebDriverWait(driver, tempoMaximo, Duration.ofMillis(250)).until(d -> {
                ResultadoTiro resultado = resultadoDaCasa(linha, coluna);
                return resultado == ResultadoTiro.NENHUM ? null : resultado;
            });
        } catch (TimeoutException e) {
            return ResultadoTiro.NENHUM;
        }
    }

    /**
     * Localizador de uma casa da grelha do robô.
     *
     * @param linha  linha da casa, de 0 a 9
     * @param coluna coluna da casa, de 0 a 9
     * @return localizador CSS da casa
     */
    protected static By casaDoAdversario(int linha, int coluna) {
        return By.cssSelector(".opponent td.cell-" + linha + "-" + coluna);
    }

    /**
     * Faz uma pausa, como faria uma pessoa a olhar para o ecrã.
     *
     * @param duracao duração da pausa
     */
    protected static void pausa(Duration duracao) {
        try {
            Thread.sleep(duracao.toMillis());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Escreve o nickname na janela "Who are you?" e confirma com "Continue".
     *
     * @param nickname nickname a escrever
     */
    private void escolherNickname(String nickname) {
        ConsentimentoCookies.aceitarSeVisivel(driver);
        espera.until(ExpectedConditions.visibilityOfElementLocated(CAMPO_NICKNAME)).sendKeys(nickname);
        ConsentimentoCookies.clicar(driver,
                espera.until(ExpectedConditions.elementToBeClickable(BOTAO_CONTINUAR)));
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
