package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Classe de teste JUnit 5, em Selenide, do cenário <b>UserStoryTest19 — Usar o grande
 * míssil</b>.
 *
 * <p>Testes de aceitação (caixa-preta) aos critérios da US19 do product backlog, usando os
 * métodos do Page Object {@link UserStory19Selenide}. Antes de cada teste é iniciada uma
 * partida nova contra o robô.</p>
 */
@Epic("Test suite 129888 — Selenide")
@Feature("US19 — Usar o grande míssil")
@DisplayName("US19 (Selenide) — Usar o grande míssil")
class UserStory19SelenideTest {

    /** Nickname de convidado usado quando o site o pede. */
    private static final String NICKNAME = "TesteES";

    private UserStory19Selenide pagina;

    /**
     * Configura o Selenide, abre a página da Batalha Naval e inicia uma partida contra o robô.
     */
    @BeforeEach
    void setUp() {
        ConfiguracaoSelenide.aplicar();
        pagina = new UserStory19Selenide();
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
     * Critério 1: o grande míssil atinge 5 casas em cruz (a casa escolhida e as 4 vizinhas).
     */
    @Test
    @DisplayName("O grande míssil atinge 5 casas em cruz")
    void grandeMissilAtingeCincoCasasEmCruz() {
        pagina.dispararGrandeMissil(5, 5);

        assertEquals(5, pagina.casasAtingidasEmCruz(5, 5), "Casas da cruz atingidas");
        assertEquals(5, pagina.numeroDeCasasAtingidasNoAdversario(), "Casas atingidas na grelha do robô");
    }

    /**
     * Critério 2: começa-se com 2 grandes mísseis e cada disparo diminui o contador em 1.
     */
    @Test
    @DisplayName("Disparar um grande míssil diminui o contador em 1")
    void disparoDiminuiContador() {
        pagina.verificarGrandesMisseis(2);

        pagina.dispararGrandeMissil(5, 5);

        pagina.verificarGrandesMisseis(1);
    }

    /**
     * Critério 3: sem grandes mísseis, a arma deixa de poder ser escolhida.
     */
    @Test
    @DisplayName("Sem grandes mísseis, a arma deixa de poder ser escolhida")
    void semMisseisArmaFicaDesativada() {
        pagina.verificarGrandeMissilDisponivel();

        pagina.dispararGrandeMissil(5, 5);
        pagina.dispararGrandeMissil(2, 2);

        pagina.verificarGrandesMisseis(0);
        pagina.verificarGrandeMissilIndisponivel();
    }
}
