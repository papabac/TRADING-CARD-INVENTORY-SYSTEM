import com.Controller.MasterController;
import com.Model.CardSystem;
import com.View.*;

/**
 * This driver class will run the whole trading card inventory system
 * with Graphical user interface.
 * @author Adrian Bacolod
 * @author JR Santiago
 */
public class DriverGUI {
    public static void main(String[] args) {
        CardSystem model = new CardSystem();
        MasterView view = new MasterView();
        MasterController masterController = new MasterController(model, view);
    }
}