import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de teste JUnit 5 para validar a User Story 10 em Selenide
 * utilizando o padrão Page Object Model ({@link UserStory10Selenide}).
 */
public class UserStory10SelenideTest {

    private UserStory10Selenide userStory10Page;

    /**
     * Configura as dimensões da janela no Selenide e instancia o Page Object antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        Configuration.browserSize = "1710x1073";
        userStory10Page = new UserStory10Selenide();
    }

    /**
     * Encerra a sessão do navegador gerida pelo Selenide após cada teste.
     */
    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    /**
     * Valida o registo do nickname "Joana" na primeira partida, a saída da partida
     * e a manutenção desse nickname numa segunda partida.
     */
    @Test
    void testUserStory10() {
        userStory10Page.abrirPaginaInicial();
        userStory10Page.selecionarBatalhaNaval();
        userStory10Page.aceitarCookiesSePresente();
        userStory10Page.clicarIniciarPrimeiraPartida();
        userStory10Page.preencherEConfirmarNickname("Joana");
        userStory10Page.sairDaPartidaAtual();
        userStory10Page.iniciarSegundaPartida();
        userStory10Page.verificarNicknameExibido("Joana");
        userStory10Page.sairDaPartidaAtual();
    }
}