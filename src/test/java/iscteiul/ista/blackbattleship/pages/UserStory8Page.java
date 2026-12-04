package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Classe Page Object correspondente ao cenário {@code UserStoryTest8} do
 * projeto {@code TestSuite_129865} na aplicação {@code papergames.io}.
 * Encapsula os localizadores e interações para abrir a loja e consultar as
 * categorias de itens disponíveis.
 */
public class UserStory8 {

    /**
     * URL da página principal do jogo Battleship.
     */
    public static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    /**
     * Categoria de itens esperada na loja: {@code Coins}.
     */
    public static final String CATEGORIA_COINS = "Coins";

    /**
     * Categoria de itens esperada na loja: {@code Monsters}.
     */
    public static final String CATEGORIA_MONSTERS = "Monsters";

    /**
     * Categoria de itens esperada na loja: {@code Emojis}.
     */
    public static final String CATEGORIA_EMOJIS = "Emojis";

    /**
     * Categoria de itens esperada na loja: {@code Boosters}.
     */
    public static final String CATEGORIA_BOOSTERS = "Boosters";

    private static final By OPCAO_SHOP_MENU =
            By.xpath("//span[contains(.,'Shop')]");
    private static final By TITULO_COINS =
            By.xpath("//div[contains(@class,'product-selector')]//h3[contains(.,'Coins')]");
    private static final By TITULO_MONSTERS =
            By.xpath("//div[contains(@class,'product-selector')]//h3[contains(.,'Monsters')]");
    private static final By TITULO_EMOJIS =
            By.xpath("//div[contains(@class,'product-selector')]//h3[contains(.,'Emojis')]");
    private static final By TITULO_BOOSTERS =
            By.xpath("//div[contains(@class,'product-selector')]//h3[contains(.,'Boosters')]");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Constrói a instância da página-objeto com o {@link WebDriver} ativo.
     *
     * @param driver instância do WebDriver usada para controlar o navegador
     */
    public UserStory8(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página do jogo Battleship e aguarda que o corpo da página esteja
     * visível.
     */
    public void abrirPaginaBattleship() {
        driver.get(BATTLESHIP_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
    }

    /**
     * Clica na opção {@code Shop} do menu e aguarda que o URL da loja seja
     * carregado.
     */
    public void abrirLojaPeloMenu() {
        WebElement opcaoShop = wait.until(
                ExpectedConditions.elementToBeClickable(OPCAO_SHOP_MENU)
        );
        opcaoShop.click();
        wait.until(ExpectedConditions.urlContains("/en/shop"));
    }

    /**
     * Obtém o texto visível da categoria {@code Coins} na loja.
     *
     * @return texto da categoria {@code Coins}
     */
    public String obterTextoCoins() {
        return obterTextoElemento(TITULO_COINS);
    }

    /**
     * Obtém o texto visível da categoria {@code Monsters} na loja.
     *
     * @return texto da categoria {@code Monsters}
     */
    public String obterTextoMonsters() {
        return obterTextoElemento(TITULO_MONSTERS);
    }

    /**
     * Obtém o texto visível da categoria {@code Emojis} na loja.
     *
     * @return texto da categoria {@code Emojis}
     */
    public String obterTextoEmojis() {
        return obterTextoElemento(TITULO_EMOJIS);
    }

    /**
     * Obtém o texto visível da categoria {@code Boosters} na loja.
     *
     * @return texto da categoria {@code Boosters}
     */
    public String obterTextoBoosters() {
        return obterTextoElemento(TITULO_BOOSTERS);
    }

    private String obterTextoElemento(By localizador) {
        WebElement elemento = wait.until(
                ExpectedConditions.visibilityOfElementLocated(localizador)
        );
        return elemento.getText().trim();
    }
}