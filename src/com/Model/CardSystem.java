package com.Model;

/**
 * A class/holder that holds the collections
 * and the main menu
 * @author JR Santiago
 */

public class CardSystem {
    private MainMenu mainMenu;
    private CardCollection cardCollection;
    private BinderCollection binderCollection;
    private DeckCollection deckCollection;

    /**
     * Creates a card system and initializes the
     * collections and the main menu model
     */

    public CardSystem(){
        mainMenu = new MainMenu();
        cardCollection = new CardCollection();
        binderCollection = new BinderCollection();
        deckCollection = new DeckCollection();
    }

    /**
     * Gets the main menu model.
     * @return MainMenu model
     */

    public MainMenu getMainMenu() {
        return mainMenu;
    }

    /**
     * Gets the card collection.
     * @return CardCollection model
     */

    public CardCollection getCardCollection() {
        return cardCollection;
    }

    /**
     * Gets the binder collection
     * @return BinderCollection model
     */

    public BinderCollection getBinderCollection() {
        return binderCollection;
    }

    /**
     * Gets the deck collection.
     * @return DeckCollection model
     */

    public DeckCollection getDeckCollection() {
        return deckCollection;
    }
}
