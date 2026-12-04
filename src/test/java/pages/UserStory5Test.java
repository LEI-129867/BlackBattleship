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
 * Classe de teste JUnit para o cenário {@code UserStoryTest5}, validando a
 * abertura da página do Battleship e o acesso através da opção {@code See all}.
 */
class UserStory5Test {

    private WebDriver driver;
    private UserStory5 userStory5Page;

    /**
     * Inicializa o {@link WebDriver} e o objeto de página antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        userStory5Page = new UserStory5(driver);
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
     * Executa os passos do cenário {@code UserStoryTest5}: abre a página do
     * Battleship e clica em {@code See all} para navegar para a página
     * correspondente.
     */
    @Test
    @DisplayName("UserStoryTest5 - Abrir Battleship e clicar em See all")
    void testAbrirBattleshipEClicarSeeAll() {
        // Abri a página do jogo Battleship no site
        userStory5Page.abrirPaginaBattleship();

        // Cliquei no botão See All
        userStory5Page.clicarEmSeeAll();
        Assertions.assertNotEquals(
                UserStory5.BATTLESHIP_URL,
                userStory5Page.obterUrlAtual()
        );
    }
}