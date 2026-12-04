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
 * Classe de teste JUnit para o cenário {@code UserStoryTest3}, validando a
 * abertura da página do Battleship e a navegação para o jogo {@code Connect 4}.
 */
class UserStory3Test {

    private WebDriver driver;
    private UserStory3 userStory3Page;

    /**
     * Inicializa o {@link WebDriver} e o objeto de página antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        userStory3Page = new UserStory3(driver);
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
     * Executa os passos do cenário {@code UserStoryTest3} e verifica que a
     * navegação abre a página do jogo {@code Connect 4}.
     */
    @Test
    @DisplayName("UserStoryTest3 - Abrir Battleship e navegar para Connect 4")
    void testAbrirBattleshipEClicarConnect4() {
        // Abri a página do jogo Battleship
        userStory3Page.abrirPaginaBattleship();

        // Fazer scroll até ao topo / separador dos Similar Games
        userStory3Page.deslocarParaTopo();

        // Clicar no jogo Connect4
        userStory3Page.clicarEmConnect4();
        Assertions.assertTrue(userStory3Page.obterUrlAtual().contains("/connect4"));
    }
}