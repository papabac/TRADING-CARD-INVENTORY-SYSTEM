import java.util.ArrayList;
import com.View.*;

public class Driver {
    public static void main(String[] args) {
        //BackgroundGUI gui = new BackgroundGUI();
        ArrayList<String> options = new ArrayList<>();

        options.add("Add Cards");
        options.add("Create Binder");
        options.add("Create Deck");

        MainMenuGUI mainMenuGUI = new MainMenuGUI(options);

        options.add(1, "Manage Cards");
        mainMenuGUI.setButtons(options);
    }
}
