
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit 5 para validar a User Story 16
 * utilizando o padrão Page Object Model ({@link UserStory16}).
 */
public class UserStory16Test {

    private WebDriver driver;
    private UserStory16 userStory16;

    /**
     * Inicializa o WebDriver e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new FirefoxDriver();
        userStory16 = new UserStory16(driver);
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
     * Testa a secção "SIGA-NOS" no rodapé e verifica a presença de todas as redes sociais
     * (Discord com link para discord.gg, X, Facebook, YouTube e Instagram).
     */
    @Test
    public void testUserStory16() {
        userStory16.abrirPaginaInicial();

        assertEquals("SIGA-NOS", userStory16.obterTituloSecaoRedesSociais());
        assertTrue(userStory16.isLinkDiscordValidoPresente(), "Deve existir uma ligação do Discord para discord.gg.");
        assertTrue(userStory16.isLinkXPresente(), "Deve existir a ligação para o X no rodapé.");
        assertTrue(userStory16.isLinkFacebookPresente(), "Deve existir a ligação para o Facebook no rodapé.");
        assertTrue(userStory16.isLinkYouTubePresente(), "Deve existir a ligação para o YouTube no rodapé.");
        assertTrue(userStory16.isLinkInstagramPresente(), "Deve existir a ligação para o Instagram no rodapé.");
    }
}