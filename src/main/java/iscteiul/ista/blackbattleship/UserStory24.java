package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object Class do cenário <b>UserStoryTest24 — Consultar o changelog</b>.
 *
 * <p><i>Como</i> jogador, <i>quero</i> ver as alterações recentes ao site, <i>para</i>
 * conhecer as novidades e correções.</p>
 *
 * <p>Na página do changelog, cada entrada é um cabeçalho {@code h2} com o número de versão
 * e a data, por exemplo "6.15.0 (2026-12-01)".</p>
 */
public class UserStory24 extends PaginaBatalhaNaval {

    /** Entradas do changelog (cabeçalhos {@code h2} depois do título "Changelog"). */
    private static final By ENTRADAS = By.xpath("//h1[normalize-space()='Changelog']/following::h2");

    /**
     * Cria o Page Object.
     *
     * @param driver driver do Selenium WebDriver já criado
     */
    public UserStory24(WebDriver driver) {
        super(driver);
    }

    /**
     * Escolhe "Changelog" no menu "Resources" e espera pela página do changelog.
     */
    public void abrirChangelogNoMenuResources() {
        deslocarEClicar(ligacaoNoMenuResources("Changelog"));
        esperarPeloCabecalho("Changelog");
    }

    /**
     * Devolve o título de cada entrada do changelog, da mais recente para a mais antiga.
     *
     * @return títulos das entradas, por exemplo "6.15.0 (2026-12-01)"
     */
    public List<String> entradas() {
        return driver.findElements(ENTRADAS).stream()
                .map(WebElement::getText)
                .map(String::trim)
                .toList();
    }
}
