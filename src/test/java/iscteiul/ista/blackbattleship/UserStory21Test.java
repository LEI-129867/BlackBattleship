package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import java.net.URI;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class do cenário <b>UserStoryTest21 — Instalar a app móvel</b>.
 *
 * <p>Testes de aceitação (caixa-preta) aos critérios da US21 do product backlog,
 * usando os métodos do Page Object {@link UserStory21}.</p>
 */
@DisplayName("US21 — Instalar a app móvel")
class UserStory21Test {

    private WebDriver driver;
    private UserStory21 pagina;

    /**
     * Abre o browser na página da Batalha Naval.
     */
    @BeforeEach
    void abrirPagina() {
        driver = Navegador.criar();
        pagina = new UserStory21(driver);
        pagina.abrir();
    }

    /**
     * Fecha o browser.
     */
    @AfterEach
    void fecharBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Critério 1: são visíveis os emblemas "Get it on Playstore" e "Get it on the AppStore".
     */
    @Test
    @DisplayName("Os emblemas das duas lojas estão visíveis")
    void emblemasEstaoVisiveis() {
        assertTrue(pagina.emblemaEstaVisivel(UserStory21.EMBLEMA_PLAY_STORE), "Falta o emblema da Play Store");
        assertTrue(pagina.emblemaEstaVisivel(UserStory21.EMBLEMA_APP_STORE), "Falta o emblema da App Store");
    }

    /**
     * Critério 2: o emblema da Play Store aponta para {@code play.google.com}, para a app
     * {@code io.papergames.app}.
     */
    @Test
    @DisplayName("O emblema da Play Store aponta para a app io.papergames.app")
    void emblemaPlayStoreApontaParaApp() {
        URI destino = pagina.destinoDoEmblema(UserStory21.EMBLEMA_PLAY_STORE);

        assertEquals("play.google.com", destino.getHost());
        assertTrue(destino.getQuery().contains("id=io.papergames.app"), "Destino: " + destino);
    }

    /**
     * Critério 2: o emblema da App Store aponta para {@code apps.apple.com}.
     */
    @Test
    @DisplayName("O emblema da App Store aponta para apps.apple.com")
    void emblemaAppStoreApontaParaApple() {
        assertEquals("apps.apple.com", pagina.destinoDoEmblema(UserStory21.EMBLEMA_APP_STORE).getHost());
    }
}
