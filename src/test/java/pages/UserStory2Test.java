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
 * Classe de teste JUnit para o cenário {@code UserStoryTest2}, validando a
 * navegação entre a página inicial, a opção {@code Battleship} e o regresso a
 * {@code Home} através do menu lateral.
 */
class UserStory2Test {

    private WebDriver driver;
    private UserStory2 userStory2Page;

    /**
     * Inicializa o {@link WebDriver} e o objeto de página antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        userStory2Page = new UserStory2(driver);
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
     * Executa os passos do cenário {@code UserStoryTest2} e verifica que o
     * percurso de navegação conclui no URL inicial.
     */
    @Test
    @DisplayName("UserStoryTest2 - Navegar para Battleship e voltar a Home pelo menu lateral")
    void testNavegacaoMenuLateralBattleshipEHome() {
        // Abri a página inicial do URL
        userStory2Page.abrirPaginaInicial();

        // Cliquei em Battleship no menu lateral
        userStory2Page.clicarBattleshipNoMenuLateral();
        Assertions.assertTrue(userStory2Page.obterUrlAtual().contains("/battleship"));

        // Cliquei em Home no menu lateral para voltar à página inicial
        userStory2Page.clicarHomeNoMenuLateral();
        Assertions.assertEquals(UserStory2.HOME_URL, userStory2Page.obterUrlAtual());
    }
}