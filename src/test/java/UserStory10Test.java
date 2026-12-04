
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Classe de testes JUnit 5 para validar a User Story 10
 * utilizando o padrão Page Object Model ({@link UserStory10}).
 */
public class UserStory10Test {

    private WebDriver driver;
    private UserStory10 userStory10;

    /**
     * Inicializa o WebDriver e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new FirefoxDriver();
        userStory10 = new UserStory10(driver);
    }

    /**
     * Encerra o navegador após a execução de cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Testa o registo do nickname "Joana" na primeira partida, a saída da partida
     * e a manutenção automática desse nickname numa segunda partida.
     */
    @Test
    public void testUserStory10() {
        userStory10.abrirPaginaInicial();
        userStory10.selecionarBatalhaNaval();
        userStory10.aceitarCookiesSePresente();
        userStory10.clicarIniciarPrimeiraPartida();
        userStory10.preencherEConfirmarNickname("Joana");
        userStory10.sairDaPartidaAtual();
        userStory10.iniciarSegundaPartida();

        assertEquals("Joana", userStory10.obterNicknameExibido(),
                "O nickname 'Joana' deve permanecer associado ao jogador na segunda partida.");

        userStory10.sairDaPartidaAtual();
    }
}