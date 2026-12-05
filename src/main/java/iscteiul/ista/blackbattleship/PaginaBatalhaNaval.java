package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URI;
import java.time.Duration;

/**
 * Page Object base da página da Batalha Naval do
 * <a href="https://papergames.io/en/battleship">papergames.io</a>, para os cenários que
 * consultam o conteúdo da página e navegam a partir dela (US20 a US24).
 *
 * <p>Reúne o que é comum a esses cenários: abrir a página, esperar por um cabeçalho,
 * clicar numa ligação e saber em que endereço o browser está.</p>
 */
public class PaginaBatalhaNaval {

    /** Endereço da página da Batalha Naval. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Driver do Selenium WebDriver que controla o browser. */
    protected final WebDriver driver;

    /** Espera explícita usada nas operações desta página. */
    protected final WebDriverWait espera;

    /**
     * Cria o Page Object.
     *
     * @param driver driver do Selenium WebDriver já criado
     */
    public PaginaBatalhaNaval(WebDriver driver) {
        this.driver = driver;
        this.espera = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Abre a página da Batalha Naval e, se a janela de cookies aparecer, aceita-os.
     */
    public void abrir() {
        driver.get(URL);
        ConsentimentoCookies.esperarEAceitar(driver, Duration.ofSeconds(5));
    }

    /**
     * Devolve o caminho do endereço atual do browser (por exemplo {@code /en/changelog}).
     *
     * @return caminho do endereço atual
     */
    public String caminhoAtual() {
        return URI.create(driver.getCurrentUrl()).getPath();
    }

    /**
     * Devolve o título do separador atual.
     *
     * @return título da página
     */
    public String tituloAtual() {
        return driver.getTitle();
    }

    /**
     * Espera que a página mostre um cabeçalho principal ({@code h1}) com o texto indicado.
     *
     * <p>O site é uma aplicação de página única: ao clicar numa ligação o endereço muda sem
     * recarregar a página, por isso espera-se pelo conteúdo novo.</p>
     *
     * @param texto texto exato do cabeçalho
     */
    public void esperarPeloCabecalho(String texto) {
        espera.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//h1[normalize-space()=" + literalXPath(texto) + "]")));
    }

    /**
     * Localizador de uma ligação do menu lateral "Resources" (Changelog, Developers, …).
     *
     * <p>Há ligações com o mesmo texto no rodapé; este localizador só encontra a do menu.</p>
     *
     * @param texto texto exato da ligação
     * @return localizador XPath da ligação
     */
    protected static By ligacaoNoMenuResources(String texto) {
        return By.xpath("//caption[normalize-space()='Resources']/parent::*//a[normalize-space()="
                + literalXPath(texto) + "]");
    }

    /**
     * Desloca a página até o elemento ficar visível e clica nele, como faria uma pessoa.
     *
     * <p>Se a janela de cookies estiver à frente, aceita-os antes de clicar.</p>
     *
     * @param localizador localizador do elemento
     */
    protected void deslocarEClicar(By localizador) {
        ConsentimentoCookies.aceitarSeVisivel(driver);
        WebElement elemento = espera.until(ExpectedConditions.presenceOfElementLocated(localizador));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", elemento);
        ConsentimentoCookies.clicar(driver, espera.until(ExpectedConditions.elementToBeClickable(elemento)));
    }

    /**
     * Converte um texto num literal XPath, tratando aspas simples.
     *
     * @param texto texto a converter
     * @return literal XPath equivalente
     */
    protected static String literalXPath(String texto) {
        if (!texto.contains("'")) {
            return "'" + texto + "'";
        }
        return "concat('" + texto.replace("'", "', \"'\", '") + "')";
    }
}
