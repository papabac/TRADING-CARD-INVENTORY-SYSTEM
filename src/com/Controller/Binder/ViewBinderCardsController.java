package com.Controller.Binder;

import com.Controller.AbstractController;
import com.Controller.MasterController;
import com.Model.*;
import com.View.Binder.ViewBinderCardsPage;
import com.View.Binder.ViewBindersPage;
import com.View.Collection.ViewCardDetails;
import com.View.Collection.ViewCardsPage;
import com.View.MasterView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class ViewBinderCardsController extends AbstractController {
    private ViewBinderCardsPage viewBinderCardsPage;
    private ViewCardDetails viewCardDetails;
    private ViewCardsPage viewCardsPage;
    private Binder binder;

    public ViewBinderCardsController(CardSystem masterModel, MasterView masterView, MasterController masterController){
        super(masterModel, masterView, masterController);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("Back")) {
            masterView.getFrame().setPage(viewBinderCardsPage);
        } else if (e.getActionCommand().equals("Add Card")) {
            if(binder.getNumTotalCards() < 20){
                viewCardsPage = new ViewCardsPage("Add Cards to Binder");
                ArrayList<Card> cardsToAdd = getCardsToAdd();
                viewCardsPage.displayCards(cardsToAdd, "Add");
                masterView.getFrame().setPage(viewCardsPage);
                viewCardsPage.setButtonActionListener(v -> {
                    if (v.getSource() instanceof Card) {
                        Card selectedCard = (Card) v.getSource();
                        int cardIndexCol = masterModel.getCardCollection().searchCard(selectedCard.getName());
                        masterModel.getCardCollection().transferToBinder(cardIndexCol, binder);
                        JOptionPane.showMessageDialog(masterView.getFrame(),
                                "Card Added!",
                                "Success",
                                JOptionPane.INFORMATION_MESSAGE);
                        viewBinderCardsPage.displayCards(binder);
                        if(binder instanceof SellableBinder){
                            System.out.println(((SellableBinder) binder).getPrice());
                        }
                        masterView.getFrame().setPage(viewBinderCardsPage);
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

    public ArrayList<Card> getCardsToAdd(){
        ArrayList<Card> cardsToAdd = new ArrayList<>();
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

        return cardsToAdd;
    }

    @Override
    public String getControllerName() {
        return "ViewBinderCardsController";
    }

    public void goToPage(Binder binder) {
        super.goToPage();
        this.binder = binder;
        viewBinderCardsPage = new ViewBinderCardsPage(binder);
        viewBinderCardsPage.setBtnOptionActionListener(this);
        viewBinderCardsPage.setViewActionListener(e->{
            if (e.getSource() instanceof Card) {
                Card selectedCard = (Card) e.getSource();
                viewCardDetails = new ViewCardDetails();
                viewCardDetails.displayCard(selectedCard);
                masterView.getFrame().setPage(viewCardDetails);
            }
        });
        viewBinderCardsPage.setTradeActionListener(e->{
            if (e.getSource() instanceof Card) {
                Card selectedCard = (Card) e.getSource();
                System.out.println("Trade: " + selectedCard.getName());
            }
        });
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
