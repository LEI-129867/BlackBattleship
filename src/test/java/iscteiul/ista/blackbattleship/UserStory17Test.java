package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Page Test Class do cenário <b>UserStoryTest17 — Ver as grelhas e a frota</b>.
 *
 * <p>Testes de aceitação (caixa-preta) aos critérios da US17 do product backlog,
 * usando os métodos do Page Object {@link UserStory17}. Antes de cada teste é
 * iniciada uma partida nova contra o robô.</p>
 */
@DisplayName("US17 — Ver as grelhas e a frota")
class UserStory17Test {

    /** Nickname de convidado usado quando o site o pede. */
    private static final String NICKNAME = "TesteES";

    private WebDriver driver;
    private UserStory17 pagina;

    /**
     * Abre o browser, abre a página da Batalha Naval e inicia uma partida contra o robô.
     */
    @BeforeEach
    void iniciarPartida() {
        driver = Navegador.criar();
        pagina = new UserStory17(driver);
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
     * Critério 1: cada grelha tem 10 × 10 casas (100 no total).
     */
    @Test
    @DisplayName("Cada grelha tem 10 × 10 casas")
    void cadaGrelhaTem100Casas() {
        assertEquals("Your boats", pagina.cabecalhoDaMinhaGrelha());
        assertEquals(100, pagina.numeroDeCasasDaMinhaGrelha(), "Casas da minha grelha");
        assertEquals(100, pagina.numeroDeCasasDaGrelhaDoAdversario(), "Casas da grelha do robô");
    }

    /**
     * Critério 2: a minha frota já está colocada, com 5 navios de 5, 4, 3, 3 e 2 casas
     * (17 casas ocupadas).
     */
    @Test
    @DisplayName("A minha frota ocupa 17 casas")
    void frotaOcupa17Casas() {
        assertEquals(17, pagina.numeroDeCasasOcupadasPelaMinhaFrota());
    }

    /**
     * Critério 3: os navios do adversário não estão visíveis na grelha dele.
     */
    @Test
    @DisplayName("Os navios do robô estão escondidos")
    void naviosDoAdversarioEstaoEscondidos() {
        assertEquals(0, pagina.numeroDeNaviosVisiveisDoAdversario());
    }
}
