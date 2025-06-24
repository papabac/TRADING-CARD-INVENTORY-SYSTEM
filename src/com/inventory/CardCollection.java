package com.inventory;
import java.util.ArrayList;

public class CardCollection {
    public ArrayList<Card> cards;
    public int numIndivCards;

    public CardCollection(){

        this.cards = new ArrayList<>();
        this.numIndivCards = 0;
    }

    public int searchCard(String name) {
        String lowercaseName = name.toLowerCase();

        for(int i = 0; i < numIndivCards; i++)
            if(this.cards.get(i).getName().toLowerCase().equals(lowercaseName)) {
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

        if (this.cards.get(index).getCount() != 0){
            this.cards.get(index).decreaseCount(1);
        }

        else {
            this.cards.remove(index);

        }

    }

    public ArrayList<Card> getCards() {
        return cards;
    }

    public int getNumIndivCards() {
        return numIndivCards;
    }
}
