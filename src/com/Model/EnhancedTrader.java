package com.Model;

public class EnhancedTrader extends Trader{
    public EnhancedTrader(Card incomingCard, Card outgoingCard){
        super(incomingCard, outgoingCard);
    }

    public boolean checkRarity(){
        return this.incomingCard.getRarity().getIntRep() >= 3 &&
               this.incomingCard.getVariant().getIntRep() > 1;
    }
}
