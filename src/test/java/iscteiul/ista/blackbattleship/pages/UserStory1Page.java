package iscteiul.ista.blackbattleship.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

/** Page Object da US01: página do jogo. */
public class UserStory1Page extends BasePage {
    @FindBy(css = "h1") private SelenideElement cabecalho;
    @FindBy(xpath = "//*[contains(text(),'First to sink all opponent ships wins')]") private SelenideElement subtitulo;
    @FindBy(xpath = "//*[(self::button or self::a)][contains(.,'Play with a friend')]") private SelenideElement jogarAmigo;
    @FindBy(xpath = "//*[(self::button or self::a)][contains(.,'Play vs robot')]") private SelenideElement jogarRobot;
    @FindBy(xpath = "//*[(self::button or self::a)][contains(.,'Create tournament')]") private SelenideElement criarTorneio;
    @FindBy(xpath = "//*[(self::button or self::a)][contains(.,'Play online with a random player')]") private SelenideElement jogarAleatorio;

    @Step("Abrir a página do Battleship")
    public UserStory1Page abrir() { abrirUrl(BATTLESHIP_URL); return this; }

    public SelenideElement cabecalho() { return cabecalho; }
    public SelenideElement subtitulo() { return subtitulo; }
    public SelenideElement jogarAmigo() { return jogarAmigo; }
    public SelenideElement jogarRobot() { return jogarRobot; }
    public SelenideElement criarTorneio() { return criarTorneio; }
    public SelenideElement jogarAleatorio() { return jogarAleatorio; }
}
