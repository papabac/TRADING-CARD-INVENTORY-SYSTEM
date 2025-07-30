package com.Model;

/**
 * This class calculates and represents the total
 * money earned from selling items in the trading
 * card inventory system.
 * @author Adrian Bacolod
 */
public class Seller {
    private static double totalMoney;

    /**
     * Instantiates the total money to 0
     */
    public Seller(){
        totalMoney = 0;
    }

    /**
     * Adds to the total amount of money upon
     * selling a card.
     * @param card is the card to be sold
     */
    public static double sellCard(CardCollection cardCollection, Card card){
        cardCollection.removeCard(card.getName());
        totalMoney += card.getIncValue();
        return card.getIncValue();
    }

    /**
     * Adds to the total amount of money upon
     * selling a binder and removes binder from collection.
     * @param binderCollection is the binder collection
     * @param sellableBinder is the sellable binder to be sold
     * @return the total price of the binder
     */
    public static double sellBinder(BinderCollection binderCollection, SellableBinder sellableBinder){
        double totalReceived = 0;
        totalReceived += sellableBinder.getPrice();
        totalReceived += sellableBinder.getPrice() * sellableBinder.getTax();
        totalMoney += totalReceived;
        binderCollection.removeBinder(sellableBinder);

        return totalReceived;
    }

    /**
     * Adds to the total amount of money upon
     * selling a deck and removes deck from collection.
     * @param deckCollection is the deck collection
     * @param sellableDeck is the sellable deck to be sold
     * @return the total price of the deck
     */
    public static double sellDeck(DeckCollection deckCollection, SellableDeck sellableDeck){
        totalMoney += sellableDeck.getPrice();
        deckCollection.removeDeck(sellableDeck);
        return sellableDeck.getPrice();
    }

    /**
     * Gets the total money.
     * @return totalMoney
     */
    public static double getTotalMoney() {
        return totalMoney;
    }
}
