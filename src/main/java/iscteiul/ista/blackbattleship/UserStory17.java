package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object Class do cenário <b>UserStoryTest17 — Ver as grelhas e a frota</b>.
 *
 * <p><i>Como</i> jogador, <i>quero</i> ver a minha grelha com a frota e a grelha do adversário,
 * <i>para</i> saber o que defendo e onde posso disparar.</p>
 *
 * <p>Contém as operações sobre as duas grelhas da partida contra o robô, usando localizadores
 * CSS. O início da partida é herdado de {@link PartidaContraRobo}.</p>
 */
public class UserStory17 extends PartidaContraRobo {

    /** Cabeçalho da minha grelha ("Your boats"). */
    private static final By CABECALHO_MINHA_GRELHA = By.cssSelector(".current-player .header");

    /** Casas da minha grelha. */
    private static final By CASAS_MINHA_GRELHA = By.cssSelector(".current-player table.table-board td");

    /** Casas da grelha do robô. */
    private static final By CASAS_GRELHA_ADVERSARIO = By.cssSelector(".opponent table.table-board td");

    /** Casas da minha grelha ocupadas por navios. */
    private static final By NAVIOS_MINHA_GRELHA = By.cssSelector(".current-player .ship-cell");

    /** Casas da grelha do robô onde se vê um navio. */
    private static final By NAVIOS_GRELHA_ADVERSARIO = By.cssSelector(".opponent .ship-cell");

    /**
     * Cria o Page Object.
     *
     * @param driver driver do Selenium WebDriver já criado
     */
    public UserStory17(WebDriver driver) {
        super(driver);
    }

    /**
     * Devolve o texto do cabeçalho da minha grelha.
     *
     * @return texto do cabeçalho, por exemplo "Your boats"
     */
    public String cabecalhoDaMinhaGrelha() {
        return espera.until(ExpectedConditions.visibilityOfElementLocated(CABECALHO_MINHA_GRELHA))
                .getText().trim();
    }

    /**
     * Conta as casas da minha grelha.
     *
     * @return número de casas (deve ser 10 × 10 = 100)
     */
    public int numeroDeCasasDaMinhaGrelha() {
        return driver.findElements(CASAS_MINHA_GRELHA).size();
    }

    /**
     * Conta as casas da grelha do robô.
     *
     * @return número de casas (deve ser 10 × 10 = 100)
     */
    public int numeroDeCasasDaGrelhaDoAdversario() {
        return driver.findElements(CASAS_GRELHA_ADVERSARIO).size();
    }

    /**
     * Conta as casas da minha grelha ocupadas pela frota.
     *
     * @return número de casas ocupadas (deve ser 5 + 4 + 3 + 3 + 2 = 17)
     */
    public int numeroDeCasasOcupadasPelaMinhaFrota() {
        return driver.findElements(NAVIOS_MINHA_GRELHA).size();
    }

    /**
     * Conta as casas da grelha do robô em que se vê um navio.
     *
     * @return número de casas com navio visível (deve ser 0 no início da partida)
     */
    public int numeroDeNaviosVisiveisDoAdversario() {
        return driver.findElements(NAVIOS_GRELHA_ADVERSARIO).size();
    }
}
