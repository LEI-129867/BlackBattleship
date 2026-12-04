package iscteiul.ista.blackbattleship.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

/** Page Object da US06: criar torneio privado. */
public class UserStory6Page extends BasePage {
    @FindBy(css = ".position-relative > .front") private SelenideElement criarTorneio;
    @FindBy(id = "tf-name") private SelenideElement campoNome;
    @FindBy(xpath = "//*[contains(text(),'This is what your friends will see')]") private SelenideElement indicacao;
    @FindBy(css = ".btn-secondary") private SelenideElement confirmar;
    @FindBy(xpath = "//button[contains(.,'Copy')]") private SelenideElement botaoCopiar;
    @FindBy(xpath = "//*[contains(text(),'Welcome back')]") private SelenideElement janelaLogin;

    @Step("Abrir a página do Battleship")
    public UserStory6Page abrir() { abrirUrl(BATTLESHIP_URL); return this; }

    @Step("Clicar em Create tournament")
    public void clicarCriarTorneio() { criarTorneio.shouldBe(visible).scrollIntoView(true).click(); }

    @Step("Preencher o nome do torneio: {nome}")
    public void preencherNome(String nome) { campoNome.shouldBe(visible).setValue(nome); }

    @Step("Confirmar a criação")
    public void confirmar() { confirmar.shouldBe(visible).click(); }

    public SelenideElement campoNome() { return campoNome; }
    public SelenideElement indicacao() { return indicacao; }
    public SelenideElement janelaLogin() { return janelaLogin; }
}
