package com.Model;

/**
 * This class represents binders that are sellable
 * and only contain common and uncommon cards.
 * There is no handling fee in this binder.
 * @author JR Santiago
 */
public class PauperBinder extends SellableBinder{

    /**
     * Creates a new pauper binder using the binder name,
     * @param name is the name of binder
     */
    public PauperBinder(String name){
        super(name);
    }

    /**
     * Adds a card to the binder if card rarity is common
     * or uncommon and adds to the price of the binder
     * @param card is the card to be added to the binder
     */
    @Override
    public void addCard(Card card){
        if(card.getRarity().getIntRep() <= 2){
            super.addCard(card);
            //verify if card was added before increasing total price
            if(this.searchCard(card.getName()) != -1)
                this.price += card.getIncValue();
        }
    }
}
