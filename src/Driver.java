import com.Controller.MainController;
import com.Controller.MainMenu;
import com.View.*;

public class Driver {
    public static void main(String[] args) {
        MainMenu mainMenu = new MainMenu();
        MainMenuPage mainMenuView = new MainMenuPage(mainMenu.getOptions());
        MainController controller = new MainController(mainMenuView, mainMenu);
    }
}
