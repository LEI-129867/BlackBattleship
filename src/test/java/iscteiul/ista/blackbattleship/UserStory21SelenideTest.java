package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de teste JUnit 5, em Selenide, do cenário <b>UserStoryTest21 — Instalar a app
 * móvel</b>.
 *
 * <p>Testes de aceitação (caixa-preta) aos critérios da US21 do product backlog, usando os
 * métodos do Page Object {@link UserStory21Selenide}.</p>
 */
@Epic("Test suite 129888 — Selenide")
@Feature("US21 — Instalar a app móvel")
@DisplayName("US21 (Selenide) — Instalar a app móvel")
class UserStory21SelenideTest {

    private UserStory21Selenide pagina;

    /**
     * Configura o Selenide e abre a página da Batalha Naval.
     */
    @BeforeEach
    void setUp() {
        ConfiguracaoSelenide.aplicar();
        pagina = new UserStory21Selenide();
        pagina.abrir();
    }

    /**
     * Fecha o browser gerido pelo Selenide.
     */
    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }

    /**
     * Critério 1: a página mostra os emblemas da Google Play Store e da Apple App Store.
     */
    @Test
    @DisplayName("Os emblemas das duas lojas estão visíveis")
    void emblemasEstaoVisiveis() {
        pagina.verificarEmblemaVisivel(UserStory21Selenide.EMBLEMA_PLAY_STORE);
        pagina.verificarEmblemaVisivel(UserStory21Selenide.EMBLEMA_APP_STORE);
    }

    /**
     * Critério 2: o emblema da Play Store aponta para a app {@code io.papergames.app}.
     */
    @Test
    @DisplayName("O emblema da Play Store aponta para a app io.papergames.app")
    void emblemaPlayStoreApontaParaApp() {
        URI destino = pagina.destinoDoEmblema(UserStory21Selenide.EMBLEMA_PLAY_STORE);

        assertEquals("play.google.com", destino.getHost());
        assertTrue(destino.getQuery().contains("id=io.papergames.app"), "Destino: " + destino);
    }

    /**
     * Critério 3: o emblema da App Store aponta para a loja da Apple.
     */
    @Test
    @DisplayName("O emblema da App Store aponta para apps.apple.com")
    void emblemaAppStoreApontaParaApple() {
        assertEquals("apps.apple.com", pagina.destinoDoEmblema(UserStory21Selenide.EMBLEMA_APP_STORE).getHost());
    }
}
