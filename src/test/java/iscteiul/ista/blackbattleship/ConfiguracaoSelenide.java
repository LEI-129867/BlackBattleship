package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;

/**
 * Configuração do Selenide comum aos testes de aceitação da test suite 129888 (US17 a US24).
 *
 * <p>Usa o Chrome, com o tamanho de janela e o tempo de espera das outras suites Selenide do
 * projeto, e regista o Allure para que cada passo do Selenide apareça no relatório
 * (com uma captura de ecrã quando um teste falha).</p>
 *
 * <p>Para usar outro browser compatível (por exemplo o Chromium), indica o executável na
 * propriedade de sistema {@code chrome.bin} ou na variável de ambiente {@code CHROME_BIN}.
 * Para correr sem janela, usa {@code -Dheadless=true}.</p>
 */
public final class ConfiguracaoSelenide {

    /** Nome com que o Allure fica registado no Selenide. */
    private static final String OUVINTE_ALLURE = "AllureSelenide";

    private ConfiguracaoSelenide() {
    }

    /**
     * Aplica a configuração. Deve ser chamado antes de cada teste.
     */
    public static void aplicar() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1710x1073";
        Configuration.timeout = 15000;
        Configuration.pageLoadTimeout = 30000;
        Configuration.headless = Boolean.getBoolean("headless");

        String executavel = System.getProperty("chrome.bin", System.getenv("CHROME_BIN"));
        if (executavel != null && !executavel.isBlank()) {
            Configuration.browserBinary = executavel;
        }

        if (!SelenideLogger.hasListener(OUVINTE_ALLURE)) {
            SelenideLogger.addListener(OUVINTE_ALLURE,
                    new AllureSelenide().screenshots(true).savePageSource(false));
        }
    }
}
