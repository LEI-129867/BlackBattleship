package iscteiul.ista.blackbattleship.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

/** Page Object da US07: regras do jogo. */
public class UserStory7Page extends BasePage {
    @FindBy(xpath = "//h2[contains(.,'Rules of Battleship game online')]") private SelenideElement regras;
    @FindBy(xpath = "//*[contains(text(),'Gifts')]") private SelenideElement gifts;
    @FindBy(xpath = "//*[contains(text(),'Weapons')]") private SelenideElement weapons;

    @Step("Abrir a página do Battleship")
    public UserStory7Page abrir() { abrirUrl(BATTLESHIP_URL); return this; }

    public SelenideElement regras() { return regras; }
    public SelenideElement gifts() { return gifts; }
    public SelenideElement weapons() { return weapons; }
}
