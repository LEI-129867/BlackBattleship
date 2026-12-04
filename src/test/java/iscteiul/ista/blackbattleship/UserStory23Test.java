package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class do cenário <b>UserStoryTest23 — Consultar as políticas do site</b>.
 *
 * <p>Testes de aceitação (caixa-preta) aos critérios da US23 do product backlog,
 * usando os métodos do Page Object {@link UserStory23}.</p>
 */
@DisplayName("US23 — Consultar as políticas do site")
class UserStory23Test {

    private WebDriver driver;
    private UserStory23 pagina;

    /**
     * Abre o browser na página da Batalha Naval.
     */
    @BeforeEach
    void abrirPagina() {
        driver = Navegador.criar();
        pagina = new UserStory23(driver);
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
     * Critério 1: o rodapé tem as ligações "Privacy", "Terms &amp; conditions" e
     * "Content moderation".
     */
    @Test
    @DisplayName("O rodapé tem as três ligações das políticas")
    void rodapeTemAsTresLigacoes() {
        assertAll(
                () -> assertTrue(pagina.rodapeTemLigacao(UserStory23.PRIVACIDADE), "Falta \"Privacy\""),
                () -> assertTrue(pagina.rodapeTemLigacao(UserStory23.TERMOS), "Falta \"Terms & conditions\""),
                () -> assertTrue(pagina.rodapeTemLigacao(UserStory23.MODERACAO), "Falta \"Content moderation\""));
    }

    /**
     * Critério 2: "Privacy" abre a política de privacidade.
     */
    @Test
    @DisplayName("\"Privacy\" abre a política de privacidade")
    void privacyAbrePoliticaDePrivacidade() {
        pagina.abrirLigacaoDoRodape(UserStory23.PRIVACIDADE, "Privacy Policy");

        assertEquals("/en/blog/privacy-policy", pagina.caminhoAtual());
    }

    /**
     * Critério 3: "Terms &amp; conditions" abre os termos e condições.
     */
    @Test
    @DisplayName("\"Terms & conditions\" abre os termos e condições")
    void termsAbreTermosECondicoes() {
        pagina.abrirLigacaoDoRodape(UserStory23.TERMOS, "Terms and Conditions");

        assertEquals("/en/blog/terms-conditions", pagina.caminhoAtual());
    }

    /**
     * Critério 4: "Content moderation" abre a política de moderação de conteúdos.
     */
    @Test
    @DisplayName("\"Content moderation\" abre a política de moderação")
    void contentModerationAbrePoliticaDeModeracao() {
        pagina.abrirLigacaoDoRodape(UserStory23.MODERACAO, "Content Moderation Policy");

        assertEquals("/en/blog/content-moderation-policy", pagina.caminhoAtual());
    }
}
