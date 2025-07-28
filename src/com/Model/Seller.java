package com.Model;

public class Seller {
    private static double totalMoney;

    public Seller(){
        totalMoney = 0;
    }

    public static void sellCard(Card card){

        totalMoney += card.getIncValue();

    }

    public static void sellBinder(SellableBinder sellableBinder){

        totalMoney += sellableBinder.getPrice();
    }

    public static void sellDeck(SellableDeck sellableDeck){

        totalMoney += sellableDeck.getPrice();

    }

    public static double getTotalMoney() {
        return totalMoney;
    }
}
