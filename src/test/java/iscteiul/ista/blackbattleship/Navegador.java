package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

/**
 * Cria o browser (Chrome) usado pelos testes de aceitação.
 *
 * <p>Por omissão usa o Google Chrome instalado no sistema. Para usar outro browser
 * compatível (por exemplo o Chromium), indica o executável na propriedade de sistema
 * {@code chrome.bin} ou na variável de ambiente {@code CHROME_BIN}.
 * Para correr sem janela, usa {@code -Dheadless=true}.</p>
 */
public final class Navegador {

    private Navegador() {
    }

    /**
     * Cria um novo ChromeDriver com a janela maximizada.
     *
     * @return driver pronto a usar; deve ser fechado com {@link WebDriver#quit()}
     */
    public static WebDriver criar() {
        ChromeOptions opcoes = new ChromeOptions();

        String executavel = System.getProperty("chrome.bin", System.getenv("CHROME_BIN"));
        if (executavel != null && !executavel.isBlank()) {
            opcoes.setBinary(executavel);
        }
        if (Boolean.getBoolean("headless")) {
            opcoes.addArguments("--headless=new", "--window-size=1920,1080");
        }

        WebDriver driver = new ChromeDriver(opcoes);
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        return driver;
    }
}
