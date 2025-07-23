package com.Model;

public class LuxuryBinder extends SellableBinder{
    public LuxuryBinder(String name){
        super(name);
        this.tax = 0.10;
    }

    public void addCard(Card card){
        if(card.getVariant().getIntRep() > 1){
            super.addCard(card);
            //verify if card was added before increasing total price
            if(this.searchCard(card.getName()) != -1)
                this.price += card.getIncValue();
        }
    }

    public void setPrice(double price){
        if(price >= this.price){
            this.price = price;
        }
    }
}
