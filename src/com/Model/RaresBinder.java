package com.Model;

/**
 * This class represents binders that are sellable
 * and only contain rare and legendary cards of any
 * variant. There is an additional 10% handling fee in this binder.
 * @author JR Santiago
 */
public class RaresBinder extends SellableBinder{

    /**
     * Creates a new rares binder using the binder name,
     * tax is set to 0.10
     * @param name is the name of binder
     */
    public RaresBinder(String name){
        super(name);
        this.tax = 0.10;
    }

    /**
     * Adds a card to the binder if card rarity is rare
     * or legendary and adds to the price of the binder
     * @param card is the card to be added to the binder
     */
    @Override
    public void addCard(Card card){
        if(card.getRarity().getIntRep() >= 3){
            super.addCard(card);
            //verify if card was added before increasing total price
            if(this.searchCard(card.getName()) != -1)
                this.price += card.getIncValue();
        }
    }
}
