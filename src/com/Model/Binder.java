package com.Model;

/**
 * A Binder that can hold a maximum of 20 cards.
 * Cards may repeat, and user may trade cards
 * within these binders.
 * @author JR Santiago
 */
public class Binder {
    protected String name;
    protected Card[] cards;
    protected int numTotalCards;
    private Trader trader;

    /**
     * Creates a new binder given a name.
     * @param name name of the new binder
     */
    public Binder(String name) {
        this.name = name;
        this.cards = new Card[20];
        this.numTotalCards = 0;
        this.trader = null;
    }

    /**
     * Searches for a card in the binder given a name.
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
     * Adds a card to the binder if there is still space.
     * @param card card to be added
     */
    public void addCard(Card card) {
        if(this.numTotalCards < 20){
            this.cards[numTotalCards] = card;
            numTotalCards++;
            Sorter.sortCards(this.cards, this.numTotalCards);
        }
    }

    /**
     * Removes a card in from the binder and
     * transfers it back to the collection.
     * @param cardIndexBin the index of the card in the binder
     * @param collection the collection where the card will be transferred to
     */
    public void removeCard(int cardIndexBin, CardCollection collection) {
        // search for card in the collection and increment its count by 1
        int cardIndexCol = collection.searchCard(this.cards[cardIndexBin].getName());
        collection.getCards().get(cardIndexCol).increaseCount(1);
        // move succeeding cards of removed card one index down
        for(int i = cardIndexBin; i < this.numTotalCards - 1; i++)
            this.cards[i] = this.cards[i+1];
        this.numTotalCards--;
    }

    /**
     * Makes a trader object given an incoming card and outgoing card.
     * @param incomingCard the incoming card
     * @param outgoingCard the outgoing card
     */
    public void makeTrade(Card incomingCard, Card outgoingCard) {
        this.trader = new Trader(incomingCard, outgoingCard);
    }

    /**
     * Gets the name of the binder.
     * @return the name of the binder
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the card array of the binder.
     * @return the card array of the binder
     */
    public Card[] getCards() {
        return cards;
    }

    /**
     * Gets the total number of cards in the binder.
     * @return the total number of cards in the binder
     */
    public int getNumTotalCards() {
        return numTotalCards;
    }

    /**
     * Gets the trader object of the binder.
     * @return trader object of the binder
     */
    public Trader getTrader() {
        return trader;
    }
}
