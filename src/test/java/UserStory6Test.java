import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

/**
 * Classe de teste JUnit para o cenário {@code UserStoryTest6}, validando o
 * fluxo de criação de um torneio e a disponibilização da ligação de partilha
 * no jogo Battleship.
 */
class UserStory6Test {

    private static final String NOME_TORNEIO = "TorneioTeste129865";

    private WebDriver driver;
    private UserStory6 userStory6Page;

    /**
     * Inicializa o {@link WebDriver} e o objeto de página antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        userStory6Page = new UserStory6(driver);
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
     * Executa os passos do cenário {@code UserStoryTest6} e verifica que, sem
     * sessão iniciada, o site apresenta a janela de início de sessão ao
     * submeter a criação do torneio.
     */
    @Test
    @DisplayName("UserStoryTest6 - Criar torneio exige início de sessão")
    void testCriarTorneioExigeLogin() {
        // Abrir página do jogo
        userStory6Page.abrirPaginaBattleship();

        // Clicar para criar torneio e introduzir o nome
        userStory6Page.clicarCriarTorneio();
        userStory6Page.preencherNomeTorneio(NOME_TORNEIO);

        // Criar e partilhar o torneio
        userStory6Page.clicarCriarEPartilharTorneio();

        // Sem sessão iniciada, o site pede login em vez de gerar a ligação
        Assertions.assertTrue(
                userStory6Page.estaJanelaLoginVisivel(),
                "Esperava-se a janela de início de sessão ao submeter sem sessão iniciada"
        );
    }
}