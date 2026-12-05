package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.SelenideElement;

import java.net.URI;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;

/**
 * Page Object Class em Selenide do cenário <b>UserStoryTest21 — Instalar a app móvel</b>.
 *
 * <p><i>Como</i> jogador, <i>quero</i> encontrar as apps oficiais, <i>para</i> jogar
 * no telemóvel.</p>
 *
 * <p>Versão Selenide de {@link UserStory21}. Os testes não clicam nos emblemas das lojas,
 * para não sair para as lojas externas: inspecionam o endereço de destino.</p>
 */
public class UserStory21Selenide extends PaginaBatalhaNavalSelenide {

    /** Texto alternativo do emblema da Google Play Store. */
    public static final String EMBLEMA_PLAY_STORE = "Get it on Playstore";

    /** Texto alternativo do emblema da Apple App Store. */
    public static final String EMBLEMA_APP_STORE = "Get it on the AppStore";

    /**
     * Verifica que o emblema com o texto alternativo indicado está visível na página.
     *
     * @param textoAlternativo texto alternativo da imagem do emblema
     */
    public void verificarEmblemaVisivel(String textoAlternativo) {
        emblema(textoAlternativo).shouldBe(visible, TIMEOUT_PADRAO);
    }

    /**
     * Devolve o endereço de destino da ligação que contém o emblema.
     *
     * @param textoAlternativo texto alternativo da imagem do emblema
     * @return endereço para onde o emblema aponta
     */
    public URI destinoDoEmblema(String textoAlternativo) {
        return URI.create(emblema(textoAlternativo).$(byXpath("ancestor::a[1]")).getDomProperty("href"));
    }

    private static SelenideElement emblema(String textoAlternativo) {
        return $("img[alt='" + textoAlternativo + "']");
    }
}
