package com.Model;

public class PauperBinder extends SellableBinder{
    public PauperBinder(String name){
        super(name);
    }

    public void addCard(Card card){
        if(card.getRarity().getIntRep() <= 2){
            super.addCard(card);
            //verify if card was added before increasing total price
            if(this.searchCard(card.getName()) != -1)
                this.price += card.getIncValue();
        }
    }
}
