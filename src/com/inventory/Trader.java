package com.inventory;

public class Trader {
    private Card incomingCard;
    private Card outgoingCard;

    public Trader (Card incomingCard, Card outgoingCardCard) {
        this.incomingCard = incomingCard;
        this.outgoingCard = outgoingCardCard;
    }


    public boolean compareValue() { //true if difference is greater than or equal to value

    return this.outgoingCard.getIncValue() - this.incomingCard.getIncValue() >= 1;

    }


    public void switchCards(CardCollection collection, Binder binder) {


        //outgoing card
        int cardIndexBinder = binder.searchCard(this.outgoingCard.getName());
        binder.removeCard(cardIndexBinder, collection);
        collection.removeCard(this.outgoingCard.getName());


        //ingoing card
        int cardIndexCollection = collection.searchCard(this.incomingCard.getName());
        collection.getCards().get(cardIndexCollection).decreaseCount(1);
        binder.addCard(incomingCard);
    }


    public Card getIncomingCard() {
        return incomingCard;
    }

    public Card getOutgoingCard() {
        return outgoingCard;
    }
}
