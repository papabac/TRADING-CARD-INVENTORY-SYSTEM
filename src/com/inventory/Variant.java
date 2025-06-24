package com.inventory;

public class Variant {

    private String stringRep;
    private int intRep;
    private double valueInc;

    public Variant(int intRep){

        this.intRep = intRep;

        switch(intRep){

            case 1:
                this.stringRep = "NORMAL";
                this.valueInc = 0;
                break;

            case 2:
                this.stringRep = "EXTENDED-ART";
                this.valueInc = 0.05;
                break;

            case 3:
                this.stringRep = "FULL-ART";
                this.valueInc = 0.1;
                break;

            case 4:
                this.stringRep = "ALT-ART";
                this.valueInc = 0.2;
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

    public double getValueInc() {
        return valueInc;
    }
}
