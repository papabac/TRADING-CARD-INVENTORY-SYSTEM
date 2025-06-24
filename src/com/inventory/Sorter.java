package com.inventory;
import java.util.ArrayList;
import java.util.Comparator;


public class Sorter {

    public void sortCards(ArrayList<Card> cards){

        cards.sort(Comparator.comparing(Card::getName));

    }

    public void sortBinders(){

    }

    public void sortDecks(){

    }


}
