import java.util.ArrayList;

public class MainMenu {
    private ArrayList<String> options;
    private int numOptions;

    public MainMenu() {
        this.options = new ArrayList<String>();
        this.options.add("Add Card");
        this.options.add("Create Binder");
        this.options.add("Create Deck");
        this.numOptions = 3;
    }

    public void addManageCardsOption() {
        this.options.add(1,"Manage Cards");
        this.numOptions++;
    }

    public void changeBinderOption() {
        this.options.remove("Create Binder");
        this.options.add(this.options.size() - 2, "Manage Binders");
    }

    public void changeDeckOption() {
        this.options.removeLast();
        this.options.add("Manage Decks");
    }

    public ArrayList<String> getOptions() {
        return this.options;
    }

    public int getNumOptions() {
        return this.numOptions;
    }
}
