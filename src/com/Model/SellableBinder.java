package com.Model;

public abstract class SellableBinder extends Binder{
    protected double price;
    protected double tax;

    public SellableBinder(String name){
        super(name);
        this.price = 0;
        this.tax = 0;
    }

    public void removeCard(int cardIndexBin, CardCollection cardCollection){
        this.price -= this.cards[cardIndexBin].getIncValue();
        super.removeCard(cardIndexBin, cardCollection);
    }

    public double getPrice() {
        return price;
    }

    public double getTax() {
        return tax;
    }
}
