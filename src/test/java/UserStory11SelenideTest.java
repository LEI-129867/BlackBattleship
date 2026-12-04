import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de teste JUnit 5 para a User Story 11 em Selenide.
 */
public class UserStory11SelenideTest {

    private UserStory11Selenide userStory11Page;

    /**
     * Configura timeout e dimensões do navegador antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        Configuration.timeout = 15000;
        Configuration.browserSize = "1710x1073";
        userStory11Page = new UserStory11Selenide();
    }

    /**
     * Fecha o navegador gerido pelo Selenide após cada teste.
     */
    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    /**
     * Executa o fluxo da User Story 11 em Selenide.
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