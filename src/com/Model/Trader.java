package com.Model;

public class Trader {
    private Card incomingCard;
    private Card outgoingCard;
    private double valueDifference;

    public Trader (Card incomingCard, Card outgoingCardCard) {
        this.incomingCard = incomingCard;
        this.outgoingCard = outgoingCardCard;
        this.valueDifference = Math.abs(incomingCard.getIncValue() - outgoingCardCard.getIncValue());
    }

    public boolean compareValue() { //true if difference is greater than or equal to value
        return this.valueDifference >= 1;
    }


    public void switchCards(CardCollection collection, Binder binder) {
        //outgoing card
        int cardIndexBinder = binder.searchCard(this.outgoingCard.getName());
        binder.removeCard(cardIndexBinder, collection);
        collection.removeCard(this.outgoingCard.getName());
        //incoming card
        int cardIndexCollection = collection.searchCard(this.incomingCard.getName());
        collection.transferToBinder(cardIndexCollection, binder);
    }

    public Card getIncomingCard() {
        return incomingCard;
    }

    public Card getOutgoingCard() {
        return outgoingCard;
    }

    public double getValueDifference() {
        return valueDifference;
    }
}
