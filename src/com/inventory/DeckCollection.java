package com.inventory;
import java.util.ArrayList;

public class DeckCollection {
    private ArrayList<Deck> decks;
    private int numDecks;

    public DeckCollection() {
        this.numDecks = 0;
    }

    public int searchDeck(String name) {
        String lowercaseName = name.toLowerCase();

        for(int i = 0; i < numDecks; i++)
            if(this.decks.get(i).getName().toLowerCase().equals(lowercaseName)) {
                return i;
            }
        return -1;
    }

    public void createDeck(String name) {
        this.decks.add(new Deck(name));
        numDecks++;
    }

    public void deleteDeck(int deckIndex, CardCollection collection) {
        int cardIndexCol;
        Deck deletedDeck = this.decks.remove(deckIndex);

        for(int i = 0; i < deletedDeck.getNumTotalCards(); i++) {
            cardIndexCol = collection.searchCard(deletedDeck.getCards()[i].getName());
            collection.getCards().get(cardIndexCol).increaseCount(1);
        }
        this.numDecks--;
    }


    public ArrayList<Deck> getDecks() {
        return decks;
    }

    public int getNumDecks() {
        return numDecks;
    }
}
