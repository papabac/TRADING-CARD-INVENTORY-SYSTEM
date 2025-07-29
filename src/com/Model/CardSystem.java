package com.Model;

public class CardSystem {
    private MainMenu mainMenu;
    private CardCollection cardCollection;
    private BinderCollection binderCollection;
    private DeckCollection deckCollection;

    public CardSystem(){
        mainMenu = new MainMenu();
        cardCollection = new CardCollection();
        binderCollection = new BinderCollection();
        deckCollection = new DeckCollection();

        //for testing
        Deck deck = new SellableDeck("lol");
        deck.addCard(new Card("lol", 1,1,1));
        deckCollection.addDeck(deck);
    }

    public MainMenu getMainMenu() {
        return mainMenu;
    }

    public CardCollection getCardCollection() {
        return cardCollection;
    }

    public BinderCollection getBinderCollection() {
        return binderCollection;
    }

    public DeckCollection getDeckCollection() {
        return deckCollection;
    }
}
