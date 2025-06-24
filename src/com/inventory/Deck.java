package com.inventory;

public class Deck {
    private String name;
    private Card[] cards;
    private int numTotalCards;

    public Deck(String name) {
        this.name = name;
        this.cards = new Card[10];
        this.numTotalCards = 0;
    }

    public void addCard(Card card) {
        this.cards[numTotalCards] = card;
        this.numTotalCards++;
    }

    public int searchCard(String name) {
        String lowercaseName = name.toLowerCase();

        for(int i = 0; i < this.numTotalCards; i++) {
            if(cards[i].getName().toLowerCase().equals(lowercaseName))
                return i;
        }
        return -1;
    }

    public void removeCard(int cardIndexDeck, CardCollection collection) {
        int cardIndexCol = collection.searchCard(this.cards[cardIndexDeck].getName());
        collection.getCards().get(cardIndexCol).increaseCount(1);

        for(int i = cardIndexDeck; i < this.numTotalCards - 1; i++)
            this.cards[i] = this.cards[i+1];
        this.numTotalCards--;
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
}
