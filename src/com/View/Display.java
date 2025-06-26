package com.View;

import com.Model.*;

public class Display {
    public void displayCollection(CardCollection collection){
        for(int i = 0; i < collection.getNumIndivCards(); i++){
            System.out.println("Card " + (i+1) + ": " + collection.getCards().get(i).getName());
        }
    }

    public void displayAvailableCards(CardCollection collection) {
        int availableCount = 0;
        for(int i = 0; i < collection.getNumIndivCards(); i++){
            if(collection.getCards().get(i).getCount() > 0){
                System.out.println("Card " + (i+1) + ": " + collection.getCards().get(i).getName());
                availableCount++;
            }
        }
        if(availableCount == 0) {
            System.out.println("No available Cards.");
        }
    }

    public void displayCard(Card card){
        System.out.println("\nCard Name: " + card.getName());
        System.out.println("Rarity: " + card.getRarity().getStringRep());
        System.out.println("Variant: " + card.getVariant().getStringRep());
        System.out.println("Original Value: " + card.getOrigValue());
        System.out.println("Real Value: " + card.getIncValue());
        System.out.println("Count: " + card.getCount() + "\n");
    }

    public void displayBinderNames(BinderCollection binderCol){
        for(int i = 0; i < binderCol.getNumBinders(); i++){
            System.out.println("[" + (i+1) + "] " + binderCol.getBinders().get(i).getName());
        }
    }

    public void displayBinder(Binder binder){
        Card[] binderCards = binder.getCards(); //so do we do this?
        for (int i = 0; i < binder.getNumTotalCards(); i++){
            System.out.println("Card " + (i+1) + ": " + binderCards[i].getName());
        }
    }

    public void displayDeckNames(DeckCollection deckCol){
        for(int i = 0; i < deckCol.getNumDecks(); i++){
            System.out.println("[" + (i+1) + "] " + deckCol.getDecks().get(i).getName());
        }
    }

    public void displayDeck(Deck deck){
        int counter = 1;
        Card[] deckCards = deck.getCards(); //so do we do this?
        for (int i = 0; i < deck.getNumTotalCards(); i++){
            System.out.println("Card Name " + counter + ": " + deckCards[i].getName());
            counter++;
        }
    }
}
