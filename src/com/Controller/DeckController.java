package com.Controller;

import com.View.Display;
import com.Model.*;

public class DeckController {

    private int manageDeckOption;
    private Display display;

    public DeckController() {
        this.manageDeckOption = -1;
        this.display = new Display();
    }

    public void manageDecks(CardCollection cardCollection, DeckCollection deckCollection, Input input) {
        do {
            display.displayManageDecksMenu();
            this.manageDeckOption = input.inputOption(3);
            switch (this.manageDeckOption){
                case 1: //view decks
                    this.viewDeck(cardCollection, deckCollection, input);
                    break;
                case 2: // create deck
                    this.createDeck(cardCollection, deckCollection, input);
                    break;
                case 3: // delete deck
                    this.deleteDeck(cardCollection, deckCollection, input);
                    break;
            }

        } while (manageDeckOption != 0);
    }

    public void viewDeck(CardCollection cardCollection, DeckCollection deckCollection, Input input) {
        int deckNumber;
        do {
            System.out.println("+-------------------------------------+");
            System.out.println("|             Your Decks              |");
            System.out.println("+-------------------------------------+");
            System.out.println("            List of Decks");
            display.displayDeckNames(deckCollection);
            System.out.println("Which binder would you like to view?");
            System.out.println("Enter [0] to go back.");
            deckNumber = input.inputOption(deckCollection.getNumDecks());
            if(deckNumber> 0) {
                this.deckOptions(cardCollection, deckCollection.getDecks().get(deckNumber - 1), input);
            }
        } while(deckNumber != 0);
    }

    public void deckOptions(CardCollection cardCollection, Binder binder, Input input) {
        int cardIndex;
        String choice;
        String cardName;

        do {
            System.out.println(" " + binder.getName() + " Binder Contents");
            display.displayBinder(binder);
            System.out.println("+-------------------------------------+");
            System.out.println("                Options");
            System.out.println(" [1] Add Card to Binder");
            System.out.println(" [2] Remove Card from Binder");
            System.out.println(" [3] Trade Card");
            System.out.println(" [Card Name] View Card Details");
            System.out.println(" [0] Back");
            System.out.println("+-------------------------------------+");
            System.out.print(" Enter choice: ");
            choice = input.inputString();
            cardIndex = binder.searchCard(choice);
            if (choice.equals("1")) {
                if(cardCollection.hasAvailableCards()) {
                    this.addCardsToBinder(cardCollection, binder, input);
                }
                else {
                    System.out.println("No available cards in collection");
                }
            } else if (choice.equals("2")) {
                System.out.println("+-------------------------------------+");

            } else if (choice.equals("3")) {
                System.out.println("+-------------------------------------+");

            } else if (cardIndex != -1) {
                System.out.println("+-------------------------------------+");
                display.displayCard(binder.getCards()[cardIndex]);
                input.proceed();
            } else if (!choice.equals("0")){
                System.out.println("Invalid input. Please try again!");
            }
        } while(!choice.equals("0"));

    }

    public void createDeck(CardCollection cardCollection, BinderCollection binderCollection, Input input) {

    }

    public void addCardsToDeck(CardCollection cardCollection, Binder binder, Input input) {

    }




}
