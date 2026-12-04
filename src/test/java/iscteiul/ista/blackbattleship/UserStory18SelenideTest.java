package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Selenide;
import iscteiul.ista.blackbattleship.PartidaContraRoboSelenide.ResultadoTiro;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de teste JUnit 5, em Selenide, do cenário <b>UserStoryTest18 — Disparar e ver o
 * resultado do tiro</b>.
 *
 * <p>Testes de aceitação (caixa-preta) aos critérios da US18 do product backlog, usando os
 * métodos do Page Object {@link UserStory18Selenide}. Antes de cada teste é iniciada uma
 * partida nova contra o robô.</p>
 *
 * <p>A posição dos navios do robô é aleatória, por isso os testes aceitam que um tiro
 * acerte ou falhe, e verificam o que é sempre verdade em ambos os casos.</p>
 */
@Epic("Test suite 129888 — Selenide")
@Feature("US18 — Disparar e ver o resultado do tiro")
@DisplayName("US18 (Selenide) — Disparar e ver o resultado do tiro")
class UserStory18SelenideTest {

    /** Nickname de convidado usado quando o site o pede. */
    private static final String NICKNAME = "TesteES";

    /** Casas usadas no critério 4, espalhadas pela grelha. */
    private static final int[][] CASAS_ESPALHADAS = {
            {0, 0}, {0, 3}, {0, 6}, {0, 9}, {2, 1}, {2, 4}, {2, 7}, {4, 0}, {4, 3}, {4, 6},
            {4, 9}, {6, 1}, {6, 4}, {6, 7}, {8, 0}, {8, 3}, {8, 6}, {8, 9}, {9, 2}, {9, 5}
    };

    private UserStory18Selenide pagina;

    /**
     * Configura o Selenide, abre a página da Batalha Naval e inicia uma partida contra o robô.
     */
    @BeforeEach
    void setUp() {
        ConfiguracaoSelenide.aplicar();
        pagina = new UserStory18Selenide();
        pagina.abrir();
        pagina.iniciarPartida(NICKNAME);
    }

    /**
     * Fecha o browser gerido pelo Selenide.
     */
    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    /**
     * Critérios 1 e 2: na minha vez, clicar numa casa ainda não atingida regista o tiro nessa
     * casa, que passa a mostrar fogo (acertou) ou um salpico de água (falhou).
     */
    @Test
    @DisplayName("O tiro fica registado e mostra fogo ou água")
    void tiroFicaRegistadoComFogoOuAgua() {
        assertEquals(ResultadoTiro.NENHUM, pagina.resultadoDaCasa(0, 0), "A casa A1 já estava atingida");

        ResultadoTiro resultado = pagina.dispararMissilSimples(0, 0);

        assertNotEquals(ResultadoTiro.NENHUM, resultado);
        assertEquals(resultado, pagina.resultadoDaCasa(0, 0));
        assertEquals(1, pagina.numeroDeCasasAtingidasNoAdversario());
    }

    /**
     * Critério 3: clicar outra vez numa casa já atingida não efetua um novo tiro.
     */
    @Test
    @DisplayName("Clicar numa casa já atingida não dispara outra vez")
    void casaJaAtingidaNaoDisparaOutraVez() {
        pagina.dispararMissilSimples(0, 0);
        int tirosAntes = pagina.numeroDeCasasAtingidasNoAdversario();

        pagina.clicarNaCasaEEsperar(0, 0);

        assertEquals(tirosAntes, pagina.numeroDeCasasAtingidasNoAdversario());
    }

    /**
     * Critério 4: quando não é a minha vez, clicar na grelha do adversário não efetua
     * nenhum tiro.
     *
     * <p>Para chegar à vez do robô, dispara-se até um tiro cair na água. Logo a seguir,
     * enquanto o robô joga, clica-se numa casa nova.</p>
     */
    @Test
    @DisplayName("Na vez do robô, clicar na grelha não dispara")
    void naVezDoRoboNaoDispara() {
        int proxima = pagina.falharUmTiroAteSerAVezDoRobo(CASAS_ESPALHADAS);
        assertTrue(proxima > 0 && proxima < CASAS_ESPALHADAS.length,
                "Não se conseguiu chegar à vez do robô");
        int linha = CASAS_ESPALHADAS[proxima][0];
        int coluna = CASAS_ESPALHADAS[proxima][1];
        int tirosAntes = pagina.numeroDeCasasAtingidasNoAdversario();

        pagina.clicarNaCasaEEsperar(linha, coluna);

        assertEquals(ResultadoTiro.NENHUM, pagina.resultadoDaCasa(linha, coluna));
        assertEquals(tirosAntes, pagina.numeroDeCasasAtingidasNoAdversario());
    }
}
