package com.Model;
import java.util.ArrayList;
import java.util.Objects;

public class CardCollection {
    private ArrayList<Card> cards;
    private int numUniqueCards;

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
        Sorter.sortCards(this.cards);
    }

    public void removeCard(String name){
        int index = searchCard(name);

        if (this.cards.get(index).getCount() > 0){
            this.cards.get(index).decreaseCount(1);;
        }
        /* else {
            this.cards.remove(index);
            this.numIndivCards--;
        } */
    }

    public void transferToBinder(int cardIndexCol, Binder binder) {
        Card cardToTransfer = new Card(this.cards.get(cardIndexCol).getName(),
                                       this.cards.get(cardIndexCol).getRarity().getIntRep(),
                                       this.cards.get(cardIndexCol).getVariant().getIntRep(),
                                       this.cards.get(cardIndexCol).getOrigValue());
        binder.addCard(cardToTransfer);
        this.cards.get(cardIndexCol).decreaseCount(1);
    }

    public void transferToDeck(int cardIndexCol, Deck deck) {
        Card cardToTransfer = new Card(this.cards.get(cardIndexCol).getName(),
                                       this.cards.get(cardIndexCol).getRarity().getIntRep(),
                                       this.cards.get(cardIndexCol).getVariant().getIntRep(),
                                       this.cards.get(cardIndexCol).getOrigValue());
        cardToTransfer.setCount(1);
        deck.addCard(cardToTransfer);
        this.cards.get(cardIndexCol).decreaseCount(1);
    }

    public boolean hasAvailableCards() {
        for(int i = 0; i < this.numUniqueCards; i++){
            if(this.cards.get(i).getCount() > 0)
                return true;
        }
        return false;
    }

    public ArrayList<Card> getCards() {
        return this.cards;
    }

    public int getNumUniqueCardsCards() {
        return this.numUniqueCards;
    }
}
