package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object Class do cenário <b>UserStoryTest23 — Consultar as políticas do site</b>.
 *
 * <p><i>Como</i> utilizador, <i>quero</i> consultar a política de privacidade, os termos e a
 * política de moderação, <i>para</i> saber como os meus dados e conteúdos são tratados.</p>
 *
 * <p>As três ligações estão no rodapé da página.</p>
 */
public class UserStory23 extends PaginaBatalhaNaval {

    /** Texto da ligação para a política de privacidade. */
    public static final String PRIVACIDADE = "Privacy";

    /** Texto da ligação para os termos e condições. */
    public static final String TERMOS = "Terms & conditions";

    /** Texto da ligação para a política de moderação de conteúdos. */
    public static final String MODERACAO = "Content moderation";

    /**
     * Cria o Page Object.
     *
     * @param driver driver do Selenium WebDriver já criado
     */
    public UserStory23(WebDriver driver) {
        super(driver);
    }

    /**
     * Indica se o rodapé tem uma ligação com o texto indicado.
     *
     * @param texto texto exato da ligação
     * @return {@code true} se a ligação existe no rodapé
     */
    public boolean rodapeTemLigacao(String texto) {
        return !driver.findElements(ligacaoNoRodape(texto)).isEmpty();
    }

    /**
     * Desce até ao rodapé, clica na ligação indicada e espera pela página de destino.
     *
     * @param texto             texto exato da ligação
     * @param cabecalhoDestino  texto do cabeçalho principal da página de destino
     */
    public void abrirLigacaoDoRodape(String texto, String cabecalhoDestino) {
        deslocarEClicar(ligacaoNoRodape(texto));
        esperarPeloCabecalho(cabecalhoDestino);
    }

    private static By ligacaoNoRodape(String texto) {
        return By.xpath("//footer//a[normalize-space()=" + literalXPath(texto) + "]");
    }
}
