import com.Model.MainMenu;
import com.View.*;

public class Driver {
    public static void main(String[] args) {
        MainMenu mainMenu = new MainMenu();
        MasterView view = new MasterView();

        //MainController controller = new MainController(view, mainMenu);  //passing frame and main Menu options

        //FOR TESTING UI:

        AbstractPage page = new WarningPage("Your input is invalid!");
        view.getFrame().setPage(page);
    }
}
