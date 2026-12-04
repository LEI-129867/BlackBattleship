package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.TimeoutException;

import java.time.Duration;

import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class base, em Selenide, da página da Batalha Naval do
 * <a href="https://papergames.io/en/battleship">papergames.io</a> quando se joga uma
 * partida contra o robô.
 *
 * <p>Versão Selenide de {@link PartidaContraRobo}. Reúne o que é comum aos cenários
 * jogados contra o robô (US17, US18 e US19): abrir a página, iniciar a partida, escolher
 * o nickname de convidado e disparar. Os cenários concretos estendem esta classe.</p>
 */
public class PartidaContraRoboSelenide {

    /** Endereço da página da Batalha Naval. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Tempo máximo de espera das operações desta página. */
    protected static final Duration TIMEOUT_PADRAO = Duration.ofSeconds(15);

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
         * Botão desta arma no painel de armas.
         *
         * @return elemento do botão
         */
        public SelenideElement botao() {
            return $(byXpath("//div[@id='player_weapons']//button[img[@alt='" + alt + "']]"));
        }
    }

    /** Botão "Play vs robot". */
    private final SelenideElement botaoJogarContraRobo = $(byXpath("//button[contains(.,'Play vs robot')]"));

    /** Campo de texto da janela "Who are you?", onde se escreve o nickname. */
    private final SelenideElement campoNickname = $("input[placeholder='Nickname']");

    /** Botão "Continue" da janela "Who are you?". */
    private final SelenideElement botaoContinuar = $(byXpath("//button[contains(.,'Continue')]"));

    /** O campo do nickname ou a grelha do adversário, o que aparecer primeiro. */
    private final SelenideElement nicknameOuGrelha =
            $("input[placeholder='Nickname'], .opponent table.table-board");

    /** Grelha do adversário: só existe depois de a partida começar. */
    protected final SelenideElement grelhaAdversario = $(".opponent table.table-board");

    /** Grelha do adversário quando é a minha vez (sem a classe {@code disable}). */
    private final SelenideElement grelhaNaMinhaVez = $("div.opponent:not(.disable)");

    /** Grelha do adversário quando é a vez do robô (com a classe {@code disable}). */
    private final SelenideElement grelhaNaVezDoRobo = $("div.opponent.disable");

    /** Casas da grelha do adversário que já foram atingidas (fogo, caveira ou água). */
    protected final ElementsCollection casasAtingidasAdversario = $$(".opponent td [class*='hit']");

    /** Tempo que se espera pela janela de cookies ao abrir a página. */
    private static final Duration ESPERA_COOKIES = Duration.ofSeconds(5);

    /**
     * Abre a página da Batalha Naval e, se a janela de cookies aparecer, aceita-os.
     */
    public void abrir() {
        open(URL);
        ConsentimentoCookiesSelenide.esperarEAceitar(ESPERA_COOKIES);
    }

    /**
     * Inicia uma partida contra o robô: clica em "Play vs robot" e, se aparecer a janela
     * "Who are you?", escreve o nickname e confirma.
     *
     * <p>Num browser novo o site pede sempre o nickname. Quando se criam vários convidados
     * seguidos, o site às vezes fica com o botão "Play vs robot" a carregar para sempre.
     * Nesse caso a página é recarregada e o clique é repetido, até
     * {@value #TENTATIVAS_INICIO} vezes.</p>
     *
     * @param nickname nickname de convidado a usar se o site o pedir
     * @throws TimeoutException se a partida não começar depois de todas as tentativas
     */
    public void iniciarPartida(String nickname) {
        for (int tentativa = 1; tentativa <= TENTATIVAS_INICIO; tentativa++) {
            if (tentativa > 1) {
                abrir();
            }
            botaoJogarContraRobo.shouldBe(visible, TIMEOUT_PADRAO).shouldBe(enabled);
            ConsentimentoCookiesSelenide.clicar(botaoJogarContraRobo);
            nicknameOuGrelha.should(exist, TIMEOUT_PADRAO);

            if (campoNickname.exists()) {
                ConsentimentoCookiesSelenide.aceitarSeVisivel();
                campoNickname.shouldBe(visible).setValue(nickname);
                botaoContinuar.shouldBe(visible).shouldBe(enabled);
                ConsentimentoCookiesSelenide.clicar(botaoContinuar);
            }

            if (grelhaAdversario.is(exist, Duration.ofSeconds(8))) {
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
     * cliques durante alguns segundos. Por isso, depois de a vez mudar, espera-se mais
     * 3 segundos e confirma-se de novo.</p>
     */
    public void esperarPelaMinhaVez() {
        grelhaNaMinhaVez.should(exist, Duration.ofSeconds(30));
        Selenide.sleep(3000);
        grelhaNaMinhaVez.should(exist, Duration.ofSeconds(30));
    }

    /**
     * Espera, no máximo o tempo indicado, que passe a ser a vez do robô.
     *
     * <p>A vez do robô pode durar pouco, por isso verifica-se a cada 50 ms.</p>
     *
     * @param tempoMaximo tempo máximo de espera
     * @return {@code true} se a vez passou para o robô dentro do tempo
     */
    public boolean esperarPelaVezDoRobo(Duration tempoMaximo) {
        try {
            Selenide.Wait()
                    .withTimeout(tempoMaximo)
                    .pollingEvery(Duration.ofMillis(50))
                    .until(d -> grelhaNaVezDoRobo.exists());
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
        ConsentimentoCookiesSelenide.clicar(Arma.MISSIL_SIMPLES.botao().shouldBe(enabled, TIMEOUT_PADRAO));
        if (arma != Arma.MISSIL_SIMPLES) {
            ConsentimentoCookiesSelenide.clicar(arma.botao().shouldBe(enabled, TIMEOUT_PADRAO));
        }
        arma.botao().shouldHave(cssClass("is-selected"), TIMEOUT_PADRAO);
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
     * @return resultado mostrado na casa (fogo, afundado ou água)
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
        ConsentimentoCookiesSelenide.clicar(casaDoAdversario(linha, coluna));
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
        SelenideElement casa = casaDoAdversario(linha, coluna);
        if (casa.$(".fire").exists()) {
            return ResultadoTiro.FOGO;
        }
        if (casa.$(".skull").exists()) {
            return ResultadoTiro.AFUNDADO;
        }
        if (casa.$(".no-hit").exists()) {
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
        return casasAtingidasAdversario.size();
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
            return Selenide.Wait()
                    .withTimeout(tempoMaximo)
                    .pollingEvery(Duration.ofMillis(250))
                    .until(d -> {
                        ResultadoTiro resultado = resultadoDaCasa(linha, coluna);
                        return resultado == ResultadoTiro.NENHUM ? null : resultado;
                    });
        } catch (TimeoutException e) {
            return ResultadoTiro.NENHUM;
        }
    }

    /**
     * Casa da grelha do robô.
     *
     * @param linha  linha da casa, de 0 a 9
     * @param coluna coluna da casa, de 0 a 9
     * @return elemento da casa
     */
    protected static SelenideElement casaDoAdversario(int linha, int coluna) {
        return $(".opponent td.cell-" + linha + "-" + coluna);
    }
}
