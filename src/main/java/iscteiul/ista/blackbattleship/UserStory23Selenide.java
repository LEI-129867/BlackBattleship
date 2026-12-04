package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

/**
 * Page Object Class em Selenide do cenário <b>UserStoryTest23 — Consultar as políticas
 * do site</b>.
 *
 * <p><i>Como</i> utilizador, <i>quero</i> consultar a política de privacidade, os termos e a
 * política de moderação, <i>para</i> saber como os meus dados e conteúdos são tratados.</p>
 *
 * <p>Versão Selenide de {@link UserStory23}. As três ligações estão no rodapé da página.</p>
 */
public class UserStory23Selenide extends PaginaBatalhaNavalSelenide {

    /** Texto da ligação para a política de privacidade. */
    public static final String PRIVACIDADE = "Privacy";

    /** Texto da ligação para os termos e condições. */
    public static final String TERMOS = "Terms & conditions";

    /** Texto da ligação para a política de moderação de conteúdos. */
    public static final String MODERACAO = "Content moderation";

    /**
     * Verifica que o rodapé tem uma ligação com o texto indicado.
     *
     * @param texto texto exato da ligação
     */
    public void verificarLigacaoNoRodape(String texto) {
        ligacaoNoRodape(texto).should(exist, TIMEOUT_PADRAO);
    }

    /**
     * Desce até ao rodapé, clica na ligação indicada e espera pela página de destino.
     *
     * @param texto            texto exato da ligação
     * @param cabecalhoDestino texto do cabeçalho principal da página de destino
     */
    public void abrirLigacaoDoRodape(String texto, String cabecalhoDestino) {
        deslocarEClicar(ligacaoNoRodape(texto));
        esperarPeloCabecalho(cabecalhoDestino);
    }

    private static SelenideElement ligacaoNoRodape(String texto) {
        return $(byXpath("//footer//a[normalize-space()=" + literalXPath(texto) + "]"));
    }
}
