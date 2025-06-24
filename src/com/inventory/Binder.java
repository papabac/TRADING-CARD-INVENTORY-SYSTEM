package com.inventory;

public class Binder {
    private String name;
    private Card[] cards;
    private int numTotalCards;
    private Trader trader;

    public Binder(String name) {
        this.name = name;
        this.cards = new Card[20];
        this.numTotalCards = 0;
        this.trader = null;
    }

    public int searchCard(String name) {
        String lowercaseName = name.toLowerCase();

        for(int i = 0; i < this.numTotalCards; i++) {
            if(cards[i].getName().toLowerCase().equals(lowercaseName))
                return i;
        }
        return -1;
    }

    public void addCard(Card card) {
        if(this.numTotalCards < 20){
            this.cards[numTotalCards] = card;
            numTotalCards++;
        }
    }

    public void removeCard(int cardIndexBin, CardCollection collection) {
        int cardIndexCol = collection.searchCard(this.cards[cardIndexBin].getName());
        collection.getCards().get(cardIndexCol).increaseCount(1);

        for(int i = cardIndexBin; i < this.numTotalCards - 1; i++)
            this.cards[i] = this.cards[i+1];
        this.numTotalCards--;
    }

    public void makeTrade(Card incomingCard, Card outgoingCard) {
        this.trader = new Trader(incomingCard, outgoingCard);
    }

    public String getName() {
        return name;
    }

    public Card[] getCards() {
        return cards;
    }

    public int getNumTotalCards() {
        return numTotalCards;
    }

    public Trader getTrader() {
        return trader;
    }
}
