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
        super.removeCard(cardIndexBin, cardCollection);
        this.price -= this.cards[cardIndexBin].getIncValue();
    }

    public double getPrice() {
        return price;
    }

    public double getTax() {
        return tax;
    }
}
