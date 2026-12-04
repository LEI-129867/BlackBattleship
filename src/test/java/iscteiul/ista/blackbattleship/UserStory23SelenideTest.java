package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Classe de teste JUnit 5, em Selenide, do cenário <b>UserStoryTest23 — Consultar as
 * políticas do site</b>.
 *
 * <p>Testes de aceitação (caixa-preta) aos critérios da US23 do product backlog, usando os
 * métodos do Page Object {@link UserStory23Selenide}.</p>
 */
@Epic("Test suite 129888 — Selenide")
@Feature("US23 — Consultar as políticas do site")
@DisplayName("US23 (Selenide) — Consultar as políticas do site")
class UserStory23SelenideTest {

    private UserStory23Selenide pagina;

    /**
     * Configura o Selenide e abre a página da Batalha Naval.
     */
    @BeforeEach
    void setUp() {
        ConfiguracaoSelenide.aplicar();
        pagina = new UserStory23Selenide();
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
     * Critério 1: o rodapé tem as ligações "Privacy", "Terms &amp; conditions" e
     * "Content moderation".
     */
    @Test
    @DisplayName("O rodapé tem as três ligações das políticas")
    void rodapeTemAsTresLigacoes() {
        pagina.verificarLigacaoNoRodape(UserStory23Selenide.PRIVACIDADE);
        pagina.verificarLigacaoNoRodape(UserStory23Selenide.TERMOS);
        pagina.verificarLigacaoNoRodape(UserStory23Selenide.MODERACAO);
    }

    /**
     * Critério 2: "Privacy" abre a política de privacidade.
     */
    @Test
    @DisplayName("\"Privacy\" abre a política de privacidade")
    void privacyAbrePoliticaDePrivacidade() {
        pagina.abrirLigacaoDoRodape(UserStory23Selenide.PRIVACIDADE, "Privacy Policy");

        assertEquals("/en/blog/privacy-policy", pagina.caminhoAtual());
    }

    /**
     * Critério 3: "Terms &amp; conditions" abre os termos e condições.
     */
    @Test
    @DisplayName("\"Terms & conditions\" abre os termos e condições")
    void termsAbreTermosECondicoes() {
        pagina.abrirLigacaoDoRodape(UserStory23Selenide.TERMOS, "Terms and Conditions");

        assertEquals("/en/blog/terms-conditions", pagina.caminhoAtual());
    }

    /**
     * Critério 4: "Content moderation" abre a política de moderação de conteúdos.
     */
    @Test
    @DisplayName("\"Content moderation\" abre a política de moderação")
    void contentModerationAbrePoliticaDeModeracao() {
        pagina.abrirLigacaoDoRodape(UserStory23Selenide.MODERACAO, "Content Moderation Policy");

        assertEquals("/en/blog/content-moderation-policy", pagina.caminhoAtual());
    }
}
