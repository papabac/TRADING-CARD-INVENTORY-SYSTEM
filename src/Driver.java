import com.Controller.MainMenu;
import com.View.*;

public class Driver {
    public static void main(String[] args) {
        //BackgroundGUI gui = new BackgroundGUI();
        MainMenu mainMenu = new MainMenu();

        MainMenuPage mainMenuPage = new MainMenuPage(mainMenu.getOptions());

        mainMenu.addManageCardsOption();
        mainMenu.changeBinderOption();
        mainMenu.changeDeckOption();

        mainMenuPage.setButtons(mainMenu.getOptions());
    }
}
