package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;

import java.net.URI;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selectors.byLinkText;
import static com.codeborne.selenide.Selenide.$;

/**
 * Page Object Class em Selenide do cenário <b>UserStoryTest22 — Integrar o jogo num site</b>.
 *
 * <p><i>Como</i> programador parceiro, <i>quero</i> saber como integrar o jogo no meu site,
 * <i>para</i> o oferecer aos meus utilizadores.</p>
 *
 * <p>Versão Selenide de {@link UserStory22}. A ligação "Developers" do menu "Resources"
 * abre num separador novo; este Page Object muda para esse separador.</p>
 */
public class UserStory22Selenide extends PaginaBatalhaNavalSelenide {

    private final SelenideElement ligacaoIntegrarJogo = $(byLinkText("Integrate this game"));

    /**
     * Verifica que a página tem a ligação "Integrate this game".
     */
    public void verificarLigacaoIntegrarJogo() {
        ligacaoIntegrarJogo.should(exist, TIMEOUT_PADRAO);
    }

    /**
     * Clica em "Integrate this game" e espera pela página "Games as a Service".
     */
    public void abrirIntegrarJogo() {
        deslocarEClicar(ligacaoIntegrarJogo);
        esperarPeloCabecalho("Games as a Service");
    }

    /**
     * Escolhe "Developers" no menu "Resources" e muda para o separador novo que se abre.
     *
     * <p>O Selenide espera que o separador novo exista antes de mudar para ele.</p>
     */
    public void abrirDevelopersNoMenuResources() {
        int separadoresAntes = WebDriverRunner.getWebDriver().getWindowHandles().size();

        deslocarEClicar(ligacaoNoMenuResources("Developers"));

        Selenide.switchTo().window(separadoresAntes);
        esperarPeloCabecalho("Developer tools");
    }

    /**
     * Devolve o domínio do endereço atual do browser.
     *
     * @return domínio, por exemplo {@code developers.papergames.io}
     */
    public String dominioAtual() {
        return URI.create(WebDriverRunner.url()).getHost();
    }
}
