package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

/**
 * Janela de consentimento de cookies do papergames.io (Google Funding Choices).
 *
 * <p>A janela não aparece logo ao abrir a página, mas alguns segundos depois, e tapa o
 * conteúdo. Por isso os Page Objects esperam por ela ao abrir a página
 * ({@link #esperarEAceitar(Duration)}) e clicam sempre através de {@link #clicar(SelenideElement)},
 * que a aceita se ela aparecer mais tarde.</p>
 */
public final class ConsentimentoCookiesSelenide {

    /** Tempo que se espera pela janela quando um clique falha. */
    private static final Duration ESPERA_APOS_CLIQUE_FALHADO = Duration.ofSeconds(3);

    /** Botão que aceita os cookies. */
    private static final SelenideElement BOTAO_CONSENTIR = $(".fc-cta-consent");

    /** Fundo escuro da janela de consentimento. */
    private static final SelenideElement FUNDO_DA_JANELA = $(".fc-dialog-overlay");

    private ConsentimentoCookiesSelenide() {
    }

    /**
     * Se a janela de consentimento estiver visível, aceita os cookies e espera que feche.
     * Se não estiver, não espera por ela.
     */
    public static void aceitarSeVisivel() {
        if (BOTAO_CONSENTIR.isDisplayed()) {
            aceitar();
        }
    }

    /**
     * Espera, no máximo o tempo indicado, que a janela de consentimento apareça e, se aparecer,
     * aceita os cookies.
     *
     * @param tempoMaximo tempo máximo de espera pela janela
     * @return {@code true} se a janela apareceu e foi aceite
     */
    public static boolean esperarEAceitar(Duration tempoMaximo) {
        if (BOTAO_CONSENTIR.is(visible, tempoMaximo)) {
            aceitar();
            return true;
        }
        return false;
    }

    /**
     * Clica num elemento, aceitando os cookies se a janela de consentimento estiver à frente.
     *
     * <p>Se o clique falhar e a janela de consentimento aparecer, aceita os cookies e clica
     * outra vez. Se o clique falhar por outro motivo, o erro é propagado.</p>
     *
     * @param elemento elemento a clicar
     */
    public static void clicar(SelenideElement elemento) {
        aceitarSeVisivel();
        try {
            elemento.click();
        } catch (UIAssertionError e) {
            if (!esperarEAceitar(ESPERA_APOS_CLIQUE_FALHADO)) {
                throw e;
            }
            elemento.click();
        }
    }

    private static void aceitar() {
        BOTAO_CONSENTIR.click();
        FUNDO_DA_JANELA.shouldNotBe(visible, Duration.ofSeconds(15));
    }
}
