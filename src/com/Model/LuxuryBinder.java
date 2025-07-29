package com.Model;

/**
 * This class represents binders that are sellable
 * and only contain variant cards that are not
 * normal. There is an additional 10% handling fee in this binder.
 * User can also set the price of this binder as long as it is
 * not lower than the total real value of cards inside the binder
 * @author JR Santiago
 */

public class LuxuryBinder extends SellableBinder{

    /**
     * Creates a new luxury binder using the binder name
     * tax is set to 0.10
     * @param name is the name of binder
     */

    public LuxuryBinder(String name){
        super(name);
        this.tax = 0.10;
    }

    /**
     * Adds a card to the binder if card variant is not
     * normal and adds to the price of the binder
     * @param card is the card to be added to the binder
     */

    public void addCard(Card card){
        if(card.getVariant().getIntRep() > 1){
            super.addCard(card);
            //verify if card was added before increasing total price
            if(this.searchCard(card.getName()) != -1)
                this.price += card.getIncValue();
        }
    }

    /**
     * Sets the price of the binder
     * @param price is the price to be given to the binder
     */

    public void setPrice(double price){
        this.price = price;
    }
}
