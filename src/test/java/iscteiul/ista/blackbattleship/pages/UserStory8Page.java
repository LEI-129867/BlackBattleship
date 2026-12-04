package iscteiul.ista.blackbattleship.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

/** Page Object da US08: loja. */
public class UserStory8Page extends BasePage {
    @FindBy(xpath = "//span[contains(.,'Shop')]") private SelenideElement menuShop;

    @Step("Abrir a página do Battleship")
    public UserStory8Page abrir() { abrirUrl(BATTLESHIP_URL); return this; }

    @Step("Escolher Shop no menu")
    public void abrirLoja() { menuShop.shouldBe(visible).click(); }

    /** Título (h3) da categoria da loja com o nome indicado. */
    public SelenideElement categoria(String nome) {
        return $x("//div[contains(@class,'product-selector')]//h3[contains(.,'" + nome + "')]");
    }
}
