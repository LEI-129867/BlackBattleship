package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class do cenário <b>UserStoryTest19 — Usar o grande míssil</b>.
 *
 * <p><i>Como</i> jogador, <i>quero</i> usar o grande míssil, <i>para</i> atingir várias
 * casas de uma só vez.</p>
 *
 * <p>Usa as operações de disparo herdadas de {@link PartidaContraRobo} e acrescenta as
 * do grande míssil: o contador de mísseis disponíveis e as casas atingidas em cruz.</p>
 */
public class UserStory19 extends PartidaContraRobo {

    /** Contador de grandes mísseis, no canto do botão da arma. */
    private static final By CONTADOR_GRANDES_MISSEIS =
            By.xpath("//div[@id='player_weapons']//button[img[@alt='missile']]/span");

    /** Deslocamentos, em relação ao centro, das 5 casas atingidas por um grande míssil. */
    private static final int[][] CRUZ = {{0, 0}, {-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    /**
     * Cria o Page Object.
     *
     * @param driver driver do Selenium WebDriver já criado
     */
    public UserStory19(WebDriver driver) {
        super(driver);
    }

    /**
     * Devolve o número de grandes mísseis disponíveis, lido no contador do botão da arma.
     *
     * @return número de grandes mísseis disponíveis
     */
    public int numeroDeGrandesMisseis() {
        return Integer.parseInt(driver.findElement(CONTADOR_GRANDES_MISSEIS).getText().trim());
    }

    /**
     * Indica se o botão do grande míssil ainda pode ser escolhido.
     *
     * @return {@code true} se o botão não está desativado
     */
    public boolean grandeMissilPodeSerEscolhido() {
        return driver.findElement(Arma.GRANDE_MISSIL.botao()).isEnabled();
    }

    /**
     * Dispara um grande míssil sobre uma casa da grelha do robô.
     *
     * <p>Depois do disparo espera que o contador de grandes mísseis seja atualizado
     * (no máximo 10 segundos), porque o site marca as casas um instante antes de
     * atualizar o contador.</p>
     *
     * @param linha  linha da casa central, de 0 a 9
     * @param coluna coluna da casa central, de 0 a 9
     */
    public void dispararGrandeMissil(int linha, int coluna) {
        int antes = numeroDeGrandesMisseis();
        disparar(Arma.GRANDE_MISSIL, linha, coluna);
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(d -> numeroDeGrandesMisseis() != antes);
        } catch (TimeoutException e) {
            // O contador não mudou: o teste que chamou este método vai detetá-lo.
        }
    }

    /**
     * Conta quantas das 5 casas da cruz centrada na casa indicada foram atingidas.
     *
     * <p>Espera no máximo 10 segundos que as 5 casas mostrem o resultado, porque podem
     * aparecer uma a uma.</p>
     *
     * @param linha  linha da casa central, de 0 a 9 (não deve estar na borda)
     * @param coluna coluna da casa central, de 0 a 9 (não deve estar na borda)
     * @return número de casas da cruz atingidas, de 0 a 5
     */
    public int casasAtingidasEmCruz(int linha, int coluna) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(d -> contarCasasAtingidasEmCruz(linha, coluna) == CRUZ.length);
        } catch (TimeoutException e) {
            // Nem todas as casas foram atingidas: devolve-se a contagem atual.
        }
        return contarCasasAtingidasEmCruz(linha, coluna);
    }

    /**
     * Conta, neste momento, quantas casas da cruz mostram fogo ou água.
     *
     * @param linha  linha da casa central
     * @param coluna coluna da casa central
     * @return número de casas da cruz atingidas
     */
    private int contarCasasAtingidasEmCruz(int linha, int coluna) {
        int atingidas = 0;
        for (int[] d : CRUZ) {
            if (resultadoDaCasa(linha + d[0], coluna + d[1]) != ResultadoTiro.NENHUM) {
                atingidas++;
            }
        }
        return atingidas;
    }
}
