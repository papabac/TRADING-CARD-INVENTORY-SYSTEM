package com.Model;
import java.util.ArrayList;

public class CardCollection {
    private ArrayList<Card> cards;
    private int numUniqueCards;
    private int numTotalCards;

    public CardCollection(){
        this.cards = new ArrayList<>();
        this.numUniqueCards = 0;
    }

    public int searchCard(String name) {
        for(int i = 0; i < numUniqueCards; i++)
            if(this.cards.get(i).getName().equalsIgnoreCase(name)) {
                return i;
            }
        return -1;
    }

    public void addCard(Card card){
        this.cards.add(card);
        this.numUniqueCards++;
        this.numTotalCards += card.getCount();
    }

    public void removeCard(String name){
        int index = searchCard(name);

        if (this.cards.get(index).getCount() > 0){
            this.cards.get(index).decreaseCount(1);
            this.numTotalCards--;
        }
        /* else {
            this.cards.remove(index);
            this.numIndivCards--;
        } */
    }

    public void transferToBinder(int cardIndexCol, Binder binder) {
        Card cardToTransfer = this.cards.get(cardIndexCol);
        cardToTransfer.setCount(1);
        binder.addCard(cardToTransfer);
        this.cards.get(cardIndexCol).decreaseCount(1);
        this.numUniqueCards--;
    }

    public void transferToDeck(int cardIndexCol, Deck deck) {
        Card cardToTransfer = this.cards.get(cardIndexCol);
        cardToTransfer.setCount(1);
        deck.addCard(cardToTransfer);
        this.cards.get(cardIndexCol).decreaseCount(1);
        this.numUniqueCards--;
    }

    public ArrayList<Card> getCards() {
        return this.cards;
    }

    public int getNumUniqueCardsCards() {
        return this.numUniqueCards;
    }

    public int getNumTotalCards() {
        return this.numTotalCards;
    }
}
