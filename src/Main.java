import com.Controller.*;
import com.Model.*;
import com.View.Display;

public class Main {
    public static void main(String[] args) {
        int mainMenuOption;
        Input input = new Input();
        Display display = new Display();
        MainMenu mainMenu = new MainMenu();

        //controllers
        CollectionController collectionController = new CollectionController();
        BinderController binderController = new BinderController();
        DeckController deckController = new DeckController();

        //collections
        CardCollection cardCollection = new CardCollection();
        BinderCollection binderCollection = new BinderCollection();
        DeckCollection deckCollection = new DeckCollection();

        do {
            display.displayMainMenu(mainMenu);
            mainMenuOption = input.inputOption(mainMenu.getNumOptions());
            if(mainMenuOption > 0){
                switch (mainMenu.getOptions().get(mainMenuOption - 1)) {
                    case "Add Card":
                        collectionController.addCard(cardCollection, input);
                        if (mainMenu.getNumOptions() < 4 && cardCollection.getNumUniqueCardsCards() > 0)
                            mainMenu.addManageCardsOption();
                        break;
                    case "Manage Cards":
                        collectionController.manageCards(cardCollection, input);
                        break;

                    case "Create Binder":
                        binderController.createBinder(cardCollection, binderCollection, input);
                        if(binderCollection.getNumBinders() > 0)
                            mainMenu.changeBinderOption();
                        break;

                    case "Manage Binders":
                        binderController.manageBinders(cardCollection, binderCollection, input);
                        if(binderCollection.getNumBinders() == 0) {
                            mainMenu.changeBinderOption();
                        }
                        break;

                    case "Create Deck":
                        deckController.createDeck(cardCollection, deckCollection, input);
                        if(deckCollection.getNumDecks() > 0)
                            mainMenu.changeDeckOption();
                        break;

                    case "Manage Decks":
                        deckController.manageDecks(cardCollection, deckCollection, input);
                        if(deckCollection.getNumDecks() == 0)
                            mainMenu.changeDeckOption();
                        break;
                }
            }
        } while(mainMenuOption != 0);

        input.closeScanner();
    }
}
