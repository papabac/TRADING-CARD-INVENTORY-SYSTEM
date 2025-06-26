import com.Controller.*;
import com.Model.*;
import com.View.Display;

public class Main {
    public static void main(String[] args) {
        int mainMenuOption;
        int cardIndex;
        int cardCount;
        String cardName;
        String binderName;
        String deckName;
        Input input = new Input();
        CardCollection cardCollection = new CardCollection();
        BinderCollection binderCollection = new BinderCollection();
        DeckCollection deckCollection = new DeckCollection();
        Display display = new Display();
        MainMenu mainMenu = new MainMenu();
        CollectionController collectionController = new CollectionController();

        do {
            display.displayMainMenu(mainMenu);
            mainMenuOption = input.inputOption(mainMenu.getNumOptions());
            if(mainMenuOption > 0){
                switch (mainMenu.getOptions().get(mainMenuOption - 1)) {
                    case "Add Card":
                        collectionController.addCard(cardCollection, input);
                        if (mainMenu.getNumOptions() < 4)
                            mainMenu.addManageCardsOption();
                        break;
                    case "Manage Cards":
                        int manageCardsOption;

                        break;

                    case "Create Binder":
                        System.out.println("create binder executed");
                        binderName = input.inputName();
                        binderCollection.createBinder(binderName);
                        if(binderCollection.getNumBinders() > 0)
                            mainMenu.changeBinderOption();
                        break;

                    case "Manage Binders":
                        int manageBindersOption;

                        do {
                            display.displayManageBindersMenu();
                            manageBindersOption = input.inputOption(4);

                        } while (manageBindersOption != 0);


                        break;

                    case "Create Deck":
                        deckName = input.inputName();
                        deckCollection.createDeck(deckName);
                        if(deckCollection.getNumDecks() > 0)
                            mainMenu.changeDeckOption();
                        break;

                    case "Manage Decks":
                        int manageDecksOption;
                        int deckIndex;

                        do {
                            display.displayManageDecksMenu();
                            manageDecksOption = input.inputOption(4);

                            switch(manageDecksOption){

                                case 1:
                                    do {
                                        System.out.println("+-------------------------------------+");
                                        System.out.println("|               View Decks            |");
                                        System.out.println("+-------------------------------------+");
                                        display.displayDeckNames(deckCollection);
                                        System.out.println("Type name of deck to view full details");
                                        System.out.println("Enter [0] to go back");
                                        deckName = input.inputName();
                                        deckIndex = deckCollection.searchDeck(deckName);
                                        if (!deckName.equals("0") && deckIndex != -1) {
                                            display.displayDeck(deckCollection.getDecks().get(deckIndex));
                                            input.proceed();
                                        } else if (!deckName.equals("0")) {
                                            System.out.println("This deck is not available.");
                                            input.proceed();
                                        }
                                    } while(!deckName.equals("0"));
                                    break;

                                case 2:
                                        System.out.println("+-------------------------------------+");
                                        System.out.println("|              Create Deck            |");
                                        System.out.println("+-------------------------------------+");
                                        System.out.println("Enter [0] to go back");
                                        deckName = input.inputName();
                                        deckIndex = deckCollection.searchDeck(deckName);
                                        if (deckIndex == -1) {
                                            deckCollection.createDeck(deckName);
                                            System.out.println("Deck created.");
                                        }
                                        else {
                                            System.out.println("This deck already exists.");
                                            input.proceed();
                                        }
                                    break;

                                case 3:
                                    System.out.println("+-------------------------------------+");
                                    System.out.println("|              Delete Deck            |");
                                    System.out.println("+-------------------------------------+");
                                    System.out.println("Enter [0] to go back");
                                    deckName = input.inputName();
                                    deckIndex = deckCollection.searchDeck(deckName);
                                    if (deckIndex == -1) {
                                        System.out.println("This deck does not exist.");
                                        input.proceed();
                                    }
                                    else {
                                        deckCollection.deleteDeck(deckIndex, cardCollection);
                                        System.out.println("Deck deleted.");
                                    }
                                    break;

                                case 4:

                                    do {
                                        System.out.println("+-------------------------------------+");
                                        System.out.println("|           Add Card to Deck          |");
                                        System.out.println("+-------------------------------------+");
                                        System.out.println("Enter [0] to go back");
                                        System.out.println("Select a deck");
                                        display.displayDeckNames(deckCollection);
                                        deckName = input.inputName();
                                        deckIndex = deckCollection.searchDeck(deckName);
                                            if (deckIndex == -1 && !deckName.equals("0")) {
                                                System.out.println("This deck does not exist.");
                                                input.proceed();
                                            }
                                            else if (!deckName.equals("0")){
                                                System.out.println(deckName + " cards:");
                                                display.displayDeck(deckCollection.getDecks().get(deckIndex));
                                                System.out.println("Collection cards:");
                                                display.displayAvailableCards(cardCollection);

                                                do{
                                                    cardName = input.inputName();
                                                    cardIndex = cardCollection.searchCard(cardName);
                                                    if(cardIndex == -1) {
                                                        System.out.println("This card does not exist. ");
                                                    }
                                                    else {
                                                        deckCollection.getDecks().get(deckIndex).addCard(cardCollection.getCards().get(cardIndex));
                                                        //remove to collection through functions in collection not manually
                                                        //make controllers also
                                                        //put add and removes upon viewing
                                                        //options manipulation
                                                        System.out.println("Card added to deck.");

                                                    }

                                                } while(cardIndex == -1);

                                            }

                                    } while(!deckName.equals("0"));

                                    break;

                            }

                        } while (manageDecksOption != 0);

                        break;
                }
            }
        } while(mainMenuOption != 0);

        input.closeScanner();
    }
}
