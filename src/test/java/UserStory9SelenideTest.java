

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de teste JUnit 5 para validar a User Story 9 em Selenide
 * utilizando o padrão Page Object Model ({@link UserStory9Selenide}).
 */
public class UserStory9SelenideTest {

    private UserStory9Selenide userStory9Page;

    /**
     * Configura as dimensões da janela no Selenide e instancia o Page Object antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        Configuration.browserSize = "1710x1073";
        userStory9Page = new UserStory9Selenide();
    }

    /**
     * Encerra a sessão do navegador gerida pelo Selenide após cada teste.
     */
    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    /**
     * Testa a abertura da Batalha Naval, o início de partida contra o robô
     * e a interação com uma célula da grelha de jogo.
     */
    @Test
    void testUserStory9() {
        userStory9Page.abrirPaginaBatalhaNaval();
        userStory9Page.clicarJogarContraRobo();
        boolean celulaSelecionada = userStory9Page.selecionarCelulaGrelha();
        userStory9Page.dispararTiroSeAlvoVisivel();
        userStory9Page.verificarGrelhaPresente();

        assertTrue(celulaSelecionada,
                "A célula da grelha deve estar visível e disponível para interação.");
    }
}