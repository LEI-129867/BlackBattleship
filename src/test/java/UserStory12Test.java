
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Classe de testes JUnit 5 para validar a User Story 12
 * utilizando o padrão Page Object Model ({@link UserStory12}).
 */
public class UserStory12Test {

    private WebDriver driver;
    private UserStory12 userStory12;

    /**
     * Inicializa o WebDriver e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new FirefoxDriver();
        userStory12 = new UserStory12(driver);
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
     * Testa a exibição do resumo RANKA e valida a pontuação de 1000 pontos na página de detalhes.
     */
    @Test
    public void testUserStory12() {
        userStory12.abrirPaginaInicial();
        userStory12.selecionarBatalhaNaval();

        assertEquals("Classificação geral nos últimos 30 dias. Saiba mais",
                userStory12.obterTextoSecaoRanka());

        userStory12.clicarSaibaMais();

        assertEquals("1st: +1000", userStory12.obterPontuacaoPrimeiroLugar());
    }
}