package com.Model;

/**
 * This class represents decks that are sellable
 * and is an extension of the Deck model
 * @author Adrian Bacolod
 */
public class SellableDeck extends Deck{

    private double price;

    /**
     * Creates a new sellable deck with the name
     * and the price of the deck is set to 0
     * @param name is the name of the deck
     */
    public SellableDeck(String name){
        super(name);
        this.price = 0;
    }

    /**
     * Adds a card to the deck and increases the price
     * of the deck
     * @param card is the card to be added to the deck
     */
    @Override
    public void addCard(Card card){
        super.addCard(card);
        this.price += card.getIncValue();
    }

    /**
     * Removes a card from the deck, is placed back
     * in the collection and decreases the price of the deck
     * @param cardIndexDeck index of the card to be removed
     * @param cardCollection is the collection of cards
     */
    @Override
    public void removeCard(int cardIndexDeck, CardCollection cardCollection){
        this.price -= this.cards[cardIndexDeck].getIncValue();
        super.removeCard(cardIndexDeck, cardCollection);
    }

    /**
     * Gets the price of the deck
     * @return price
     */
    public double getPrice() {
        return this.price;
    }
}
