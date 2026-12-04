package iscteiul.ista.blackbattleship.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;
import static com.codeborne.selenide.ClickOptions.usingJavaScript;

/** Page Object da US05: classificação diária. */
public class UserStory5Page extends BasePage {
    @FindBy(xpath = "//*[contains(text(),'Daily leaderboard')]") private SelenideElement titulo;
    @FindBy(xpath = "//*[contains(text(),'Daily leaderboard')]/parent::*") private SelenideElement bloco;
    @FindBy(xpath = "//a[contains(.,'See all')]") private SelenideElement verTudo;

    @Step("Abrir a página do Battleship")
    public UserStory5Page abrir() { abrirUrl(BATTLESHIP_URL); return this; }

    @Step("Clicar em See all")
    public void clicarVerTudo() { verTudo.scrollIntoView(true).click(usingJavaScript()); }

    public SelenideElement titulo() { return titulo; }
    public SelenideElement bloco() { return bloco; }
}
