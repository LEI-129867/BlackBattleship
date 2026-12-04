package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory6Page;
import io.qameta.allure.Epic;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/** Testes da US06: criar um torneio privado. */
@Epic("E6 Classificações e torneios")
@Story("US06 Criar um torneio privado")
class UserStory6SelenideTest extends BaseTest {

    @Test
    @DisplayName("UserStoryTest6 - Criar torneio privado")
    void criarTorneioPrivado() {
        UserStory6Page p = page(UserStory6Page.class).abrir();
        p.clicarCriarTorneio();
        webdriver().shouldHave(urlContaining("/t/create-tournament"));
        p.campoNome().shouldBe(visible);
        p.indicacao().shouldBe(visible);
        p.preencherNome("TorneioTeste129865");
        p.confirmar();
        p.janelaLogin().shouldBe(visible);
    }
}
