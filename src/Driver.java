import com.Controller.MasterController;
import com.Model.CardSystem;
import com.View.*;

/**
 * This driver class will run the whole trading card inventory system
 * @author Adrian Bacolod
 * @author JR Santiago
 */

public class Driver {

    /**
     * This function will run the whole trading card inventory
     * through the master controller and creates a new card system
     * and master view
     *
     */
    public static void main(String[] args) {
        CardSystem model = new CardSystem();
        MasterView view = new MasterView();
        MasterController masterController = new MasterController(model, view);

        //FOR TESTING UI:

        //AbstractPage page = new WarningPage("Your input is invalid!");
        //view.getFrame().setPage(page);
    }
}
