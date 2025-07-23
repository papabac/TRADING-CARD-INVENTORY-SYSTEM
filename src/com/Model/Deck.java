package com.Model;

/**
 * A Deck that can hold a maximum of 10 cards.
 * Cards may repeat not repeat.
 * @author JR Santiago
 */
public class Deck {
    protected String name;
    protected Card[] cards;
    protected int numTotalCards;

    /**
     * Creates a new deck given a name.
     * @param name name of the new deck
     */
    public Deck(String name) {
        this.name = name;
        this.cards = new Card[10];
        this.numTotalCards = 0;
    }

    /**
     * Searches for a card in the deck given a name.
     * @param name name of card to search
     * @return Index of card if found, or -1 if not found
     */
    public int searchCard(String name) {
        for(int i = 0; i < this.numTotalCards; i++) {
            if(cards[i].getName().equalsIgnoreCase(name))
                return i;
        }
        return -1;
    }

    /**
     * Adds a card to the deck if there is still space.
     * @param card card to be added
     */
    public void addCard(Card card) {
        if(this.numTotalCards < 10){
            this.cards[numTotalCards] = card;
            this.numTotalCards++;
            Sorter.sortCards(this.cards, this.numTotalCards);
        }
    }

    /**
     * Removes a card in from the deck and
     * transfers it back to the collection.
     * @param cardIndexDeck the index of the card in the deck
     * @param collection the collection where the card will be transferred to
     */
    public void removeCard(int cardIndexDeck, CardCollection collection) {
        // search for card in the collection and increment its count by 1
        int cardIndexCol = collection.searchCard(this.cards[cardIndexDeck].getName());
        collection.getCards().get(cardIndexCol).increaseCount(1);
        // move succeeding cards of removed card one index down
        for(int i = cardIndexDeck; i < this.numTotalCards - 1; i++)
            this.cards[i] = this.cards[i+1];
        this.numTotalCards--;
    }

    /**
     * Gets the name of the deck.
     * @return the name of the deck
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the card array of the deck.
     * @return the card array of the deck
     */
    public Card[] getCards() {
        return cards;
    }

    /**
     * Gets the total number of cards in the deck.
     * @return the total number of cards in the deck
     */
    public int getNumTotalCards() {
        return numTotalCards;
    }
}
