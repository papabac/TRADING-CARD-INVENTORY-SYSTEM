package com.Model;

public class CollectorBinder extends Binder{
    private EnhancedTrader trader;

    public CollectorBinder(String name){
        super(name);
    }

    public void addCard(Card card){
        if(card.getRarity().getIntRep() >= 3 &&
           card.getVariant().getIntRep() > 1){
            super.addCard(card);
        }
    }

    public void makeTrade(Card incomingCard, Card outgoingCard) {
        this.trader = new EnhancedTrader(incomingCard, outgoingCard);
    }

    public EnhancedTrader getTrader(){
        return this.trader;
    }
}
