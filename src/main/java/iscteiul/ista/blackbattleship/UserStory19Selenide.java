package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.TimeoutException;

import java.time.Duration;

import static com.codeborne.selenide.Condition.disabled;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

/**
 * Page Object Class em Selenide do cenário <b>UserStoryTest19 — Usar o grande míssil</b>.
 *
 * <p><i>Como</i> jogador, <i>quero</i> usar o grande míssil, <i>para</i> atingir várias
 * casas de uma só vez.</p>
 *
 * <p>Versão Selenide de {@link UserStory19}. Acrescenta às operações herdadas de
 * {@link PartidaContraRoboSelenide} o contador de grandes mísseis e as casas atingidas
 * em cruz.</p>
 */
public class UserStory19Selenide extends PartidaContraRoboSelenide {

    /** Deslocamentos, em relação ao centro, das 5 casas atingidas por um grande míssil. */
    private static final int[][] CRUZ = {{0, 0}, {-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    /** Contador de grandes mísseis, no canto do botão da arma. */
    private final SelenideElement contadorGrandesMisseis =
            $(byXpath("//div[@id='player_weapons']//button[img[@alt='missile']]/span"));

    /**
     * Devolve o número de grandes mísseis disponíveis, lido no contador do botão da arma.
     *
     * @return número de grandes mísseis disponíveis
     */
    public int numeroDeGrandesMisseis() {
        return Integer.parseInt(contadorGrandesMisseis.getText().trim());
    }

    /**
     * Verifica que o contador mostra o número de grandes mísseis indicado.
     *
     * @param esperado número de grandes mísseis esperado
     */
    public void verificarGrandesMisseis(int esperado) {
        contadorGrandesMisseis.shouldHave(exactText(String.valueOf(esperado)), TIMEOUT_PADRAO);
    }

    /**
     * Verifica que o botão do grande míssil pode ser escolhido.
     */
    public void verificarGrandeMissilDisponivel() {
        Arma.GRANDE_MISSIL.botao().shouldBe(enabled, TIMEOUT_PADRAO);
    }

    /**
     * Verifica que o botão do grande míssil já não pode ser escolhido.
     */
    public void verificarGrandeMissilIndisponivel() {
        Arma.GRANDE_MISSIL.botao().shouldBe(disabled, TIMEOUT_PADRAO);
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
            Selenide.Wait()
                    .withTimeout(Duration.ofSeconds(10))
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
            Selenide.Wait()
                    .withTimeout(Duration.ofSeconds(10))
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
