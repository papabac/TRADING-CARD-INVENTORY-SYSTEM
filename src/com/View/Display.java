package com.View;

import com.Controller.MainMenu;
import com.Model.*;

public class Display {
    public void displayMainMenu(MainMenu mainMenu){
        System.out.println("*=====================================*");
        System.out.println("|              MAIN MENU              |");
        System.out.println("*=====================================*");

        for(int i = 0; i < mainMenu.getNumOptions(); i++){
            System.out.println(" [" + (i+1) + "] " + mainMenu.getOptions().get(i));
        }
        System.out.println(" [0] Exit");
        System.out.println("*=====================================*");
    }

    public void displayManageCardsMenu(){
        System.out.println("*-------------------------------------*");
        System.out.println("|             MANAGE CARDS            |");
        System.out.println("*-------------------------------------*");
        System.out.println(" [1] View cards");
        System.out.println(" [2] Increase card count");
        System.out.println(" [3] Decrease card count");
        System.out.println(" [0] Back");
        System.out.println("*-------------------------------------*");
    }

    public void displayManageBindersMenu(){
        System.out.println("*-------------------------------------*");
        System.out.println("|            MANAGE BINDERS           |");
        System.out.println("*-------------------------------------*");
        System.out.println(" [1] View binders");
        System.out.println(" [2] Create binder");
        System.out.println(" [3] Delete binder");
        System.out.println(" [0] Back");
        System.out.println("*-------------------------------------*");
    }

    public void displayManageDecksMenu(){
        System.out.println("*-------------------------------------*");
        System.out.println("|             MANAGE DECKS            |");
        System.out.println("*-------------------------------------*");
        System.out.println(" [1] View decks");
        System.out.println(" [2] Create deck");
        System.out.println(" [3] Delete deck");
        System.out.println(" [0] Back");
        System.out.println("*-------------------------------------*");
    }

    public void displayCollection(CardCollection collection){
        System.out.println("+-------------------------------------+");
        for(int i = 0; i < collection.getNumUniqueCards(); i++){
            System.out.println("Card " + (i+1) + ": " + collection.getCards().get(i).getName());
        }
        System.out.println("+-------------------------------------+");
    }

    public void displayAvailableCards(CardCollection collection) {
        System.out.println("+-------------------------------------+");
        if(collection.hasAvailableCards()) {
            int j = 1;
            for (int i = 0; i < collection.getNumUniqueCards(); i++) {
                if (collection.getCards().get(i).getCount() > 0) {
                    System.out.println("Card " + j + ": " + collection.getCards().get(i).getName());
                    j++;
                }
            }
        }
        else {
            System.out.println("No available cards.");
        }
        System.out.println("+-------------------------------------+");
    }

    public void displayCard(Card card){
        System.out.println("+-------------------------------------+");
        System.out.println("             CARD DETAILS");
        System.out.println(" Card Name: " + card.getName());
        System.out.println(" Rarity: " + card.getRarity().getStringRep());
        System.out.println(" Variant: " + card.getVariant().getStringRep());
        System.out.println(" Original Value: $" + card.getOrigValue());
        System.out.println(" Real Value: $" + card.getIncValue());
        System.out.println(" Count: " + card.getCount());
        System.out.println("+-------------------------------------+");
    }

    public void displayBinderNames(BinderCollection binderCol){
        for(int i = 0; i < binderCol.getNumBinders(); i++){
            System.out.println(" [" + (i+1) + "] " + binderCol.getBinders().get(i).getName());
        }
    }

    public void displayBinder(Binder binder){
        System.out.println("+-------------------------------------+");
        if(binder.getNumTotalCards() > 0){
            for (int i = 0; i < binder.getNumTotalCards(); i++) {
                System.out.println(" Card " + (i + 1) + ": " + binder.getCards()[i].getName());
            }
        }
        else {
            System.out.println("This binder is empty.");
        }
        System.out.println("+-------------------------------------+");
    }

    public void displayDeckNames(DeckCollection deckCol){
        for(int i = 0; i < deckCol.getNumDecks(); i++){
            System.out.println(" [" + (i+1) + "] " + deckCol.getDecks().get(i).getName());
        }
    }

    public void displayDeck(Deck deck){
        System.out.println("+-------------------------------------+");
        if(deck.getNumTotalCards() > 0){
            for (int i = 0; i < deck.getNumTotalCards(); i++) {
                System.out.println(" Card " + (i + 1) + ": " + deck.getCards()[i].getName());
            }
        }
        else {
            System.out.println("This deck is empty.");
        }
        System.out.println("+-------------------------------------+");
    }

    public void displayTradeResults(Trader trader) {
        System.out.println("+=====================================+");
        System.out.println("             TRADE RESULTS");
        System.out.println(" INCOMING CARD: ");
        displayCard(trader.getIncomingCard());
        System.out.println(" OUTGOING CARD: ");
        displayCard(trader.getOutgoingCard());
        System.out.println(" VALUE DIFFERENCE: $" + trader.getValueDifference());
        System.out.println("+=====================================+");
    }
}
