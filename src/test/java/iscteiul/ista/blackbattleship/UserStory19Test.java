package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class do cenário <b>UserStoryTest19 — Usar o grande míssil</b>.
 *
 * <p>Testes de aceitação (caixa-preta) aos critérios da US19 do product backlog,
 * usando os métodos do Page Object {@link UserStory19}. Antes de cada teste é
 * iniciada uma partida nova contra o robô, em que o jogador começa com 2 grandes mísseis.</p>
 *
 * <p>Os disparos são feitos sobre F6 (linha 5, coluna 5) e C3 (linha 2, coluna 2): nenhuma
 * está na borda da grelha e as duas cruzes não se sobrepõem.</p>
 */
@DisplayName("US19 — Usar o grande míssil")
class UserStory19Test {

    /** Nickname de convidado usado quando o site o pede. */
    private static final String NICKNAME = "TesteES";

    private WebDriver driver;
    private UserStory19 pagina;

    /**
     * Abre o browser, abre a página da Batalha Naval e inicia uma partida contra o robô.
     */
    @BeforeEach
    void iniciarPartida() {
        driver = Navegador.criar();
        pagina = new UserStory19(driver);
        pagina.abrir();
        pagina.iniciarPartida(NICKNAME);
    }

    /**
     * Fecha o browser.
     */
    @AfterEach
    void fecharBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Critério 1: um grande míssil disparado sobre uma casa fora da borda atinge 5 casas
     * em cruz (a escolhida e as 4 adjacentes).
     */
    @Test
    @DisplayName("O grande míssil atinge 5 casas em cruz")
    void grandeMissilAtingeCincoCasasEmCruz() {
        pagina.dispararGrandeMissil(5, 5);

        assertEquals(5, pagina.casasAtingidasEmCruz(5, 5), "Casas da cruz atingidas");
        assertEquals(5, pagina.numeroDeCasasAtingidasNoAdversario(), "Casas atingidas na grelha do robô");
    }

    /**
     * Critério 2: disparar um grande míssil diminui em 1 o número de grandes mísseis disponíveis.
     */
    @Test
    @DisplayName("Disparar um grande míssil diminui o contador em 1")
    void disparoDiminuiContador() {
        assertEquals(2, pagina.numeroDeGrandesMisseis(), "Grandes mísseis no início da partida");

        pagina.dispararGrandeMissil(5, 5);

        assertEquals(1, pagina.numeroDeGrandesMisseis());
    }

    /**
     * Critério 3: depois de gastar os 2 grandes mísseis iniciais, a arma deixa de poder
     * ser escolhida.
     */
    @Test
    @DisplayName("Sem grandes mísseis, a arma deixa de poder ser escolhida")
    void semMisseisArmaFicaDesativada() {
        assertTrue(pagina.grandeMissilPodeSerEscolhido(), "No início o grande míssil deve poder ser escolhido");

        pagina.dispararGrandeMissil(5, 5);
        pagina.dispararGrandeMissil(2, 2);

        assertEquals(0, pagina.numeroDeGrandesMisseis());
        assertFalse(pagina.grandeMissilPodeSerEscolhido());
    }
}
