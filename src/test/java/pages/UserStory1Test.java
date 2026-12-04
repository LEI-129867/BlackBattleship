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
 * Classe de teste JUnit 6 para o cenário {@code UserStoryTest1} (abrir a página
 * do Battleship Online e verificar o título do separador), aplicando o padrão
 * Page Object Model.
 */
class UserStory1Test {

    private static final String TITULO_ESPERADO =
            "Battleships: Battleship Online, Free Online Battleship Game";

    private WebDriver driver;
    private UserStory1 userStory1Page;

    /**
     * Configura o {@link WebDriver} e o Page Object antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        userStory1Page = new UserStory1(driver);
    }

    /**
     * Fecha a sessão do browser após a execução de cada teste.
     */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Executa o cenário {@code UserStoryTest1}: abre a página principal do
     * Battleship Online e valida o título do separador.
     */
    @Test
    @DisplayName("UserStoryTest1 - Abrir página do Battleship e validar título")
    void testAbrirPaginaBattleshipEValidarTitulo() {
        // Abri a página principal do Battleship Online
        userStory1Page.abrirPaginaBattleship();

        // Verifiquei o título do separador na página do jogo
        String tituloAtual = userStory1Page.obterTituloSeparador(TITULO_ESPERADO);
        Assertions.assertEquals(TITULO_ESPERADO, tituloAtual);
    }
}