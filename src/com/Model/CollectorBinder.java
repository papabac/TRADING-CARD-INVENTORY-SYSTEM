package com.Model;

/**
 * This class represents binders that are not sellable
 * and only contain rare and legendary cards whose
 * variant is not normal.
 * @author JR Santiago
 */
public class CollectorBinder extends Binder{
    private EnhancedTrader trader;

    /**
     * Creates a new collector binder using the binder name,
     * @param name is the name of binder
     */
    public CollectorBinder(String name){
        super(name);
    }

    /**
     * Adds a card to the binder if card rarity is rare
     * or legendary whose variant is not normal
     * @param card is the card to be added to the binder
     */
    @Override
    public void addCard(Card card){
        if(card.getRarity().getIntRep() >= 3 &&
           card.getVariant().getIntRep() > 1){
            super.addCard(card);
        }
    }

    /**
     * Makes the trade and instantiates a new
     * enhanced trader between the incoming and outgoing card.
     * @param incomingCard the incoming card
     * @param outgoingCard the outgoing card
     */
    @Override
    public void makeTrade(Card incomingCard, Card outgoingCard) {
        this.trader = new EnhancedTrader(incomingCard, outgoingCard);
    }

    /**
     * Gets the enhanced trader of the binder.
     * @return the binder's enhanced trader
     */
    @Override
    public EnhancedTrader getTrader(){
        return this.trader;
    }
}
