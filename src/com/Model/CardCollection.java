package com.Model;
import java.util.ArrayList;

/**
 * Represents a collection of cards.
 * It can search, add, remove, or transfer cards
 * to binders or decks.
 * @author Adrian Bacolod
 */
public class CardCollection {
    private ArrayList<Card> cards;
    private int numUniqueCards;

    /**
     * Creates a card collection and initializes the
     * Card array list and number of unique cards to 0.
     */
    public CardCollection(){
            this.cards = new ArrayList<>();
            this.numUniqueCards = 0;
    }

    /**
     * Searches for a card given a name.
     * @param name name of card to search
     * @return Index of card if found, or -1 if not found
     */
    public int searchCard(String name) {
        for(int i = 0; i < numUniqueCards; i++)
            if(this.cards.get(i).getName().equalsIgnoreCase(name)) {
                return i;
            }
        return -1;
    }

    /**
     * Adds a card to the collection.
     * @param card Card to be added
     */
    public void addCard(Card card){
        this.cards.add(card);
        this.numUniqueCards++;
        Sorter.sortCards(this.cards);
    }

    /**
     * Removes a card given its name.
     * @param name Name of card to be removed.
     */
    public void removeCard(String name){
        int index = searchCard(name);
        if (this.cards.get(index).getCount() > 0){
            this.cards.get(index).decreaseCount(1);;
        }
    }

    /**
     * Transfers a card to binder
     * @param cardIndexCol Index of card in the collection.
     * @param binder Binder where the card will be transferred to.
     */
    public void transferToBinder(int cardIndexCol, Binder binder) {
        // create a new copy of the card
        Card cardToTransfer = new Card(this.cards.get(cardIndexCol).getName(),
                                       this.cards.get(cardIndexCol).getRarity().getIntRep(),
                                       this.cards.get(cardIndexCol).getVariant().getIntRep(),
                                       this.cards.get(cardIndexCol).getOrigValue());
        binder.addCard(cardToTransfer);
        this.cards.get(cardIndexCol).decreaseCount(1);
    }

    /**
     * Transfers a card to deck.
     * @param cardIndexCol index of card in the collection.
     * @param deck deck where the card will be transferred to
     */
    public void transferToDeck(int cardIndexCol, Deck deck) {
        // create a new copy of the card
        Card cardToTransfer = new Card(this.cards.get(cardIndexCol).getName(),
                                       this.cards.get(cardIndexCol).getRarity().getIntRep(),
                                       this.cards.get(cardIndexCol).getVariant().getIntRep(),
                                       this.cards.get(cardIndexCol).getOrigValue());
        cardToTransfer.setCount(1);
        deck.addCard(cardToTransfer);
        this.cards.get(cardIndexCol).decreaseCount(1);
    }

    /**
     * Checks if there is at least one card in the collection
     * whose count is greater than 0.
     * @return true if there is an available card, and false if none
     */
    public boolean hasAvailableCards() {
        for(int i = 0; i < this.numUniqueCards; i++){
            if(this.cards.get(i).getCount() > 0)
                return true;
        }
        return false;
    }

    /**
     * Gets the array list of cards.
     * @return Array list of cards
     */
    public ArrayList<Card> getCards() {
        return this.cards;
    }

    /**
     * Gets the number of unique cards in the collection.
     * @return The number of unique cards
     */
    public int getNumUniqueCards() {
        return this.numUniqueCards;
    }
}
