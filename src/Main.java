import com.inventory.*;

public class Main {
    public static void main(String[] args) {
        int mainMenuOption;
        Input input = new Input();
        CardCollection cardCollection = new CardCollection();
        BinderCollection binderCollection = new BinderCollection();
        DeckCollection deckCollection = new DeckCollection();
        Display display = new Display();
        MainMenu mainMenu = new MainMenu();

        do {
            mainMenu.displayMainMenu();
            mainMenuOption = input.inputOption(mainMenu.getNumOptions());
            if(mainMenu.getOptions().get(mainMenuOption-1).equals("Add Card")){
                System.out.println("add card executed");
                mainMenu.addManageCardsOption();
            }
            else if(mainMenu.getOptions().get(mainMenuOption-1).equals("Manage Cards")){
                int manageCardsOption;
                System.out.println("Manage cards executed");
                do{
                    manageCardsOption = input.inputOption(3);

                } while(manageCardsOption != 0);
            }
            else if(mainMenu.getOptions().get(mainMenuOption-1).equals("Create Binder")){
                System.out.println("create binder executed");

            }
            else if(mainMenu.getOptions().get(mainMenuOption-1).equals("Manage Binders")){
                int manageBindersOption;
                System.out.println("manage binders executed");
                do{
                    manageBindersOption = input.inputOption(4);

                } while(manageBindersOption != 0);
            }
            else if(mainMenu.getOptions().get(mainMenuOption-1).equals("Create Decks")){
                System.out.println("create cards executed");
            }
            else if(mainMenu.getOptions().get(mainMenuOption-1).equals("Manage Decks")){
                int manageDecksOption;
                System.out.println("manage decks executed");
                do{
                    manageDecksOption = input.inputOption(4);

                } while(manageDecksOption != 0);
            }
        } while(mainMenuOption != 0);

        input.closeScanner();
    }
}
