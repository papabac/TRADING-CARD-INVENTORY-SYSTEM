package com.Model;
import java.util.ArrayList;
import java.util.Comparator;

/**
 * A class used to sort arrays or array lists in the system.
 * @author Adrian Bacolod
 * @author JR Santiago
 */
public class Sorter {

    /**
     * Sorts an array list of cards by name alphabetically
     * @param cards the array list of cards to be sorted
     */
    public static void sortCards(ArrayList<Card> cards){
        cards.sort(Comparator.comparing(Card::getName));
    }

    /**
     * Sorts an array of cards by name alphabetically
     * @param cards the array of cards to be sorted
     */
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

    /**
     * Sorts an array list of binders by name alphabetically
     * @param binders the array list of binders to be sorted
     */
    public static void sortBinders(ArrayList<Binder> binders){
        binders.sort(Comparator.comparing(Binder::getName));
    }

    /**
     * Sorts an array list of decks by name alphabetically
     * @param decks the array list of decks to be sorted
     */
    public static void sortDecks(ArrayList<Deck> decks){
        decks.sort(Comparator.comparing(Deck::getName));
    }
}
