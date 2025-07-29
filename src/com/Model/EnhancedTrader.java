package com.Model;

/**
 * Is an extension of the trader model, takes in an
 * incoming and outgoing card.
 * @author JR Santiago
 */

public class EnhancedTrader extends Trader{

    /**
     * Creates a trader object given the incoming and outgoing card.
     * @param incomingCard the incoming card
     * @param outgoingCard the outgoing card
     */

    public EnhancedTrader(Card incomingCard, Card outgoingCard){
        super(incomingCard, outgoingCard);
    }

    /**
     * Checks the rarity of the incoming card
     * @return true if rarity is either rare or legendary and
     * variant is not normal
     */
    public boolean checkRarity(){
        return this.incomingCard.getRarity().getIntRep() >= 3 &&
               this.incomingCard.getVariant().getIntRep() > 1;
    }
}
