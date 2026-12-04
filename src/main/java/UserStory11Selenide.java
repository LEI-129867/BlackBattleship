import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class em Selenide para a User Story 11.
 */
public class UserStory11Selenide {

    private static final String URL_BATALHA_NAVAL = "https://papergames.io/pt-br/batalha-naval";

    private final SelenideElement botaoJogarRobo = $(".w-100:nth-child(2) > .btn > .front");
    private final SelenideElement botaoGrandeMissil = $(".weapon-button:nth-child(3) > img");
    private final SelenideElement grandeMissilSelecionado = $(".weapon-button:nth-child(3).is-selected");

    /**
     * Abre a página da Batalha Naval e remove overlays bloqueantes.
     */
    public void abrirPaginaBatalhaNaval() {
        open(URL_BATALHA_NAVAL);
        executeJavaScript(
                "const btn = document.querySelector('.fc-cta-consent');" +
                        "if (btn) { btn.click(); }" +
                        "document.querySelectorAll('.fc-dialog-overlay, .fc-consent-root, .cdk-overlay-backdrop').forEach(el => el.remove());"
        );
    }

    /**
     * Inicia uma partida contra o robô.
     */
    public void iniciarPartidaContraRobo() {
        botaoJogarRobo.shouldBe(visible).click();
    }

    /**
     * Seleciona o grande míssil no arsenal.
     */
    public void selecionarGrandeMissil() {
        botaoGrandeMissil.shouldBe(visible).click();
    }

    /**
     * Verifica se o grande míssil ficou marcado com {@code .is-selected}.
     *
     * @return {@code true} se existir na página.
     */
    public boolean isGrandeMissilSelecionado() {
        grandeMissilSelecionado.should(exist);
        return grandeMissilSelecionado.exists();
    }
}