
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Class em Selenide para a User Story 9.
 * Encapsula os localizadores e interações da partida de Batalha Naval contra o robô
 * e a seleção de célula na grelha, seguindo o padrão Page Object Model.
 */
public class UserStory9Selenide {

    private static final String URL_BATALHA_NAVAL = "https://papergames.io/pt-br/batalha-naval";

    private final SelenideElement botaoJogarRobo = $(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final SelenideElement celulaGrelha = $("svg.intersection");
    private final SelenideElement alvoCelula = $(".target");

    /**
     * Abre a página da Batalha Naval no navegador gerido pelo Selenide.
     */
    public void abrirPaginaBatalhaNaval() {
        open(URL_BATALHA_NAVAL);
    }

    /**
     * Aguarda que o botão de jogar contra o robô esteja visível e clica para iniciar a partida.
     */
    public void clicarJogarContraRobo() {
        botaoJogarRobo.shouldBe(visible).click();
    }

    /**
     * Aguarda que a grelha do jogo esteja visível e seleciona a célula alvo.
     *
     * @return {@code true} se a célula da grelha estiver visível após a seleção.
     */
    public boolean selecionarCelulaGrelha() {
        celulaGrelha.shouldBe(visible).click();
        return celulaGrelha.is(visible);
    }

    /**
     * Efetua o disparo na célula caso o marcador de alvo exista na página.
     */
    public void dispararTiroSeAlvoVisivel() {
        if (alvoCelula.exists()) {
            alvoCelula.shouldBe(visible).click();
        }
    }

    /**
     * Confirma que a grelha continua presente no DOM da página.
     */
    public void verificarGrelhaPresente() {
        celulaGrelha.should(exist);
    }
}