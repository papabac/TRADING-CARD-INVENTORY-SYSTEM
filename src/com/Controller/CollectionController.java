package com.Controller;
import com.Model.*;
import com.View.Display;

/**
 * Controls all collection related actions in the system
 * @author Adrian Bacolod
 * @author JR Santiago
 */
public class CollectionController {
    private int manageCardsOption;
    private Display display;

    /**
     * Creates a Collection Controller object.
     */
    public CollectionController() {
        this.manageCardsOption = -1;
        this.display = new Display();
    }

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
                else {
                    System.out.println("Add card canceled.");
                }
            }
            else {
                System.out.println("Warning: This card is already in the collection.");
                System.out.println("Would you like to increase its count instead?");
                String choice = input.inputYorN();
                if (choice.equalsIgnoreCase("Y"))
                    cardCollection.getCards().get(cardIndex).increaseCount(1);
            }
        }
    }

    public void manageCards(CardCollection cardCollection, Input input) {
        do {
            display.displayManageCardsMenu();
            manageCardsOption = input.inputOption(3);
            switch (manageCardsOption) {
                case 1:
                    this.viewCards(cardCollection, input);
                    break;
                case 2:
                    this.increaseCardCount(cardCollection, input);
                    break;
                case 3:
                    this.decreaseCardCount(cardCollection, input);
                    break;
            }
        } while (manageCardsOption != 0);
    }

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
                if (!cardName.equals("0") && cardIndex != -1) {
                    display.displayCard(cardCollection.getCards().get(cardIndex));
                    input.proceed();
                } else if (!cardName.equals("0")) {
                    System.out.println("This card is not available.");
                    input.proceed();
                }
            }
            else {
                cardName = "0";
                input.proceed();
            }
        } while(!cardName.equals("0"));
    }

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
            if(cardIndex == -1 && !cardName.equals("0")) {
                System.out.println("This card is not available.");
                input.proceed();
            }
            else if (!cardName.equals("0")){
                display.displayCard(cardCollection.getCards().get(cardIndex));
                System.out.println("How many cards would you like to add?");
                cardCount = input.inputCount();
                if (cardCount > 0){
                    System.out.println(".......................................");
                    cardCollection.getCards().get(cardIndex).increaseCount(cardCount);
                    System.out.println(cardCount + " " + cardCollection.getCards().get(cardIndex).getName() + " card/s added");
                }
            }
        } while(!cardName.equals("0"));
    }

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
            if(cardIndex == -1 && !cardName.equals("0")) {
                System.out.println("This card is not available.");
                input.proceed();
            }
            if(cardIndex != -1 && !cardName.equals("0")) {
                if (cardCollection.getCards().get(cardIndex).getCount() == 0) {
                    System.out.println("This card is not available.");
                    input.proceed();
                }
                else {
                    display.displayCard(cardCollection.getCards().get(cardIndex));
                    System.out.println("How many cards would you like to remove?");
                    cardCount = input.inputCount();
                    if (cardCount <= cardCollection.getCards().get(cardIndex).getCount() && cardCount > 0){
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
