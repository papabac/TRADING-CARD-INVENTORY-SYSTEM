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
            switch (this.manageDeckOption) {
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
            System.out.println(".......................................");
            System.out.println("Enter Deck [#] to view contents.");
            System.out.println("Enter [0] to go back.");
            deckNumber = input.inputOption(deckCollection.getNumDecks());
            if (deckNumber > 0) {
                this.deckOptions(cardCollection, deckCollection.getDecks().get(deckNumber - 1), input);
            }
        } while (deckNumber != 0);
    }

    public void createDeck(CardCollection cardCollection, DeckCollection deckCollection, Input input) {
        System.out.println("+-------------------------------------+");
        System.out.println("|             Create Deck             |");
        System.out.println("+-------------------------------------+");
        boolean created = false;
        String deckName;
        do {
            System.out.println("Enter [0] to go back");
            deckName = input.inputName();
            if (deckCollection.searchDeck(deckName) == -1 && !deckName.equals("0")) {
                deckCollection.createDeck(deckName);
                if(cardCollection.hasAvailableCards()){
                    this.addCardsToDeck(cardCollection, deckCollection.getDecks().getLast(), input);
                }
                created = true;
                Sorter.sortDecks(deckCollection.getDecks());
            }
            else if (!deckName.equals("0")) {
                System.out.println(".......................................");
                System.out.println("Error: You already have a deck with this name.");
                System.out.println("Please enter a different name");
                System.out.println(".......................................");
            }
        } while(!created && !deckName.equals("0"));

    }

    public void deleteDeck(CardCollection cardCollection, DeckCollection deckCollection, Input input) {
        int deckNumber;

        System.out.println("+-------------Delete Deck-----------+");
        System.out.println("             List of Decks");
        display.displayDeckNames(deckCollection);
        System.out.println(".......................................");
        System.out.println("Which deck would you like to delete?");
        System.out.println("Enter [0] to go back.");
        deckNumber = input.inputOption(deckCollection.getNumDecks());
        System.out.println(".......................................");
        if(deckNumber > 0) {
            System.out.println("Binder " + deckNumber + " deleted");
            System.out.println("Cards transferred back to your collection.");
            deckCollection.deleteDeck(deckNumber - 1, cardCollection);
        }

    }

    public void deckOptions(CardCollection cardCollection, Deck deck, Input input) {
        int cardIndex;
        String choice;

        do {
            System.out.println("\"" + deck.getName() + "\" Contents");
            display.displayDeck(deck);
            System.out.println("+-------------------------------------+");
            System.out.println("                Options");
            System.out.println(" [1] Add Card to Deck");
            System.out.println(" [2] Remove Card from Deck");
            System.out.println(" [Card Name] View Card Details");
            System.out.println(" [0] Back");
            System.out.println("+-------------------------------------+");
            System.out.print(" Enter choice: ");
            choice = input.inputString();
            cardIndex = deck.searchCard(choice);
            if (choice.equals("1")) {
                this.addCardsToDeck(cardCollection, deck, input);
            } else if (choice.equals("2")) {
                this.removeCardsFromDeck(cardCollection, deck, input);
            } else if (cardIndex != -1) {
                display.displayCard(deck.getCards()[cardIndex]);
                input.proceed();
            } else if (!choice.equals("0")) {
                System.out.println(".......................................");
                System.out.println("Invalid input. Please try again!");
            }
        } while(!choice.equals("0"));
    }

    public void addCardsToDeck(CardCollection cardCollection, Deck deck, Input input) {
        String cardName;
        int cardIndex;

        do {
            System.out.println("+----------Add Cards to Deck--------+");
            if (cardCollection.hasAvailableCards() && deck.getNumTotalCards() < 10){
                display.displayAvailableCards(cardCollection);
                System.out.println("Enter [card name] to add to deck.");
                System.out.println("Enter [0] to go back.");
                cardName = input.inputName();
                cardIndex = cardCollection.searchCard(cardName);
                System.out.println(".......................................");
                if (!cardName.equals("0") && cardIndex != -1) {
                    if (deck.searchCard(cardName) != -1){
                        System.out.println(" This card already exists in the deck, please try again");
                        input.proceed();
                    }
                    else{
                        cardCollection.transferToDeck(cardIndex, deck);
                        System.out.println("\"" + cardName + "\" added to deck.");
                        System.out.println("New Deck Contents: ");
                        display.displayDeck(deck);
                        input.proceed();
                    }
                }
                else if (!cardName.equals("0")) {
                    System.out.println("This card is not available");
                    input.proceed();
                }
            }
            else if (deck.getNumTotalCards() == 10){
                System.out.println("This deck is already full.");
                input.proceed();
                cardName = "0";
            }
            else {
                System.out.println("No available cards in collection.");
                input.proceed();
                cardName = "0";
            }
            System.out.println(".......................................");
        } while(cardCollection.hasAvailableCards() && !cardName.equals("0"));
    }

    public void removeCardsFromDeck(CardCollection cardCollection, Deck deck, Input input) {
        String cardName;
        int cardIndex;

        do {
            System.out.println("+-------Remove Cards from Deck------+");
            if (deck.getNumTotalCards() > 0){
                display.displayDeck(deck);
                System.out.println("Enter [card name] to remove.");
                System.out.println("Enter [0] to go back.");
                cardName = input.inputName();
                cardIndex = deck.searchCard(cardName);
                if (!cardName.equals("0") && cardIndex != -1) {
                    deck.removeCard(cardIndex, cardCollection);
                    System.out.println("\"" + cardName + "\" removed from deck.");
                    input.proceed();
                    if(deck.getNumTotalCards() > 0) {
                        System.out.println("New Deck Contents:");
                        display.displayDeck(deck);
                        input.proceed();
                    }
                }
                else if (!cardName.equals("0")) {
                    System.out.println("This card is not in this deck.");
                    input.proceed();
                }
            }
            else {
                System.out.println("This deck is empty.");
                input.proceed();
                cardName = "0";
            }
            System.out.println(".......................................");
        } while(deck.getNumTotalCards() > 0 && !cardName.equals("0"));
    }
}