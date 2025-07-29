package com.Model;

public class Seller {
    private static double totalMoney;

    public Seller(){
        totalMoney = 0;
    }

    public static void sellCard(Card card){
        totalMoney += card.getIncValue();
    }

    public static double sellBinder(BinderCollection binderCollection, SellableBinder sellableBinder){
        double totalReceived = 0;
        totalReceived += sellableBinder.getPrice();
        totalReceived += sellableBinder.getPrice() * sellableBinder.getTax();
        totalMoney += totalReceived;
        binderCollection.removeBinder(sellableBinder);

        return totalReceived;
    }

    public static double sellDeck(DeckCollection deckCollection, SellableDeck sellableDeck){
        totalMoney += sellableDeck.getPrice();
        deckCollection.removeDeck(sellableDeck);
        return sellableDeck.getPrice();
    }

    public static double getTotalMoney() {
        return totalMoney;
    }
}
