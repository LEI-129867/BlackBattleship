
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 para validar a User Story 11
 * utilizando o padrão Page Object Model ({@link UserStory11}).
 */
public class UserStory11Test {

    private WebDriver driver;
    private UserStory11 userStory11;

    /**
     * Inicializa o WebDriver e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new FirefoxDriver();
        userStory11 = new UserStory11(driver);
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
     * Testa a seleção do grande míssil no arsenal e confirma que fica marcado como ativo.
     */
    @Test
    public void testUserStory11() {
        userStory11.abrirPaginaBatalhaNaval();
        userStory11.iniciarPartidaContraRobo();
        userStory11.selecionarGrandeMissil();

        assertTrue(userStory11.isGrandeMissilSelecionado(),
                "O grande míssil deve ficar assinalado com a classe '.is-selected'.");
    }
}