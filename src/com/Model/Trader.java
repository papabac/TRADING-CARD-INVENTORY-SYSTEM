package com.Model;

/**
 * Represents a trader that stores in the incoming and outgoing card,
 * checks if the value difference is greater than $1, and
 * facilitates the transferring of cards.
 * @author Adrian Bacolod
 * @author JR Santiago
 */
public class Trader {
    protected Card incomingCard;
    protected Card outgoingCard;
    protected double valueDifference;

    /**
     * Creates a trader object given the incoming and outgoing card.
     * @param incomingCard the incoming card
     * @param outgoingCard the outgoing card
     */
    public Trader (Card incomingCard, Card outgoingCard) {
        this.incomingCard = incomingCard;
        this.outgoingCard = outgoingCard;
        this.valueDifference = Math.abs(incomingCard.getIncValue() - outgoingCard.getIncValue());
    }

    /**
     * Checks if the difference of the two cards' values
     * is greater than or equal to $1
     * @return true if the difference is greater than or equal to $1
     *         and false if otherwise
     */
    public boolean compareValue() { //true if difference is greater than or equal to value
        return this.valueDifference >= 1;
    }

    /**
     * Transfers the incoming card from collection to the binder
     * and removes the outgoing card from the binder.
     * @param collection the collection where the incoming card will come from
     * @param binder the binder where the incoming card will be transferred to
     */
    public void switchCards(CardCollection collection, Binder binder) {
        // remove outgoing card
        int cardIndexBinder = binder.searchCard(this.outgoingCard.getName());
        binder.removeCard(cardIndexBinder, collection);
        collection.removeCard(this.outgoingCard.getName());
        // add incoming card to binder
        int cardIndexCollection = collection.searchCard(this.incomingCard.getName());
        collection.transferToBinder(cardIndexCollection, binder);
    }

    /**
     * Gets the incoming card.
     * @return the incoming card
     */
    public Card getIncomingCard() {
        return incomingCard;
    }

    /**
     * Gets the outgoing card.
     * @return the outgoing card
     */
    public Card getOutgoingCard() {
        return outgoingCard;
    }

    /**
     * Gets the value difference.
     * @return the value difference
     */
    public double getValueDifference() {
        return valueDifference;
    }
}
