package iscteiul.ista.blackbattleship.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.ClickOptions.usingJavaScript;

/** Page Object da US02: navegação pelo menu. */
public class UserStory2Page extends BasePage {
    @FindBy(xpath = "//span[contains(.,'Battleship')]") private SelenideElement menuBattleship;
    @FindBy(xpath = "//span[contains(.,'Home')]") private SelenideElement menuHome;

    @Step("Abrir a página inicial")
    public UserStory2Page abrirHome() { abrirUrl(HOME_URL); return this; }

    @Step("Escolher Battleship no menu")
    public void irParaBattleship() { menuBattleship.shouldBe(visible).click(usingJavaScript()); }

    @Step("Escolher Home no menu")
    public void irParaHome() { menuHome.shouldBe(visible).click(usingJavaScript()); }
}
