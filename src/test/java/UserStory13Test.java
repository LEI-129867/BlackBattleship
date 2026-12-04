
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Classe de testes JUnit 5 para validar a User Story 13
 * utilizando o padrão Page Object Model ({@link UserStory13}).
 */
public class UserStory13Test {

    private WebDriver driver;
    private UserStory13 userStory13;

    /**
     * Inicializa o WebDriver e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new FirefoxDriver();
        userStory13 = new UserStory13(driver);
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
     * Testa a navegação para "Meus torneios", valida a mensagem de lista vazia
     * e verifica a abertura da página "Criação do torneio".
     */
    @Test
    public void testUserStory13() {
        userStory13.abrirPaginaInicial();
        userStory13.clicarMeusTorneios();

        assertEquals("Meus torneios", userStory13.obterCabecalhoMeusTorneios());
        assertEquals("Você ainda não tem nenhum torneio. Por que você não cria um?\nSaiba mais.",
                userStory13.obterMensagemListaVazia());

        userStory13.clicarCriarTorneio();

        assertEquals("Criação do torneio", userStory13.obterCabecalhoCriacaoTorneio());
    }
}