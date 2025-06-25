import com.inventory.*;

public class Main {


    public static void main(String[] args) {
        int mainMenuOption;
        Input input = new Input();
        CardCollection cardCollection = new CardCollection();
        BinderCollection binderCollection = new BinderCollection();
        DeckCollection deckCollection = new DeckCollection();
        MainMenu mainMenu = new MainMenu();

        do {
            mainMenuOption = input.inputOption(mainMenu.getNumOptions());
            if(mainMenu.getOptions().get(mainMenuOption).equals("Add Card")){

            }

        } while(mainMenuOption != 0);

        input.closeScanner();
    }
}
