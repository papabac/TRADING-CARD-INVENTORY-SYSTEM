package com.Model;

public class SellableDeck extends Deck{

    private double price;

    public SellableDeck(String name){
        super(name);
        this.price = 0;
    }

    public void addCard(Card card){
        super.addCard(card);
        this.price += card.getIncValue();
    }

    public void removeCard(int cardIndexDeck, CardCollection cardCollection){
        this.price -= this.cards[cardIndexDeck].getIncValue();
        super.removeCard(cardIndexDeck, cardCollection);
    }

    public double getPrice() {
        return this.price;
    }
}
