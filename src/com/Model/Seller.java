package com.Model;

public class Seller {
    private static double totalMoney;

    public Seller(){
        totalMoney = 0;
    }

    public void sellCard(Card card){

    }

    public void sellBinder(SellableBinder sellableBinder){

    }

    public void sellDeck(SellableDeck sellableDeck){

    }

    public static double getTotalMoney() {
        return totalMoney;
    }
}
