import com.Controller.MainController;
import com.Model.Binder;
import com.Model.MainMenu;
import com.View.*;

import javax.swing.*;

public class Driver {
    public static void main(String[] args) {
        MainMenu mainMenu = new MainMenu();
        MasterView view = new MasterView();

        //MainController controller = new MainController(view, mainMenu);  //passing frame and main Menu options

        //FOR TESTING UI:

        //AbstractPage page = new CardAddedPage();
        //view.getFrame().setPage(page);
    }
}
