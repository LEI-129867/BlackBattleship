import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de teste JUnit 5 para validar a User Story 11 em Selenide
 * utilizando o padrão Page Object Model ({@link UserStory11Selenide}).
 */
public class UserStory11SelenideTest {

    private UserStory11Selenide userStory11Page;

    /**
     * Configura as dimensões da janela no Selenide e instancia o Page Object antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        Configuration.browserSize = "1710x1073";
        userStory11Page = new UserStory11Selenide();
    }

    /**
     * Encerra a sessão do navegador gerida pelo Selenide após cada teste.
     */
    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    /**
     * Testa o início de partida contra o robô e a seleção do grande míssil no arsenal.
     */
    @Test
    void testUserStory11() {
        userStory11Page.abrirPaginaBatalhaNaval();
        userStory11Page.iniciarPartidaContraRobo();
        userStory11Page.selecionarGrandeMissil();

        assertTrue(userStory11Page.isGrandeMissilSelecionado(),
                "O grande míssil deve ficar assinalado com a classe '.is-selected'.");
    }
}