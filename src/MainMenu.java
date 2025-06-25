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
        if(this.options.contains("Create Binder")) {
            this.options.remove("Create Binder");
            this.options.add(this.options.size() - 1, "Manage Binders");
        } else if (this.options.contains("Manage Binders")) {
            this.options.remove("Manage Binders");
            this.options.add(this.options.size() - 1, "Create Binder");
        }
    }

    public void changeDeckOption() {
        if(this.options.contains("Create Deck")) {
            this.options.removeLast();
            this.options.add("Manage Decks");
        } else if(this.options.contains("Manage Decks")) {
            this.options.removeLast();
            this.options.add("Create Deck");
        }
    }

    public void displayMainMenu(){
        for(int i = 0; i < this.numOptions; i++){
            System.out.println("[" + (i+1) + "] " + this.options.get(i));
        }
        System.out.println("[0] Exit");
    }

    public void displayManageCards(){
        System.out.println("[1] View cards");
        System.out.println("[2] Increase card count");
        System.out.println("[3] Decrease card count");
        System.out.println("[0] Back");
    }
    public void displayManageBinders(){
        System.out.println("[1] View binders");
        System.out.println("[2] Create binder");
        System.out.println("[3] Delete binder");
        System.out.println("[4] Add card to binder");
        System.out.println("[0] Back");

    }
    public void displayManageDecks(){
        System.out.println("[1] View decks");
        System.out.println("[2] Create deck");
        System.out.println("[3] Delete deck");
        System.out.println("[4] Add card to deck");
        System.out.println("[0] Back");
    }

    public ArrayList<String> getOptions() {
        return this.options;
    }

    public int getNumOptions() {
        return this.numOptions;
    }
}
