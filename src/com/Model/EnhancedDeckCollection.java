package com.Model;

import java.util.ArrayList;

public class EnhancedDeckCollection extends DeckCollection{

    private ArrayList<SellableDeck> sellableDecks;

    EnhancedDeckCollection(){
        super();
        sellableDecks = new ArrayList<SellableDeck>();
    }
}
