package com.Model;

/**
 * Represents the variant of a card and indicates
 * the multiplier for the increased value of the card
 * @author Adrian Bacolod
 */
public class Variant {
    private String stringRep;
    private int intRep;
    private double valueInc;

    /**
     * Creates variant object and assigns
     * stringRep and valueInc based on the given intRep.
     * @param intRep integer representation of the rarity
     */
    public Variant(int intRep){
        this.intRep = intRep;

        switch(intRep){

            case 1:
                this.stringRep = "NORMAL";
                this.valueInc = 0;
                break;

            case 2:
                this.stringRep = "EXTENDED-ART";
                this.valueInc = 0.5;
                break;

            case 3:
                this.stringRep = "FULL-ART";
                this.valueInc = 1;
                break;

            case 4:
                this.stringRep = "ALT-ART";
                this.valueInc = 2;
                break;

            default:
                break;
        }
    }

    /**
     * Gets the String representation of the variant.
     * @return String representation of the variant
     */
    public String getStringRep() {
        return stringRep;
    }

    /**
     * Gets the Integer representation of the variant.
     * @return Integer representation of the variant
     */
    public int getIntRep() {
        return intRep;
    }

    /**
     * Gets the value multiplier of the variant.
     * @return value multiplier of the variant
     */
    public double getValueInc() {
        return valueInc;
    }
}
