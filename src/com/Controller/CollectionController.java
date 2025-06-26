package com.Controller;
import com.Model.*;
import com.View.Display;

public class CollectionController {
    private int manageCardsOption;
    private Display display;

    public CollectionController() {
        this.manageCardsOption = 0;
        this.display = new Display();
    }

    public void addCard(CardCollection cardCollection, Input input) {
        System.out.println("+-------------------------------------+");
        System.out.println("|               Add Card              |");
        System.out.println("+-------------------------------------+");
        String cardName = input.inputName();
        int cardIndex = cardCollection.searchCard(cardName);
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
    }

    public void manageCards(CardCollection cardCollection, Input input) {
        String cardName;
        int cardIndex;
        int cardCount;

        do {
            display.displayManageCardsMenu();
            manageCardsOption = input.inputOption(3);
            switch (manageCardsOption) {
                case 1:
                    do {
                        System.out.println("+-------------------------------------+");
                        System.out.println("|               View Cards            |");
                        System.out.println("+-------------------------------------+");
                        display.displayAvailableCards(cardCollection);
                        System.out.println("Type name of card to view full details");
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
                    do {
                        System.out.println("+-------------------------------------+");
                        System.out.println("|          Increase Card Count        |");
                        System.out.println("+-------------------------------------+");
                        display.displayCollection(cardCollection);
                        System.out.println("Enter [0] to go back");
                        cardName = input.inputName();
                        cardIndex = cardCollection.searchCard(cardName);
                        if(cardIndex == -1 && !cardName.equals("0")) {
                            System.out.println("This card is not available.");
                            input.proceed();
                        }
                        else if (!cardName.equals("0")){
                            display.displayCard(cardCollection.getCards().get(cardIndex));
                            cardCount = input.inputCount();
                            cardCollection.getCards().get(cardIndex).increaseCount(cardCount);
                            System.out.println(cardCount + " card/s added");
                        }

                    } while(!cardName.equals("0"));
                    break;

                case 3:
                    do {
                        System.out.println("+-------------------------------------+");
                        System.out.println("|          Decrease Card Count        |");
                        System.out.println("+-------------------------------------+");
                        display.displayAvailableCards(cardCollection);
                        System.out.println("Enter [0] to go back");
                        cardName = input.inputName();
                        cardIndex = cardCollection.searchCard(cardName);
                        if(cardIndex == -1 && !cardName.equals("0") && cardCollection.getCards().get(cardIndex).getCount() == 0) {
                            System.out.println("This card is not available.");
                            input.proceed();
                        }
                        else if (!cardName.equals("0")){
                            display.displayCard(cardCollection.getCards().get(cardIndex));
                            cardCount = input.inputCount();

                            if (cardCount <= cardCollection.getCards().get(cardIndex).getCount()){
                                cardCollection.getCards().get(cardIndex).decreaseCount(cardCount);
                                System.out.println(cardCount + " card/s removed");
                            }
                            else{
                                System.out.println("Invalid count decrement");
                                input.proceed();
                            }
                        }
                    } while(!cardName.equals("0"));
                    break;
            }
        } while (manageCardsOption != 0);
    }
}
