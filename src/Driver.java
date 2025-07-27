import com.Model.MainMenu;
import com.View.*;
import com.View.Collection.*;
import com.View.Binder.*;
import com.View.Deck.*;

public class Driver {
    public static void main(String[] args) {
        MainMenu mainMenu = new MainMenu();
        MasterView view = new MasterView();

            //MainController controller = new MainController(view, mainMenu);  //passing frame and main Menu options

        //FOR TESTING UI:

        AbstractPage page = new SuccessfulPage("iuwnuiwenw");
        //((ViewDecksPage)page).displayDecks("sell");
        view.getFrame().setPage(page);
    }
}
