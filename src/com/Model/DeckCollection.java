package com.Model;
import java.util.ArrayList;

/**
 * Represents a collection of decks where users can
 * transfer cards to.
 * @author JR Santiago
 */
public class DeckCollection {
    private ArrayList<Deck> decks;
    private int numDecks;

    /**
     * Creates a deck collection and initializes the
     * deck array list and the number of decks to 0.
     */
    public DeckCollection() {
        this.decks = new ArrayList<>();
        this.numDecks = 0;
    }

    /**
     * Searches for a deck given a name.
     * @param name name of deck to search
     * @return index of deck if found, or -1 if not found
     */
    public int searchDeck(String name) {
        for(int i = 0; i < numDecks; i++)
            if(this.decks.get(i).getName().equalsIgnoreCase(name)) {
                return i;
            }
        return -1;
    }

    /**
     * Creates a new deck given a name.
     * @param name the name of the new deck
     */
    public void createDeck(String name) {
        this.decks.add(new Deck(name));
        numDecks++;
        Sorter.sortDecks(this.decks);
    }

    /**
     * Adds a deck to the collection.
     * @param deck the deck to be added
     */
    public void addDeck(Deck deck) {
        this.decks.add(deck);
        numDecks++;
        Sorter.sortDecks(this.decks);
    }

    /**
     * Removes a deck from the collection.
     * @param deck The deck to be removed
     */
    public void removeDeck(Deck deck){
        this.decks.remove(deck);
        this.numDecks--;
    }

    /**
     * Deletes an entire deck and transfers its cards back to the collection.
     * @param deckIndex the index of the deck to be deleted
     * @param collection the collection where the cards in the deck will be transferred
     */
    public void deleteDeck(int deckIndex, CardCollection collection) {
        int cardIndexCol;
        // remove deck
        Deck deletedDeck = this.decks.remove(deckIndex);

        for(int i = 0; i < deletedDeck.getNumTotalCards(); i++) {
            // increment the cards in the collection by 1
            cardIndexCol = collection.searchCard(deletedDeck.getCards()[i].getName());
            collection.getCards().get(cardIndexCol).increaseCount(1);
        }
        this.numDecks--;
    }

    /**
     * Gets the array list of decks.
     * @return Array list of decks
     */
    public ArrayList<Deck> getDecks() {
        return decks;
    }

    /**
     * Gets the number of decks in the collection.
     * @return the number of decks in the collection
     */
    public int getNumDecks() {
        return numDecks;
    }
}
