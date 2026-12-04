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
 * Classe de teste JUnit para o cenário {@code UserStoryTest8}, validando a
 * abertura da loja a partir do jogo e a presença das categorias esperadas.
 */
class UserStory8Test {

    private WebDriver driver;
    private UserStory8 userStory8Page;

    /**
     * Inicializa o {@link WebDriver} e o objeto de página antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        userStory8Page = new UserStory8(driver);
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
     * Executa os passos do cenário {@code UserStoryTest8}: abre a página do
     * jogo, acede à loja pelo menu e verifica as opções {@code Coins},
     * {@code Monsters}, {@code Emojis} e {@code Boosters}.
     */
    @Test
    @DisplayName("UserStoryTest8 - Abrir loja e validar categorias")
    void testAbrirLojaEValidarCategorias() {
        // Abri a página do jogo
        userStory8Page.abrirPaginaBattleship();

        // Cliquei no menu, na opção Shop
        userStory8Page.abrirLojaPeloMenu();

        // Verifica que existem as opções da loja
        Assertions.assertEquals(UserStory8.CATEGORIA_COINS, userStory8Page.obterTextoCoins());
        Assertions.assertEquals(UserStory8.CATEGORIA_MONSTERS, userStory8Page.obterTextoMonsters());
        Assertions.assertEquals(UserStory8.CATEGORIA_EMOJIS, userStory8Page.obterTextoEmojis());
        Assertions.assertEquals(UserStory8.CATEGORIA_BOOSTERS, userStory8Page.obterTextoBoosters());
    }
}