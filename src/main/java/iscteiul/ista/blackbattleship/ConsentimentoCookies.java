package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Janela de consentimento de cookies do papergames.io (Google Funding Choices), em
 * Selenium WebDriver.
 *
 * <p>A janela não aparece logo ao abrir a página, mas alguns segundos depois, e tapa o
 * conteúdo. Por isso os Page Objects esperam por ela ao abrir a página
 * ({@link #esperarEAceitar(WebDriver, Duration)}) e clicam sempre através de
 * {@link #clicar(WebDriver, WebElement)}, que a aceita se ela aparecer mais tarde.</p>
 */
public final class ConsentimentoCookies {

    /** Botão que aceita os cookies. */
    private static final By BOTAO_CONSENTIR = By.cssSelector(".fc-cta-consent");

    /** Fundo escuro da janela de consentimento. */
    private static final By FUNDO_DA_JANELA = By.cssSelector(".fc-dialog-overlay");

    /** Tempo que se espera pela janela quando um clique é intercetado. */
    private static final Duration ESPERA_APOS_CLIQUE_INTERCETADO = Duration.ofSeconds(3);

    private ConsentimentoCookies() {
    }

    /**
     * Se a janela de consentimento estiver visível, aceita os cookies e espera que feche.
     * Se não estiver, não espera por ela.
     *
     * @param driver driver do Selenium WebDriver
     */
    public static void aceitarSeVisivel(WebDriver driver) {
        List<WebElement> botoes = driver.findElements(BOTAO_CONSENTIR);
        if (!botoes.isEmpty() && botoes.get(0).isDisplayed()) {
            aceitar(driver, botoes.get(0));
        }
    }

    /**
     * Espera, no máximo o tempo indicado, que a janela de consentimento apareça e, se aparecer,
     * aceita os cookies.
     *
     * @param driver      driver do Selenium WebDriver
     * @param tempoMaximo tempo máximo de espera pela janela
     * @return {@code true} se a janela apareceu e foi aceite
     */
    public static boolean esperarEAceitar(WebDriver driver, Duration tempoMaximo) {
        try {
            WebElement botao = new WebDriverWait(driver, tempoMaximo)
                    .until(ExpectedConditions.visibilityOfElementLocated(BOTAO_CONSENTIR));
            aceitar(driver, botao);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Clica num elemento, aceitando os cookies se a janela de consentimento estiver à frente.
     *
     * <p>Se o clique for intercetado pela janela de consentimento, aceita os cookies e clica
     * outra vez. Se o clique for intercetado por outro motivo, a exceção é propagada.</p>
     *
     * @param driver   driver do Selenium WebDriver
     * @param elemento elemento a clicar
     */
    public static void clicar(WebDriver driver, WebElement elemento) {
        aceitarSeVisivel(driver);
        try {
            elemento.click();
        } catch (ElementClickInterceptedException e) {
            if (!esperarEAceitar(driver, ESPERA_APOS_CLIQUE_INTERCETADO)) {
                throw e;
            }
            elemento.click();
        }
    }

    private static void aceitar(WebDriver driver, WebElement botao) {
        botao.click();
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.invisibilityOfElementLocated(FUNDO_DA_JANELA));
    }
}
