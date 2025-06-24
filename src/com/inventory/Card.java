package com.inventory;

public class Card {
    private String name;
    private Rarity rarity;
    private Variant variant;
    private double origValue;
    private double incValue;
    private int count;

    public Card(String name, int rarity, int variant, double origValue){

        this.rarity = new Rarity(rarity);
        this.variant = new Variant(variant);

        if (this.rarity.getIntRep() == 1 || this.rarity.getIntRep() == 2){
            this.incValue = this.variant.getValueInc() * this.origValue + this.origValue;
        }

        else if(this.rarity.getIntRep() == 3){
            this.incValue = this.variant.getValueInc() * this.origValue + this.origValue;
        }

        else if(this.rarity.getIntRep() == 4){
            this.incValue = this.variant.getValueInc() * this.origValue + this.origValue;
        }

        this.name = name;
        this.origValue = origValue;

    }

    public void increaseCount(int count){

        this.count = this.count + count;

    }

    public void decreaseCount(int count){
        this.count = this.count - count;
    }

    public String getName() {
        return this.name;
    }

    public Rarity getRarity() {
        return this.rarity;
    }

    public Variant getVariant() {
        return this.variant;
    }

    public double getOrigValue() {
        return this.origValue;
    }

    public double getIncValue() {
        return this.incValue;
    }

    public int getCount() {
        return this.count;
    }
}
