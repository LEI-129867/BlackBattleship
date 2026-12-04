
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Classe de testes JUnit 5 para validar a User Story 14
 * utilizando o padrão Page Object Model ({@link UserStory14}).
 */
public class UserStory14Test {

    private WebDriver driver;
    private UserStory14 userStory14;

    /**
     * Inicializa o WebDriver e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new FirefoxDriver();
        userStory14 = new UserStory14(driver);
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
     * Testa a presença e os títulos das secções de estratégias e táticas na página da Batalha Naval.
     */
    @Test
    public void testUserStory14() {
        userStory14.abrirPaginaInicial();
        userStory14.selecionarBatalhaNaval();

        assertEquals("Estratégias e táticas para vencer na Batalha Naval",
                userStory14.obterTituloEstrategias());
        assertEquals("Para aumentar suas chances de acertar ao iniciar o jogo",
                userStory14.obterSubtituloAumentarChances());
        assertEquals("Mirando com precisão",
                userStory14.obterSubtituloMirandoPrecisao());
    }
}