package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.net.URI;
import java.util.Set;

/**
 * Page Object Class do cenário <b>UserStoryTest22 — Integrar o jogo num site</b>.
 *
 * <p><i>Como</i> programador parceiro, <i>quero</i> saber como integrar o jogo no meu site,
 * <i>para</i> o oferecer aos meus utilizadores.</p>
 *
 * <p>A ligação "Developers" do menu "Resources" abre num separador novo; este Page Object
 * muda o driver para esse separador.</p>
 */
public class UserStory22 extends PaginaBatalhaNaval {

    /** Ligação "Integrate this game" da página da Batalha Naval. */
    private static final By LIGACAO_INTEGRAR_JOGO = By.linkText("Integrate this game");

    /**
     * Cria o Page Object.
     *
     * @param driver driver do Selenium WebDriver já criado
     */
    public UserStory22(WebDriver driver) {
        super(driver);
    }

    /**
     * Indica se a página tem a ligação "Integrate this game".
     *
     * @return {@code true} se a ligação existe
     */
    public boolean temLigacaoIntegrarJogo() {
        return !driver.findElements(LIGACAO_INTEGRAR_JOGO).isEmpty();
    }

    /**
     * Clica em "Integrate this game" e espera pela página "Games as a Service".
     */
    public void abrirIntegrarJogo() {
        deslocarEClicar(LIGACAO_INTEGRAR_JOGO);
        esperarPeloCabecalho("Games as a Service");
    }

    /**
     * Escolhe "Developers" no menu "Resources" e muda para o separador novo que se abre.
     */
    public void abrirDevelopersNoMenuResources() {
        String separadorOriginal = driver.getWindowHandle();
        Set<String> separadoresAntes = driver.getWindowHandles();

        deslocarEClicar(ligacaoNoMenuResources("Developers"));

        espera.until(ExpectedConditions.numberOfWindowsToBe(separadoresAntes.size() + 1));
        for (String separador : driver.getWindowHandles()) {
            if (!separadoresAntes.contains(separador)) {
                driver.switchTo().window(separador);
                break;
            }
        }
        if (driver.getWindowHandle().equals(separadorOriginal)) {
            throw new IllegalStateException("Não se abriu um separador novo");
        }
        espera.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//h1[normalize-space()='Developer tools']")));
    }

    /**
     * Devolve o domínio do endereço atual do browser.
     *
     * @return domínio, por exemplo {@code developers.papergames.io}
     */
    public String dominioAtual() {
        return URI.create(driver.getCurrentUrl()).getHost();
    }
}
