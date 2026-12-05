package iscteiul.ista.blackbattleship.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;
import static com.codeborne.selenide.ClickOptions.usingJavaScript;

/** Page Object da US03: jogos semelhantes. */
public class UserStory3Page extends BasePage {
    @FindBy(xpath = "//*[contains(text(),'Similar games')]") private SelenideElement seccao;
    @FindBy(css = "a[href*='/connect4']") private SelenideElement connect4;
    @FindBy(css = "a[href*='/gomoku']") private SelenideElement gomoku;
    @FindBy(css = "a[href*='tic-tac-toe']") private SelenideElement ticTacToe;

    @Step("Abrir a página do Battleship")
    public UserStory3Page abrir() { abrirUrl(BATTLESHIP_URL); return this; }

    @Step("Clicar em Connect 4")
    public void clicarConnect4() { connect4.click(usingJavaScript()); }

    public SelenideElement seccao() { return seccao; }
    public SelenideElement connect4() { return connect4; }
    public SelenideElement gomoku() { return gomoku; }
    public SelenideElement ticTacToe() { return ticTacToe; }
}
