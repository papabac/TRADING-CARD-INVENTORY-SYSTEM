package com.inventory;
import java.util.ArrayList;
import java.util.Comparator;

public class Sorter {

    public static void sortCards(ArrayList<Card> cards){
        cards.sort(Comparator.comparing(Card::getName));
    }

    public static void sortCards(Card[] cards, int numCards) {
        for(int i = 0; i < numCards - 1; i++) {
            int minIndex = i;
            for(int j = i + 1; j < numCards; j++) {
                if(cards[j].getName().compareToIgnoreCase(cards[minIndex].getName()) < 0)
                    minIndex = j;
            }
            if (minIndex != i) {
                Card temp = cards[i];
                cards[i] = cards[minIndex];
                cards[minIndex] = temp;
            }
        }
    }

    public static void sortBinders(ArrayList<Binder> binders){
        binders.sort(Comparator.comparing(Binder::getName));
    }

    public static void sortDecks(ArrayList<Deck> decks){
        decks.sort(Comparator.comparing(Deck::getName));
    }


}
