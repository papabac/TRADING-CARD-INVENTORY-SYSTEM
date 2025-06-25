import com.inventory.*;

public class Main {
    public static void main(String[] args) {
        int mainMenuOption;
        int cardIndex;
        String cardName;
        Input input = new Input();
        CardCollection cardCollection = new CardCollection();
        BinderCollection binderCollection = new BinderCollection();
        DeckCollection deckCollection = new DeckCollection();
        Display display = new Display();
        MainMenu mainMenu = new MainMenu();

        do {
            mainMenu.displayMainMenu();
            mainMenuOption = input.inputOption(mainMenu.getNumOptions());
            if(mainMenuOption > 0){
                switch (mainMenu.getOptions().get(mainMenuOption - 1)) {
                    case "Add Card":
                        System.out.println("+-------------------------------------+");
                        System.out.println("|               Add Card              |");
                        System.out.println("+-------------------------------------+");
                        cardName = input.inputName();
                        cardIndex = cardCollection.searchCard(cardName);
                        if(cardIndex == -1) {
                            cardCollection.addCard(input.inputCard(cardName));
                            Sorter.sortCards(cardCollection.getCards());
                        }
                        else {
                            System.out.println("Warning: This card is already in the collection.");
                            System.out.println("Would you like to increase its count instead?");
                            String choice = input.inputYorN();
                            if(choice.equalsIgnoreCase("Y"))
                                cardCollection.getCards().get(cardIndex).increaseCount(1);
                        }
                        if (mainMenu.getNumOptions() < 4)
                            mainMenu.addManageCardsOption();

                        break;
                    case "Manage Cards":
                        int manageCardsOption;
                        do {
                            mainMenu.displayManageCards();
                            manageCardsOption = input.inputOption(3);
                            switch (manageCardsOption) {
                                case 1:
                                    do {
                                        System.out.println("+-------------------------------------+");
                                        System.out.println("|               View Cards            |");
                                        System.out.println("+-------------------------------------+");
                                        display.displayAvailableCards(cardCollection);
                                        System.out.println("Enter [0] to go back");
                                        cardName = input.inputName();
                                        cardIndex = cardCollection.searchCard(cardName);
                                        if (!cardName.equals("0") && cardIndex != -1) {
                                            display.displayCard(cardCollection.getCards().get(cardIndex));
                                            input.proceed();
                                        } else if (!cardName.equals("0")) {
                                            System.out.println("This card is not available.");
                                            input.proceed();
                                        }
                                    } while(!cardName.equals("0"));
                                    break;
                                case 2:

                                    break;
                                case 3:

                                    break;
                            }
                        } while (manageCardsOption != 0);

                        break;
                    case "Create Binder":
                        System.out.println("create binder executed");
                        //if(binderCollection.getNumBinders() > 0)
                        mainMenu.changeBinderOption();

                        break;
                    case "Manage Binders":
                        int manageBindersOption;
                        System.out.println("manage binders executed");
                        do {
                            mainMenu.displayManageBinders();
                            manageBindersOption = input.inputOption(4);

                        } while (manageBindersOption != 0);

                        break;
                    case "Create Deck":
                        System.out.println("create deck executed");
                        //if(deckCollection.getNumDecks() > 0)
                        mainMenu.changeDeckOption();

                        break;
                    case "Manage Decks":
                        int manageDecksOption;
                        System.out.println("manage decks executed");
                        do {
                            mainMenu.displayManageDecks();
                            manageDecksOption = input.inputOption(4);

                        } while (manageDecksOption != 0);

                        break;
                }
            }
        } while(mainMenuOption != 0);

        input.closeScanner();
    }
}
