package com.Model;

/**
 * Represents the rarity of a card
 * @author Adrian Bacolod
 */
public class Rarity {
    private String stringRep;
    private int intRep;

    /**
     * Creates rarity object and assigns
     * stringRep based on the given intRep.
     * @param intRep integer representation of the rarity
     */
    public Rarity(int intRep){
        this.intRep = intRep;

        switch(intRep){
            case 1:
                this.stringRep = "COMMON";
                break;

            case 2:
                this.stringRep = "UNCOMMON";
                break;

            case 3:
                this.stringRep = "RARE";
                break;

            case 4:
                this.stringRep = "LEGENDARY";
                break;

            default:
                break;
        }
    }

    /**
     * Gets the String representation of the rarity.
     * @return String representation of the rarity
     */
    public String getStringRep() {
        return stringRep;
    }

    /**
     * Gets the Integer representation of the rarity.
     * @return Integer representation of the rarity
     */
    public int getIntRep() {
        return intRep;
    }
}
