package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

/**
 * Page Object Class em Selenide do cenário <b>UserStoryTest17 — Ver as grelhas e a frota</b>.
 *
 * <p><i>Como</i> jogador, <i>quero</i> ver a minha grelha com a frota e a grelha do adversário,
 * <i>para</i> saber o que defendo e onde posso disparar.</p>
 *
 * <p>Versão Selenide de {@link UserStory17}. O início da partida é herdado de
 * {@link PartidaContraRoboSelenide}.</p>
 */
public class UserStory17Selenide extends PartidaContraRoboSelenide {

    /** Número de casas de uma grelha (10 × 10). */
    private static final int CASAS_POR_GRELHA = 100;

    /** Casas ocupadas pela frota: 5 + 4 + 3 + 3 + 2. */
    private static final int CASAS_DA_FROTA = 17;

    private final SelenideElement cabecalhoMinhaGrelha = $(".current-player .header");
    private final ElementsCollection casasMinhaGrelha = $$(".current-player table.table-board td");
    private final ElementsCollection casasGrelhaAdversario = $$(".opponent table.table-board td");
    private final ElementsCollection naviosMinhaGrelha = $$(".current-player .ship-cell");
    private final ElementsCollection naviosGrelhaAdversario = $$(".opponent .ship-cell");

    /**
     * Verifica que a minha grelha tem o cabeçalho "Your boats".
     */
    public void verificarCabecalhoDaMinhaGrelha() {
        cabecalhoMinhaGrelha.shouldBe(visible, TIMEOUT_PADRAO).shouldHave(exactText("Your boats"));
    }

    /**
     * Verifica que a minha grelha e a do robô têm 10 × 10 casas cada.
     */
    public void verificarGrelhasCom100Casas() {
        casasMinhaGrelha.shouldHave(size(CASAS_POR_GRELHA));
        casasGrelhaAdversario.shouldHave(size(CASAS_POR_GRELHA));
    }

    /**
     * Verifica que a minha frota ocupa 17 casas da minha grelha.
     */
    public void verificarFrotaOcupa17Casas() {
        naviosMinhaGrelha.shouldHave(size(CASAS_DA_FROTA));
    }

    /**
     * Verifica que nenhum navio do robô está visível na grelha dele.
     */
    public void verificarNaviosDoAdversarioEscondidos() {
        naviosGrelhaAdversario.shouldHave(size(0));
    }
}
