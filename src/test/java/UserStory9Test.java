
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 para validar a User Story 9
 * utilizando o padrão Page Object Model ({@link UserStory9}).
 */
public class UserStory9Test {

    private WebDriver driver;
    private UserStory9 userStory9;

    /**
     * Inicializa o WebDriver e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new FirefoxDriver();
        userStory9 = new UserStory9(driver);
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
     * Testa a abertura da Batalha Naval, o início de uma partida contra o robô
     * e a interação com uma célula da grelha de jogo.
     */
    @Test
    public void testUserStory9() {
        userStory9.abrirPaginaBatalhaNaval();
        userStory9.clicarJogarContraRobo();
        boolean celulaSelecionada = userStory9.selecionarCelulaGrelha();
        userStory9.dispararTiroSeAlvoVisivel();

        assertTrue(celulaSelecionada, "A grelha de jogo deve estar visível e permitir selecionar uma célula.");
    }
}