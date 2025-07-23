package com.Model;

public class RaresBinder extends SellableBinder{
    public RaresBinder(String name){
        super(name);
        this.tax = 0.10;
    }

    public void addCard(Card card){
        if(card.getRarity().getIntRep() >= 3){
            super.addCard(card);
            //verify if card was added before increasing total price
            if(this.searchCard(card.getName()) != -1)
                this.price += card.getIncValue();
        }
    }
}
