package com.inventory;

public class Trader {
    private Card incomingCard;
    private Card outgoingCard;

    public Trader (Card incomingCard, Card outgoingCardCard) {
        this.incomingCard = incomingCard;
        this.outgoingCard = outgoingCardCard;
    }

    /*
    public boolean compareValue() {

    }

    public void switchCards(CardCollection collection, Binder binder) {

    }
    */

    public Card getIncomingCard() {
        return incomingCard;
    }

    public Card getOutgoingCard() {
        return outgoingCard;
    }
}
