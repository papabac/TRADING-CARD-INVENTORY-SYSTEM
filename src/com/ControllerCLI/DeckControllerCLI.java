package com.ControllerCLI;
import com.ViewCLI.Display;
import com.Model.*;

/**
 * Controls all deck related actions in the system
 * such as creating decks, deleting decks, adding cards
 * to decks, and removing cards from decks.
 * @author Adrian Bacolod
 * @author JR Santiago
 */
public class DeckControllerCLI {

    private int manageDeckOption;
    private Display display;

    /**
     * Creates a Deck Controller object
     * and initializes the option to -1 and creates
     * a new display object.
     */
    public DeckControllerCLI() {
        this.manageDeckOption = -1;
        this.display = new Display();
    }

    /**
     * Displays the manage decks menu and prompts the user to select an option.
     * @param cardCollection the card collection where cards may come from or transferred to
     * @param deckCollection the deck collection where changes may be made
     * @param input the input object which will take input from the user
     */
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
            //user may not manage decks anymore if there are no more decks
        } while (manageDeckOption != 0 && deckCollection.getNumDecks() > 0);
    }

    /**
     * Allows the user to view available decks in
     * the collection, to view their details, and make changes to it.
     * @param cardCollection the card collection where cards may come from or transferred to
     * @param deckCollection the deck collection where changes may be made
     * @param input the input object which will take input from the user
     */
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

    /**
     * Allows the user to create a new deck and add cards to it.
     * @param cardCollection the card collection where cards may come from
     * @param deckCollection the deck collection where decks will be added to
     * @param input the input object which will take input from the user
     */
    public void createDeck(CardCollection cardCollection, DeckCollection deckCollection, Input input) {
        boolean created = false;
        String deckName;

        System.out.println("+-------------------------------------+");
        System.out.println("|             Create Deck             |");
        System.out.println("+-------------------------------------+");
        do {
            System.out.println("Enter [name] of new deck.");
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
            // to allow user to enter a different name if the entered name is already taken
        } while(!created && !deckName.equals("0"));

    }

    /**
     * Allows the user to delete a deck which transfers
     * all of its cards back to the collection.
     * @param cardCollection the card collection where cards will be transferred back to
     * @param deckCollection the deck collection where decks may be deleted
     * @param input the input object which will take input from the user
     */
    public void deleteDeck(CardCollection cardCollection, DeckCollection deckCollection, Input input) {
        int deckNumber;

        System.out.println("+-------------Delete Deck-----------+");
        System.out.println("             List of Decks");
        display.displayDeckNames(deckCollection);
        System.out.println(".......................................");
        System.out.println("Enter Deck [#] to delete.");
        System.out.println("Enter [0] to go back.");
        deckNumber = input.inputOption(deckCollection.getNumDecks());
        System.out.println(".......................................");
        if(deckNumber > 0) { // only deletes if user doesn't cancel
            System.out.println("Deck \"" + deckCollection.getDecks().get(deckNumber - 1).getName() + "\" deleted");
            System.out.println("Cards transferred back to your collection.");
            deckCollection.deleteDeck(deckNumber - 1, cardCollection);
        }
    }

    /**
     * Allows user to make changes to a selected deck.
     * @param cardCollection the card collection where cards may come from or transferred to
     * @param deck the deck where changes may be made
     * @param input the input object which will take input from the user
     */
    public void deckOptions(CardCollection cardCollection, Deck deck, Input input) {
        int cardIndex;
        String choice;

        do {
            System.out.println("\"" + deck.getName() + "\" Deck Contents");
            display.displayDeck(deck);
            System.out.println("                Options");
            System.out.println(" [1] Add Card to Deck");
            System.out.println(" [2] Remove Card from Deck");
            System.out.println(" [Card Name] View Card Details");
            System.out.println(" [0] Back");
            System.out.println("+-------------------------------------+");
            System.out.print(" Enter choice: ");
            choice = input.inputString();
            cardIndex = deck.searchCard(choice);
            if (choice.equals("1")) { // add card to deck
                this.addCardsToDeck(cardCollection, deck, input);
            } else if (choice.equals("2")) { // remove card from deck
                this.removeCardsFromDeck(cardCollection, deck, input);
            } else if (cardIndex != -1) { // view card details
                display.displayCard(deck.getCards()[cardIndex]);
                input.proceed();
            } else if (!choice.equals("0")) { //invalid input
                System.out.println(".......................................");
                System.out.println("Invalid input. Please try again!");
            }
        } while(!choice.equals("0"));
    }

    /**
     * Allows user to add cards to a selected deck.
     * @param cardCollection the card collection where cards will come from
     * @param deck the deck where cards will be added to
     * @param input the input object which will take input from the user
     */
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
                if (!cardName.equals("0") && cardIndex != -1) { // when card is available
                    // does not add card when a different copy of the card is found in the deck
                    if (deck.searchCard(cardName) != -1){
                        System.out.println("This card already exists in the deck, please try again");
                        input.proceed();
                    }
                    // adds card to deck
                    else{
                        cardCollection.transferToDeck(cardIndex, deck);
                        System.out.println("\"" + cardName + "\" added to deck.");
                        System.out.println("New Deck Contents: ");
                        display.displayDeck(deck);
                        input.proceed();
                    }
                }
                else if (!cardName.equals("0")) { // card not found in collection
                    System.out.println("This card is not available");
                    input.proceed();
                }
            }
            else if (deck.getNumTotalCards() == 10){ //  when deck is full
                System.out.println("This deck is already full.");
                input.proceed();
                cardName = "0";
            }
            else { // no cards available to be added
                System.out.println("No available cards in collection.");
                input.proceed();
                cardName = "0";
            }
            System.out.println(".......................................");
            // allow user to continuously add cards while there are still cards in the collection
        } while(cardCollection.hasAvailableCards() && !cardName.equals("0"));
    }

    /**
     * Allows a user to remove cards from a selected deck.
     * @param cardCollection the card collection where cards may be transferred back to
     * @param deck the deck where cards will be removed from
     * @param input the input object which will take input from the user
     */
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
                if (!cardName.equals("0") && cardIndex != -1) { // when card is found in the deck
                    deck.removeCard(cardIndex, cardCollection);
                    System.out.println("\"" + cardName + "\" removed from deck.");
                    input.proceed();
                    if(deck.getNumTotalCards() > 0) { // display contents if the deck still has cards in it
                        System.out.println("New Deck Contents:");
                        display.displayDeck(deck);
                        input.proceed();
                    }
                }
                else if (!cardName.equals("0")) { // when entered card name is not found in the deck
                    System.out.println("This card is not in this deck.");
                    input.proceed();
                }
            }
            else { // does not allow removal of cards if deck is empty
                System.out.println("This deck is empty.");
                input.proceed();
                cardName = "0";
            }
            System.out.println(".......................................");
            //allows user to continuously remove cards while deck is not empty
        } while(deck.getNumTotalCards() > 0 && !cardName.equals("0"));
    }
}