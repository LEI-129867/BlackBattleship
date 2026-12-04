package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory8Page;
import io.qameta.allure.Epic;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.url;

/** Testes da US08: explorar a loja. */
@Epic("E10 Loja")
@Story("US08 Explorar a loja")
class UserStory8SelenideTest extends BaseTest {

    @Test
    @DisplayName("UserStoryTest8 - Explorar a loja")
    void explorarLoja() {
        UserStory8Page p = page(UserStory8Page.class).abrir();
        p.abrirLoja();
        webdriver().shouldHave(url("https://papergames.io/en/shop"));
        for (String c : new String[]{"Coins", "Monsters", "Emojis", "Boosters"}) {
            p.categoria(c).shouldHave(exactText(c));
        }
    }
}
