package pages;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

/**
 * Classe de teste JUnit para o cenário {@code UserStoryTest4} / {@code US04}:
 * cria a partida com um amigo, copia a ligação, faz um segundo jogador entrar
 * noutro navegador sem conta e valida o início da partida e a vez.
 */
class UserStory4Test {

    private WebDriver driverJogador1;
    private WebDriver driverJogador2;
    private UserStory4 userStory4Page;

    /**
     * Prepara as duas sessões do {@link WebDriver} antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        driverJogador1 = new ChromeDriver();
        driverJogador1.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        driverJogador1.manage().window().maximize();

        driverJogador2 = new ChromeDriver();
        driverJogador2.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        driverJogador2.manage().window().maximize();

        userStory4Page = new UserStory4(driverJogador1);
    }

    /**
     * Encerra ambas as sessões do navegador após cada teste.
     */
    @AfterEach
    void tearDown() {
        if (driverJogador2 != null) {
            driverJogador2.quit();
        }
        if (driverJogador1 != null) {
            driverJogador1.quit();
        }
    }

    /**
     * Executa o fluxo completo da {@code US04} a partir dos passos gravados no
     * {@code TestSuite_129865.side} e dos critérios de entrada do segundo
     * jogador e indicação de vez.
     */
    @Test
    void testUserStory4() {
        // 1. Abrir página e iniciar modo com amigo + copiar ligação
        userStory4Page.abrirPaginaBattleship();
        userStory4Page.clicarJogarComAmigo();
        userStory4Page.copiarLinkDeJogo();

        String ligacaoConvite = userStory4Page.obterLigacaoConvite();
        Assertions.assertNotNull(ligacaoConvite);
        Assertions.assertFalse(ligacaoConvite.isBlank());

        // 2. Segundo jogador abre a ligação noutro navegador sem criar conta
        userStory4Page.entrarComoSegundoJogador(driverJogador2, ligacaoConvite);
        Assertions.assertFalse(driverJogador2.getCurrentUrl().contains("login"));

        // 3. Verificar que ambos estão na partida e há indicação de vez / estado ativo
        String textoJogador1 = userStory4Page.obterTextoEstadoPartida(driverJogador1);
        String textoJogador2 = userStory4Page.obterTextoEstadoPartida(driverJogador2);

        Assertions.assertFalse(textoJogador1.isBlank());
        Assertions.assertFalse(textoJogador2.isBlank());
        Assertions.assertTrue(
                textoJogador1.toLowerCase().contains("turn")
                        || textoJogador2.toLowerCase().contains("turn")
                        || textoJogador1.toLowerCase().contains("place")
                        || textoJogador2.toLowerCase().contains("place")
        );
    }
}