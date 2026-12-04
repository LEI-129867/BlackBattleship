import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class em Selenide para a User Story 11.
 * Encapsula os localizadores e interações de seleção do grande míssil
 * no arsenal durante uma partida de Batalha Naval.
 */
public class UserStory11Selenide {

    private static final String URL_BATALHA_NAVAL = "https://papergames.io/pt-br/batalha-naval";

    private final SelenideElement botaoJogarRobo = $(".w-100:nth-child(2) > .btn > .front");
    private final SelenideElement botaoGrandeMissil = $(".weapon-button:nth-child(3) > img");
    private final SelenideElement grandeMissilSelecionado = $(".weapon-button:nth-child(3).is-selected");

    /**
     * Abre a página da Batalha Naval no navegador gerido pelo Selenide.
     */
    public void abrirPaginaBatalhaNaval() {
        open(URL_BATALHA_NAVAL);
    }

    /**
     * Aguarda que o botão de iniciar partida contra o robô esteja visível e clica nele.
     */
    public void iniciarPartidaContraRobo() {
        botaoJogarRobo.shouldBe(visible).click();
    }

    /**
     * Aguarda que o grande míssil esteja visível no arsenal e clica para o selecionar.
     */
    public void selecionarGrandeMissil() {
        botaoGrandeMissil.shouldBe(visible).click();
    }

    /**
     * Verifica se o grande míssil se encontra marcado como arma ativa ({@code .is-selected}).
     *
     * @return {@code true} se o elemento da arma selecionada existir na página.
     */
    public boolean isGrandeMissilSelecionado() {
        grandeMissilSelecionado.should(exist);
        return grandeMissilSelecionado.exists();
    }
}