package pages;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

/**
 * Classe de teste JUnit para o cenário {@code UserStoryTest7}, validando que a
 * secção de regras do jogo Battleship se encontra visível na página do jogo.
 */
class UserStory7Test {

    private WebDriver driver;
    private UserStory7 userStory7Page;

    /**
     * Inicializa o {@link WebDriver} e o objeto de página antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        userStory7Page = new UserStory7(driver);
    }

    /**
     * Encerra a sessão do navegador após cada teste.
     */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Executa os passos do cenário {@code UserStoryTest7}: abre a página do
     * jogo e verifica se o título das regras está presente e visível.
     */
    @Test
    @DisplayName("UserStoryTest7 - Verificar presença das regras do Battleship")
    void testVerificarRegrasPresentes() {
        // Abri a página do jogo
        userStory7Page.abrirPaginaBattleship();

        // Verifica se as regras estão presentes
        Assertions.assertTrue(userStory7Page.estaCabecalhoRegrasVisivel());
        Assertions.assertEquals(
                UserStory7.TITULO_REGRAS_ESPERADO,
                userStory7Page.obterTextoCabecalhoRegras()
        );
    }
}