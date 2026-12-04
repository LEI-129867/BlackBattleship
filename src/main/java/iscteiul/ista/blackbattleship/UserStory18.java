package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;

import java.time.Duration;

/**
 * Page Object Class do cenário <b>UserStoryTest18 — Disparar e ver o resultado do tiro</b>.
 *
 * <p><i>Como</i> jogador, <i>quero</i> disparar sobre uma casa da grelha adversária,
 * <i>para</i> tentar atingir os navios inimigos.</p>
 *
 * <p>Usa as operações de disparo herdadas de {@link PartidaContraRobo} e acrescenta as
 * que só fazem sentido neste cenário, como tentar disparar quando é a vez do robô.</p>
 */
public class UserStory18 extends PartidaContraRobo {

    /**
     * Cria o Page Object.
     *
     * @param driver driver do Selenium WebDriver já criado
     */
    public UserStory18(WebDriver driver) {
        super(driver);
    }

    /**
     * Dispara o míssil simples sobre uma casa da grelha do robô.
     *
     * @param linha  linha da casa, de 0 a 9
     * @param coluna coluna da casa, de 0 a 9
     * @return resultado mostrado na casa (fogo ou água)
     */
    public ResultadoTiro dispararMissilSimples(int linha, int coluna) {
        return disparar(Arma.MISSIL_SIMPLES, linha, coluna);
    }

    /**
     * Clica numa casa e dá tempo ao jogo para responder, como uma pessoa que clica e olha.
     *
     * @param linha  linha da casa, de 0 a 9
     * @param coluna coluna da casa, de 0 a 9
     */
    public void clicarNaCasaEEsperar(int linha, int coluna) {
        clicarNaCasaDoAdversario(linha, coluna);
        pausa(Duration.ofSeconds(3));
    }

    /**
     * Dispara sobre as casas indicadas, por ordem, até um tiro cair na água e a vez passar
     * para o robô.
     *
     * <p>Quando um tiro acerta num navio, o jogador volta a jogar; por isso pode ser preciso
     * mais do que um tiro até a vez passar para o robô.</p>
     *
     * @param casas casas candidatas, cada uma como {@code {linha, coluna}}
     * @return índice, em {@code casas}, da primeira casa ainda não usada; ou {@code -1} se
     * nenhum tiro caiu na água ou se não se chegou a ver a vez do robô
     */
    public int falharUmTiroAteSerAVezDoRobo(int[][] casas) {
        for (int i = 0; i < casas.length; i++) {
            ResultadoTiro resultado = dispararMissilSimples(casas[i][0], casas[i][1]);
            if (resultado == ResultadoTiro.AGUA && esperarPelaVezDoRobo(Duration.ofSeconds(3))) {
                return i + 1;
            }
        }
        return -1;
    }
}
