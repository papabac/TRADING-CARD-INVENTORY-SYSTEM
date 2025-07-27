import com.Controller.MasterController;
import com.Model.CardSystem;
import com.Model.MainMenu;
import com.View.*;

public class Driver {
    public static void main(String[] args) {
        CardSystem model = new CardSystem();
        MasterView view = new MasterView();
        MasterController masterController = new MasterController(model, view);

        //FOR TESTING UI:

        //AbstractPage page = new WarningPage("Your input is invalid!");
        //view.getFrame().setPage(page);
    }
}
