
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Classe de testes JUnit 5 para validar a User Story 15
 * utilizando o padrão Page Object Model ({@link UserStory15}).
 */
public class UserStory15Test {

    private WebDriver driver;
    private UserStory15 userStory15;

    /**
     * Inicializa o WebDriver e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new FirefoxDriver();
        userStory15 = new UserStory15(driver);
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
     * Testa a navegação até aos Guias de jogo e verifica se o título "Game Guides" é apresentado.
     */
    @Test
    public void testUserStory15() {
        userStory15.abrirPaginaInicial();
        userStory15.abrirGuiasDeJogo();

        assertEquals("Game Guides", userStory15.obterTituloPaginaGuias());
    }
}