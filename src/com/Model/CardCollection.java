package com.Model;
import java.util.ArrayList;

public class CardCollection {
    private ArrayList<Card> cards;
    private int numIndivCards;

    public CardCollection(){
        this.cards = new ArrayList<>();
        this.numIndivCards = 0;
    }

    public int searchCard(String name) {
        for(int i = 0; i < numIndivCards; i++)
            if(this.cards.get(i).getName().equalsIgnoreCase(name)) {
                return i;
            }
        return -1;
    }

    public void addCard(Card card){
        this.cards.add(card);
        this.numIndivCards++;
    }

    public void removeCard(String name){
        int index = searchCard(name);

        if (this.cards.get(index).getCount() > 0){
            this.cards.get(index).decreaseCount(1);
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
    }

    public void transferToDeck(int cardIndexCol, Deck deck) {
        Card cardToTransfer = this.cards.get(cardIndexCol);
        cardToTransfer.setCount(1);
        deck.addCard(cardToTransfer);
        this.cards.get(cardIndexCol).decreaseCount(1);
    }

    public ArrayList<Card> getCards() {
        return cards;
    }

    public int getNumIndivCards() {
        return numIndivCards;
    }
}
