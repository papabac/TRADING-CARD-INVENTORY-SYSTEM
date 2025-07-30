package com.Controller.Binder;

import com.Controller.AbstractController;
import com.Controller.MasterController;
import com.Model.*;
import com.View.Binder.EnterIncomingCardPage;
import com.View.Binder.ViewBinderCardsPage;
import com.View.Collection.ViewCardDetails;
import com.View.Collection.ViewCardsPage;
import com.View.MasterView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

/**
 * The controller for viewing cards inside a binder
 * @author JR Santiago
 * @author Adrian Bacolod
 */
public class ViewBinderCardsController extends AbstractController {
    private ViewBinderCardsPage viewBinderCardsPage;
    private ViewCardDetails viewCardDetails;
    private ViewCardsPage viewCardsPage;
    private EnterIncomingCardPage enterIncomingCardPage;
    private Binder binder;

    /**
     * Creates the view binder controller.
     * @param masterModel The model that holds all collection objects
     * @param masterView The view of the system
     * @param masterController The controller that holds all other controllers
     */
    public ViewBinderCardsController(CardSystem masterModel, MasterView masterView, MasterController masterController){
        super(masterModel, masterView, masterController);
    }

    /**
     * Controls actions for adding a card to the binder and
     * setting the price of a binder if it is luxury.
     * @param e the event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("Back")) {
            masterView.getFrame().setPage(viewBinderCardsPage);
        } else if (e.getActionCommand().equals("Add Card")) {
            if(binder.getNumTotalCards() < 20){
                //get available cards
                ArrayList<Card> cardsToAdd = getAvailableCards();
                viewCardsPage = new ViewCardsPage("Add Cards to Binder");
                viewCardsPage.displayCards(cardsToAdd, "Add");
                masterView.getFrame().setPage(viewCardsPage);
                viewCardsPage.setButtonActionListener(v -> {
                    //adding to binder
                    if (v.getSource() instanceof Card) {
                        Card selectedCard = (Card) v.getSource();
                        String message = "Add this card to binder?\n" +
                                         "============================\n" +
                           String.format("Name: %s\n", selectedCard.getName()) +
                           String.format("Rarity: %s\n", selectedCard.getRarity().getStringRep()) +
                           String.format("Variant: %s\n", selectedCard.getVariant().getStringRep()) +
                           String.format("Original Value: $%.2f\n", selectedCard.getOrigValue()) +
                           String.format("Real Value: $%.2f\n", selectedCard.getIncValue()) +
                                         "============================";
                        int result = JOptionPane.showConfirmDialog(
                                masterView.getFrame(),
                                message,
                                "Confirm",
                                JOptionPane.YES_NO_OPTION
                        );
                        if(result == JOptionPane.YES_OPTION){
                            if (isValidAddedCard(selectedCard)) {
                                int cardIndexCol = masterModel.getCardCollection().searchCard(selectedCard.getName());
                                masterModel.getCardCollection().transferToBinder(cardIndexCol, binder);
                                JOptionPane.showMessageDialog(masterView.getFrame(),
                                        selectedCard.getName() + " added to binder!",
                                        "Success",
                                        JOptionPane.INFORMATION_MESSAGE);
                                viewBinderCardsPage.displayCards(binder);
                                masterView.getFrame().setPage(viewBinderCardsPage);
                            } else if (binder instanceof LuxuryBinder) {
                                JOptionPane.showMessageDialog(
                                        masterView.getFrame(),
                                        """
                                                Cannot add this card.
                                                Luxury binders can only store cards whose VARIANT IS NOT NORMAL.
                                                Please select a different card.""",
                                        "Error",
                                        JOptionPane.ERROR_MESSAGE
                                );
                            } else if (binder instanceof RaresBinder) {
                                JOptionPane.showMessageDialog(
                                        masterView.getFrame(),
                                        """
                                                Cannot add this card.
                                                Rares binders can only store RARE AND LEGENDARY CARDS.
                                                Please select a different card.""",
                                        "Error",
                                        JOptionPane.ERROR_MESSAGE
                                );
                            } else if (binder instanceof PauperBinder) {
                                JOptionPane.showMessageDialog(
                                        masterView.getFrame(),
                                        """
                                                Cannot add this card.
                                                Pauper binders can only store COMMON AND UNCOMMON CARDS.
                                                Please select a different card.""",
                                        "Error",
                                        JOptionPane.ERROR_MESSAGE
                                );
                            } else if (binder instanceof CollectorBinder){
                                JOptionPane.showMessageDialog(
                                        masterView.getFrame(),
                                        """
                                                Cannot add this card.
                                                Collector binders can only store RARE AND
                                                LEGENDARY CARDS whose VARIANT IS NOT NORMAL.
                                                Please select a different card.""",
                                        "Error",
                                        JOptionPane.ERROR_MESSAGE
                                );
                            }
                        }
                    }
                });
            }
            else{
                JOptionPane.showMessageDialog(masterView.getFrame(),
                        "This binder is already full!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getActionCommand().equals("Set Price")) {
            if(binder instanceof LuxuryBinder){
                String strPrice = JOptionPane.showInputDialog(masterView.getFrame(), "Input New Price");
                double price;
                System.out.println("Set Price " + binder.getName());
                if (strPrice != null) {
                    try {
                        price = Double.parseDouble(strPrice);
                        double binderPrice = 0;
                        for(int i = 0; i < binder.getNumTotalCards(); i++){
                            binderPrice += binder.getCards()[i].getIncValue();
                        }
                        if (price >= binderPrice){
                            ((LuxuryBinder) binder).setPrice(price);
                            viewBinderCardsPage.displayCards(binder);
                        } else{
                            JOptionPane.showMessageDialog(masterView.getFrame(),
                                    "Price is less than the total real value of the cards.\nPlease input a higher price.",
                                    "Warning",
                                    JOptionPane.WARNING_MESSAGE);
                        }
                    } catch (Exception exception) {
                        price = -1;
                        JOptionPane.showMessageDialog(masterView.getFrame(),
                                "Your input is invalid.\n Please try again.",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        }
    }

    /**
     * Gets the cards that are allowed to be added to a certain binder type.
     * @return the array list of valid cards
     */
    public ArrayList<Card> getAvailableCards(){
        ArrayList<Card> cardsToAdd = new ArrayList<>();

        for(Card card: masterModel.getCardCollection().getCards()){
            if(card.getCount() > 0){
                cardsToAdd.add(card);
            }
        }

        /*
        if(this.binder instanceof CollectorBinder || this.binder instanceof LuxuryBinder){
            for(Card card: masterModel.getCardCollection().getCards()){
                if(card.getVariant().getIntRep() > 1 && card.getCount() > 0){
                    cardsToAdd.add(card);
                }
            }
        } else if (this.binder instanceof RaresBinder) {
            for(Card card: masterModel.getCardCollection().getCards()){
                if(card.getRarity().getIntRep() >= 3 && card.getCount() > 0){
                    cardsToAdd.add(card);
                }
            }
        } else if (this.binder instanceof PauperBinder) {
            for(Card card: masterModel.getCardCollection().getCards()){
                if(card.getRarity().getIntRep() <= 2 && card.getCount() > 0){
                    cardsToAdd.add(card);
                }
            }
        } else{
            for(Card card: masterModel.getCardCollection().getCards()){
                if(card.getCount() > 0){
                    cardsToAdd.add(card);
                }
            }
        }
         */

        return cardsToAdd;
    }

