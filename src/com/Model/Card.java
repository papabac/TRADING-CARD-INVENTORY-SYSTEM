package com.Model;

/**
 * Represents a card in the user's collection.
 * It can increase or decrease its own count.
 * @author Adrian Bacolod
 */
public class Card {
    private String name;
    private Rarity rarity;
    private Variant variant;
    private double origValue;
    private double incValue;
    private int count;

    /**
     * Creates a card with a given name, rarity
     * @param name Name of the card
     * @param rarity Integer representation of card rarity
     * @param variant Integer representation of card variant
     * @param origValue Original dollar value of the card
     */
    public Card(String name, int rarity, int variant, double origValue){
        this.name = name;
        this.origValue = origValue;
        this.rarity = new Rarity(rarity);
        this.variant = new Variant(variant);
        this.count = 1;
        // computing increased value
        if (this.rarity.getIntRep() <= 2) {
            this.incValue = this.origValue;
        }
        else {
            this.incValue = this.variant.getValueInc() * this.origValue + this.origValue;
        }
    }

    /**
     * Increases count of the card
     * @param count Number to increase count
     */
    public void increaseCount(int count){
        this.count = this.count + count;
    }

    /**
     * Decreases count of the card
     * @param count Number to decrease count
     */
    public void decreaseCount(int count){
        this.count = this.count - count;
    }

    /**
     * Gets the name of the card
     * @return name of the card
     */
    public String getName() {
        return this.name;
    }

    /**
     * Gets the rarity of the card
     * @return Card rarity
     */
    public Rarity getRarity() {
        return this.rarity;
    }

    /**
     * Gets the variant of the card
     * @return Card variant
     */
    public Variant getVariant() {
        return this.variant;
    }

    /**
     * Gets the original value of the card
     * @return original value of the card
     */
    public double getOrigValue() {
        return this.origValue;
    }

    /**
     * Gets the increased value of the card
     * @return increased value of the card
     */
    public double getIncValue() {
        return this.incValue;
    }

    /**
     * Gets the count of the card
     * @return count of the card
     */
    public int getCount() {
        return this.count;
    }

    /**
     * Sets count of the card
     * @param count count of the card to set
     */
    public void setCount(int count) {
        this.count = count;
    }
}
