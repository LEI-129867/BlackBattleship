import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de teste JUnit 5 para validar a User Story 13 em Selenide
 * utilizando o padrão Page Object Model ({@link UserStory13Selenide}).
 */
public class UserStory13SelenideTest {

    private UserStory13Selenide userStory13Page;

    /**
     * Configura as dimensões da janela no Selenide e instancia o Page Object antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        Configuration.browserSize = "1710x1073";
        userStory13Page = new UserStory13Selenide();
    }

    /**
     * Encerra a sessão do navegador gerida pelo Selenide após cada teste.
     */
    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    /**
     * Valida o acesso a "Meus torneios", a mensagem de lista vazia e a abertura da criação de torneio.
     */
    @Test
    void testUserStory13() {
        userStory13Page.abrirPaginaInicial();
        userStory13Page.clicarMeusTorneios();
        userStory13Page.verificarCabecalhoMeusTorneios();
        userStory13Page.verificarMensagemSemTorneios();
        userStory13Page.clicarCriarTorneio();
        userStory13Page.verificarCabecalhoCriacaoTorneio();
    }
}