    public boolean isValidAddedCard(Card card){
        if(binder instanceof LuxuryBinder || binder instanceof CollectorBinder){
            return card.getVariant().getIntRep() != 1;
        } else if (binder instanceof RaresBinder) {
            return card.getRarity().getIntRep() >= 3;
        } else if (binder instanceof PauperBinder) {
            return card.getRarity().getIntRep() <= 2;
        } else return true;
    }

    /**
     * Controls card trading related actions.
     * @param outgoingCard the outgoing card in the binder
     */
    public void tradeCard(Card outgoingCard){
        enterIncomingCardPage = new EnterIncomingCardPage();
        masterView.getFrame().setPage(enterIncomingCardPage);
        enterIncomingCardPage.setActionListener(e -> {
            int result = JOptionPane.YES_OPTION;
            int cardValid = validateCardInfo(enterIncomingCardPage.getSelectedRarity(),
                                             enterIncomingCardPage.getSelectedVariant(),
                                             enterIncomingCardPage.getCardPrice());
            Card incomingCard = null;
            if(enterIncomingCardPage.getCardName() != null && cardValid == 0) {
                int cardIndex = masterModel.getCardCollection().searchCard(enterIncomingCardPage.getCardName());
                if(cardIndex == -1) {
                    incomingCard = storeCardInfo();
                }
                else{
                    result = JOptionPane.showConfirmDialog(
                            masterView.getFrame(),
                            "A card with this name already exists in your collection.\n" +
                                    "Would you like to increase its count instead?\n" +
                                    "Note: Selecting \"No\" will cancel the trade.",
                            "Warning",
                            JOptionPane.YES_NO_OPTION
                    );
                    if(result == JOptionPane.YES_OPTION){
                        masterModel.getCardCollection().getCards().get(cardIndex).increaseCount(1);
                        incomingCard = new Card (masterModel.getCardCollection().getCards().get(cardIndex).getName(),
                                                 masterModel.getCardCollection().getCards().get(cardIndex).getRarity().getIntRep(),
                                                 masterModel.getCardCollection().getCards().get(cardIndex).getVariant().getIntRep(),
                                                 masterModel.getCardCollection().getCards().get(cardIndex).getOrigValue());
                    }
                    else{
                        result = JOptionPane.NO_OPTION;
                        masterView.getFrame().setPage(viewBinderCardsPage);
                    }
                }
                if(result == JOptionPane.YES_OPTION && incomingCard != null){
                    int answer = JOptionPane.YES_OPTION;
                    binder.makeTrade(incomingCard, outgoingCard);
                    if(binder.getTrader().compareValue()) {
                        String message = "The difference of the values of the\n" +
                                "two cards is greater than $1.\n" +
                                String.format("INCOMING CARD VALUE: $%.2f\n", binder.getTrader().getIncomingCard().getIncValue()) +
                                String.format("OUTGOING CARD VALUE: $%.2f\n", binder.getTrader().getOutgoingCard().getIncValue()) +
                                String.format("VALUE DIFFERENCE: $%.2f\n", binder.getTrader().getValueDifference()) +
                                "Would you still like to proceed with the trade?";
                        answer = JOptionPane.showConfirmDialog(
                                masterView.getFrame(),
                                message,
                                "Warning",
                                JOptionPane.YES_NO_OPTION
                        );
                    }
                    if(answer == JOptionPane.YES_OPTION){
                        binder.getTrader().switchCards(masterModel.getCardCollection(), binder);
                        String tradeResult = "         TRADE RESULTS:\n" +
                                             "=================================\n" +
                                             "INCOMING CARD:\n" +
                               String.format("Name: %s\n", binder.getTrader().getIncomingCard().getName()) +
                               String.format("Rarity: %s\n", binder.getTrader().getIncomingCard().getRarity().getStringRep()) +
                               String.format("Variant: %s\n", binder.getTrader().getIncomingCard().getVariant().getStringRep()) +
                               String.format("Price: $%.2f\n", binder.getTrader().getIncomingCard().getIncValue()) +
                                             "=================================\n" +
                                             "OUTGOING CARD:\n" +
                               String.format("Name: %s\n", binder.getTrader().getOutgoingCard().getName()) +
                               String.format("Rarity: %s\n", binder.getTrader().getOutgoingCard().getRarity().getStringRep()) +
                               String.format("Variant: %s\n", binder.getTrader().getOutgoingCard().getVariant().getStringRep()) +
                               String.format("Price: $%.2f\n", binder.getTrader().getOutgoingCard().getIncValue()) +
                                             "=================================\n" +
                               String.format("VALUE DIFFERENCE: $%.2f", binder.getTrader().getValueDifference());

                        JOptionPane.showMessageDialog(
                                masterView.getFrame(),
                                tradeResult,
                                "Trade Successful",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    } else{
                        int cardInd = masterModel.getCardCollection().searchCard(incomingCard.getName());
                        masterModel.getCardCollection().getCards().get(cardInd).decreaseCount(1);
                    }
                    masterView.getFrame().setPage(viewBinderCardsPage);
                    viewBinderCardsPage.displayCards(binder);
                }
            }else if(cardValid == 1) {
                JOptionPane.showMessageDialog(masterView.getFrame(),
                        "Your input is invalid!\nPlease try again.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }else if(cardValid == 2){
                JOptionPane.showMessageDialog(masterView.getFrame(),
                        """
                                This Collector Binder can only store rare and
                                legendary cards whose variant is not normal!
                                Please enter a different card.""",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    /**
     * Stores information of the incoming card.
     * @return The incoming card as a new object
     */
    public Card storeCardInfo(){
        int rarity = enterIncomingCardPage.getSelectedRarity();
        int variant = enterIncomingCardPage.getSelectedVariant();
        double price = enterIncomingCardPage.getCardPrice();
        String name = enterIncomingCardPage.getCardName();

        Card incomingCard = new Card(name, rarity, variant, price);
        masterModel.getCardCollection().addCard(new Card(name, rarity, variant, price));

        return incomingCard;
    }

    /**
     * Validates the incoming card info.
     * @param rarity The integer representation of the rarity
     * @param variant The integer representation of the variant
     * @param price The price of the card
     * @return 0 if the card is valid, 1 if the card is invalid, or 2 if the card is illegal
     */
    public int validateCardInfo(int rarity, int variant, double price){
        int cardValid = 1;

        if(rarity > 0 && variant > 0 && price > 0){
            if(rarity > 2 || variant == 1){
                cardValid = 0;
                if(binder instanceof CollectorBinder && variant == 1)
                    cardValid = 2;
            }
        }
        return cardValid;
    }

    /**
     * Gets the name of the controller.
     * @return The name of the controller
     */
    @Override
    public String getControllerName() {
        return "ViewBinderCardsController";
    }

    /**
     * Sets the current page to the view binder page.
     * @param binder The selected binder for viewing.
     */
    public void goToPage(Binder binder) {
        super.goToPage();
        this.binder = binder;
        viewBinderCardsPage = new ViewBinderCardsPage(binder);
        viewBinderCardsPage.setBtnOptionActionListener(this);

        //viewing a card in the binder
        viewBinderCardsPage.setViewActionListener(e->{
            if (e.getSource() instanceof Card) {
                Card selectedCard = (Card) e.getSource();
                viewCardDetails = new ViewCardDetails();
                viewCardDetails.displayCard(selectedCard);
                masterView.getFrame().setPage(viewCardDetails);
            }
        });

        //trading a card
        viewBinderCardsPage.setTradeActionListener(e->{
            if (e.getSource() instanceof Card) {
                Card selectedCard = (Card) e.getSource();
                System.out.println("Trade: " + selectedCard.getName());
                this.tradeCard(selectedCard);
            }
        });

        //removing a card from the binder
        viewBinderCardsPage.setRemoveActionListener(e->{
            if (e.getSource() instanceof Card) {
                Card selectedCard = (Card) e.getSource();
                int cardIndexBin = binder.searchCard(selectedCard.getName());
                binder.removeCard(cardIndexBin, masterModel.getCardCollection());
                JOptionPane.showMessageDialog(masterView.getFrame(),
                        "Card Removed!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                viewBinderCardsPage.displayCards(binder);
            }
        });
        masterView.getFrame().setPage(viewBinderCardsPage);
    }
}