package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.net.URI;
import java.util.List;

/**
 * Page Object Class do cenário <b>UserStoryTest21 — Instalar a app móvel</b>.
 *
 * <p><i>Como</i> jogador, <i>quero</i> encontrar as apps oficiais, <i>para</i> jogar
 * no telemóvel.</p>
 *
 * <p>Os emblemas das lojas são imagens dentro de ligações. Os testes não clicam nelas,
 * para não sair para as lojas externas: inspecionam o endereço de destino.</p>
 */
public class UserStory21 extends PaginaBatalhaNaval {

    /** Texto alternativo do emblema da Google Play Store. */
    public static final String EMBLEMA_PLAY_STORE = "Get it on Playstore";

    /** Texto alternativo do emblema da Apple App Store. */
    public static final String EMBLEMA_APP_STORE = "Get it on the AppStore";

    /**
     * Cria o Page Object.
     *
     * @param driver driver do Selenium WebDriver já criado
     */
    public UserStory21(WebDriver driver) {
        super(driver);
    }

    /**
     * Indica se o emblema com o texto alternativo indicado está visível na página.
     *
     * @param textoAlternativo texto alternativo da imagem do emblema
     * @return {@code true} se o emblema existe e está visível
     */
    public boolean emblemaEstaVisivel(String textoAlternativo) {
        List<WebElement> emblemas = driver.findElements(localizadorEmblema(textoAlternativo));
        return !emblemas.isEmpty() && emblemas.get(0).isDisplayed();
    }

    /**
     * Devolve o endereço de destino da ligação que contém o emblema.
     *
     * @param textoAlternativo texto alternativo da imagem do emblema
     * @return endereço para onde o emblema aponta
     */
    public URI destinoDoEmblema(String textoAlternativo) {
        WebElement ligacao = driver.findElement(
                By.xpath("//img[@alt=" + literalXPath(textoAlternativo) + "]/ancestor::a[1]"));
        return URI.create(ligacao.getDomProperty("href"));
    }

    private static By localizadorEmblema(String textoAlternativo) {
        return By.cssSelector("img[alt='" + textoAlternativo + "']");
    }
}
