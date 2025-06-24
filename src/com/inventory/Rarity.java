package com.inventory;

public class Rarity {
    private String stringRep;
    private int intRep;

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

    public String getStringRep() {
        return stringRep;
    }

    public int getIntRep() {
        return intRep;
    }
}
