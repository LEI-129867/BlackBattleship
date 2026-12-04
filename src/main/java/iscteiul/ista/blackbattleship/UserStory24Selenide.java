package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.ElementsCollection;

import java.util.regex.Pattern;

import static com.codeborne.selenide.CollectionCondition.allMatch;
import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$$;

/**
 * Page Object Class em Selenide do cenário <b>UserStoryTest24 — Consultar o changelog</b>.
 *
 * <p><i>Como</i> jogador, <i>quero</i> ver as alterações recentes ao site, <i>para</i>
 * conhecer as novidades e correções.</p>
 *
 * <p>Versão Selenide de {@link UserStory24}. Na página do changelog, cada entrada é um
 * cabeçalho {@code h2} com o número de versão e a data, por exemplo "6.15.0 (2026-12-01)".</p>
 */
public class UserStory24Selenide extends PaginaBatalhaNavalSelenide {

    /** Formato do título de cada entrada: versão e data. */
    private static final Pattern VERSAO_E_DATA = Pattern.compile("\\d+\\.\\d+\\.\\d+ \\(\\d{4}-\\d{2}-\\d{2}\\)");

    private final ElementsCollection entradas = $$(byXpath("//h1[normalize-space()='Changelog']/following::h2"));

    /**
     * Escolhe "Changelog" no menu "Resources" e espera pela página do changelog.
     */
    public void abrirChangelogNoMenuResources() {
        deslocarEClicar(ligacaoNoMenuResources("Changelog"));
        esperarPeloCabecalho("Changelog");
    }

    /**
     * Verifica que o changelog tem entradas e que todas têm número de versão e data.
     */
    public void verificarEntradasComVersaoEData() {
        entradas.shouldHave(sizeGreaterThan(0), TIMEOUT_PADRAO)
                .shouldHave(allMatch("versão e data, por exemplo 6.15.0 (2026-12-01)",
                        entrada -> VERSAO_E_DATA.matcher(entrada.getText().trim()).matches()));
    }
}
