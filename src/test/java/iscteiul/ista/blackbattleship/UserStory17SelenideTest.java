package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Classe de teste JUnit 5, em Selenide, do cenário <b>UserStoryTest17 — Ver as grelhas e a
 * frota</b>.
 *
 * <p>Testes de aceitação (caixa-preta) aos critérios da US17 do product backlog, usando os
 * métodos do Page Object {@link UserStory17Selenide}. Antes de cada teste é iniciada uma
 * partida nova contra o robô.</p>
 */
@Epic("Test suite 129888 — Selenide")
@Feature("US17 — Ver as grelhas e a frota")
@DisplayName("US17 (Selenide) — Ver as grelhas e a frota")
class UserStory17SelenideTest {

    /** Nickname de convidado usado quando o site o pede. */
    private static final String NICKNAME = "TesteES";

    private UserStory17Selenide pagina;

    /**
     * Configura o Selenide, abre a página da Batalha Naval e inicia uma partida contra o robô.
     */
    @BeforeEach
    void setUp() {
        ConfiguracaoSelenide.aplicar();
        pagina = new UserStory17Selenide();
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
     * Critério 1: cada grelha tem 10 × 10 casas (100 no total).
     */
    @Test
    @DisplayName("Cada grelha tem 10 × 10 casas")
    void cadaGrelhaTem100Casas() {
        pagina.verificarCabecalhoDaMinhaGrelha();
        pagina.verificarGrelhasCom100Casas();
    }

    /**
     * Critério 2: a minha frota já está colocada, com 5 navios de 5, 4, 3, 3 e 2 casas
     * (17 casas ocupadas).
     */
    @Test
    @DisplayName("A minha frota ocupa 17 casas")
    void frotaOcupa17Casas() {
        pagina.verificarFrotaOcupa17Casas();
    }

    /**
     * Critério 3: os navios do adversário não estão visíveis na grelha dele.
     */
    @Test
    @DisplayName("Os navios do robô estão escondidos")
    void naviosDoAdversarioEstaoEscondidos() {
        pagina.verificarNaviosDoAdversarioEscondidos();
    }
}
