package com.Model;

/**
 * This class represents binders that are sellable
 * and is an extension of the Binder model
 * @author JR Santiago
 */
public abstract class SellableBinder extends Binder{
    protected double price;
    protected double tax;

    /**
     * Creates a new sellable binder with the name
     * and the price and tax of the deck is set to 0
     * @param name is the name of the sellable binder
     */
    public SellableBinder(String name){
        super(name);
        this.price = 0;
        this.tax = 0;
    }

    /**
     * Removes a card from the binder, is placed back
     * in the collection and decreases the price of the deck
     * @param cardIndexBin index of the card to be removed
     * @param cardCollection is the collection of cards
     */
    @Override
    public void removeCard(int cardIndexBin, CardCollection cardCollection){
        this.price -= this.cards[cardIndexBin].getIncValue();
        super.removeCard(cardIndexBin, cardCollection);
    }

    /**
     * Gets the price of the binder
     * @return price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Gets the tax of the binder
     * @return tax
     */
    public double getTax() {
        return tax;
    }
}
