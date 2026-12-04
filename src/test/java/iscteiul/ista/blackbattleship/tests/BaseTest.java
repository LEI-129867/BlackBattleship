package iscteiul.ista.blackbattleship.tests;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.selenide.AllureSelenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/** Configuração comum (Selenide + Allure) das classes de teste. */
abstract class BaseTest {

    @BeforeAll
    static void configurar() {
        org.openqa.selenium.chrome.ChromeOptions o = new org.openqa.selenium.chrome.ChromeOptions();
        o.addArguments("--disable-gpu", "--disable-dev-shm-usage", "--no-sandbox",
                "--remote-allow-origins=*", "--disable-extensions");
        Configuration.browserCapabilities = o;
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10000;
        Configuration.pageLoadStrategy = "eager";
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide().screenshots(true));
    }

    @AfterEach
    void fechar() {
        closeWebDriver();
    }
}
