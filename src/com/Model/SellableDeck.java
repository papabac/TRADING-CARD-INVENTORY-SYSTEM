package com.Model;

public class SellableDeck extends Deck{

    private double price;

    public SellableDeck(String name){
        super(name);
        this.price = 0;
    }

    public double getPrice() {
        return this.price;
    }

    public void addCard(Card card){
        super.addCard(card);
        this.price += card.getIncValue();
    }
}
