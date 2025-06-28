import com.Controller.*;
import com.Model.*;
import com.View.Display;

/**
 * This main class will run the whole trading card inventory system
 * @author Adrian Bacolod
 * @author JR Santiago
 */

public class Main {
    public static void main(String[] args) {
        int mainMenuOption;

        //inputs and views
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
                        // adds a manage menu option when there are cards in the collection
                        if (mainMenu.getNumOptions() < 4 && cardCollection.getNumUniqueCards() > 0)
                            mainMenu.addManageCardsOption();
                        break;
                    case "Manage Cards":
                        collectionController.manageCards(cardCollection, input);
                        break;

                    case "Create Binder":
                        binderController.createBinder(cardCollection, binderCollection, input);
                        /* changes "Create Binder" option to "Manage Binders"
                           when there are available binders */
                        if(binderCollection.getNumBinders() > 0)
                            mainMenu.changeBinderOption();
                        break;

                    case "Manage Binders":
                        binderController.manageBinders(cardCollection, binderCollection, input);
                        /* changes "Manage Binders" option to "Create Binder"
                           when there are no available binders */
                        if(binderCollection.getNumBinders() == 0) {
                            mainMenu.changeBinderOption();
                        }
                        break;

                    case "Create Deck":
                        deckController.createDeck(cardCollection, deckCollection, input);
                        /* changes "Create Deck" option to "Manage Decks"
                           when there are available decks */
                        if(deckCollection.getNumDecks() > 0)
                            mainMenu.changeDeckOption();
                        break;

                    case "Manage Decks":
                        deckController.manageDecks(cardCollection, deckCollection, input);
                        /* changes "Manage Decks" option to "Create Deck"
                           when there are no more available binders */
                        if(deckCollection.getNumDecks() == 0)
                            mainMenu.changeDeckOption();
                        break;
                }
            }
        } while(mainMenuOption != 0);

        input.closeScanner(); // close scanner object in input
    }
}
