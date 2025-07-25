package com.ControllerCLI;
import com.Model.*;
import com.ViewCLI.Display;

/**
 * Controls all collection related actions in the system
 * such as adding cards, increasing count, and decreasing count.
 * @author Adrian Bacolod
 * @author JR Santiago
 */
public class CollectionControllerCLI {
    private int manageCardsOption;
    private Display display;

    /**
     * Creates a Collection Controller object
     * and initializes the option to -1 and creates
     * a new display object.
     */
    public CollectionControllerCLI() {
        this.manageCardsOption = -1;
        this.display = new Display();
    }

    /**
     * Allows user to add a card to the collection
     * @param cardCollection the collection where the card will be added
     * @param input the input object which will take input from the user
     */
    public void addCard(CardCollection cardCollection, Input input) {
        System.out.println("+-------------------------------------+");
        System.out.println("|               Add Card              |");
        System.out.println("+-------------------------------------+");
        System.out.println("Enter [0] on any field to cancel");
        String cardName = input.inputName();
        if(!cardName.equals("0")){
            int cardIndex = cardCollection.searchCard(cardName);
            if (cardIndex == -1) {
                Card card = input.inputCard(cardName);
                if (card != null){
                    cardCollection.addCard(card);
                    Sorter.sortCards(cardCollection.getCards());
                }
                else { // when user cancels input
                    System.out.println("Add card canceled.");
                }
            }
            else { // when the inputted name is already in the collection
                System.out.println("Warning: This card is already in the collection.");
                System.out.println("Would you like to increase its count instead?");
                String choice = input.inputYorN();
                if (choice.equalsIgnoreCase("Y")) {
                    cardCollection.getCards().get(cardIndex).increaseCount(1);
                    System.out.println(".......................................");
                    System.out.println("1 \"" + cardCollection.getCards().get(cardIndex).getName() + "\" card added.");
                    input.proceed();
                    System.out.println(".......................................");
                }
            }
        }
    }

    /**
     * Displays the manage cards menu and prompts the user to select an option.
     * @param cardCollection the collection where changes may be made
     * @param input the input object which will take input from the user
     */
    public void manageCards(CardCollection cardCollection, Input input) {
        do {
            display.displayManageCardsMenu();
            manageCardsOption = input.inputOption(3);
            switch (manageCardsOption) {
                case 1: // view cards
                    this.viewCards(cardCollection, input);
                    break;
                case 2: // increase card count
                    this.increaseCardCount(cardCollection, input);
                    break;
                case 3: // decrease card count
                    this.decreaseCardCount(cardCollection, input);
                    break;
            }
        } while (manageCardsOption != 0);
    }

    /**
     * Allows the user to view available cards in
     * the collection and to view their details.
     * @param cardCollection the collection containing the cards
     * @param input the input object which will take input from the user
     */
    public void viewCards(CardCollection cardCollection, Input input) {
        String cardName;
        int cardIndex;

        do {
            System.out.println("+-------------------------------------+");
            System.out.println("|           Your Collection           |");
            System.out.println("+-------------------------------------+");
            display.displayAvailableCards(cardCollection);
            if(cardCollection.hasAvailableCards()) {
                System.out.println("Enter [card name] to view details. ");
                System.out.println("Enter [0] to go back.");
                cardName = input.inputName();
                cardIndex = cardCollection.searchCard(cardName);
                if (!cardName.equals("0") && cardIndex != -1) { // when card is found
                    display.displayCard(cardCollection.getCards().get(cardIndex));
                    input.proceed();
                } else if (!cardName.equals("0")) { // when card is not found
                    System.out.println(".......................................");
                    System.out.println("This card is not available.");
                    input.proceed();
                }
            }
            else { // when no cards are available
                cardName = "0";
                input.proceed();
            }
        } while(!cardName.equals("0"));
    }

    /**
     * Asks the user which card they would like to add
     * to, then how many cards they would like to add.
     * @param cardCollection the collection where changes will be made
     * @param input the input object which will take input from the user
     */
    public void increaseCardCount(CardCollection cardCollection, Input input) {
        String cardName;
        int cardIndex;
        int cardCount;

        do {
            System.out.println("+-------------------------------------+");
            System.out.println("|          Increase Card Count        |");
            System.out.println("+-------------------------------------+");
            display.displayCollection(cardCollection);
            System.out.println("Enter [card name] to add to.");
            System.out.println("Enter [0] to go back.");
            cardName = input.inputName();
            cardIndex = cardCollection.searchCard(cardName);
            System.out.println(".......................................");
            if(cardIndex == -1 && !cardName.equals("0")) { // when inputted card name is not in the collection
                System.out.println("This card is not available.");
                input.proceed();
            }
            else if (!cardName.equals("0")){ // when card is found in the collection
                display.displayCard(cardCollection.getCards().get(cardIndex));
                System.out.println("How many cards would you like to add?");
                cardCount = input.inputCount();
                if (cardCount > 0){
                    // successful adding of cards
                    System.out.println(".......................................");
                    cardCollection.getCards().get(cardIndex).increaseCount(cardCount);
                    System.out.println(cardCount + " " + cardCollection.getCards().get(cardIndex).getName() + " card/s added");
                }
            }
        } while(!cardName.equals("0"));
    }

    /**
     * Asks the user which card they would like to remove
     * from, then how many cards they would like to remove.
     * @param cardCollection the collection where changes will be made
     * @param input the input object which will take input from the user
     */
    public void decreaseCardCount(CardCollection cardCollection, Input input) {
        String cardName;
        int cardIndex;
        int cardCount;

        do {
            System.out.println("+-------------------------------------+");
            System.out.println("|          Decrease Card Count        |");
            System.out.println("+-------------------------------------+");
            display.displayAvailableCards(cardCollection);
            System.out.println("Enter [card name] to remove from.");
            System.out.println("Enter [0] to go back");
            cardName = input.inputName();
            cardIndex = cardCollection.searchCard(cardName);
            System.out.println(".......................................");
            if(cardIndex == -1 && !cardName.equals("0")) { // when card is not found
                System.out.println("This card is not available.");
                input.proceed();
            }
            if(cardIndex != -1 && !cardName.equals("0")) {
                // card is count 0 in the collection
                if (cardCollection.getCards().get(cardIndex).getCount() == 0) {
                    System.out.println("This card is not available.");
                    input.proceed();
                }
                else {
                    display.displayCard(cardCollection.getCards().get(cardIndex));
                    System.out.println("How many cards would you like to remove?");
                    cardCount = input.inputCount();
                    if (cardCount <= cardCollection.getCards().get(cardIndex).getCount() && cardCount > 0){
                        // successful removal of cards
                        System.out.println(".......................................");
                        cardCollection.getCards().get(cardIndex).decreaseCount(cardCount);
                        System.out.println(cardCount + " " + cardCollection.getCards().get(cardIndex).getName() + " card/s removed");
                    }
                    else if (cardCount > 0){
                        System.out.println(".......................................");
                        System.out.println("Error: Number entered is greater than card count.");
                        input.proceed();
                    }
                }
            }
        } while(!cardName.equals("0"));
    }
}
