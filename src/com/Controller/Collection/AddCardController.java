package com.Controller.Collection;

import com.Controller.AbstractController;
import com.Controller.MasterController;
import com.Model.Card;
import com.Model.CardSystem;
import com.View.Collection.AddCardsPage;
import com.View.MasterView;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class AddCardController extends AbstractController {
    private AddCardsPage addCardsPage;
    private Runnable proceedRunnable;

    public AddCardController(CardSystem model, MasterView view, MasterController masterController){
        super(model, view, masterController);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch(e.getActionCommand()){
            case "Done" -> {
                if(addCardsPage.getCardName() != null && validateCardInfo(addCardsPage.getSelectedRarity(), addCardsPage.getSelectedVariant(), addCardsPage.getCardPrice())) {
                    int cardIndex = masterModel.getCardCollection().searchCard(addCardsPage.getCardName());
                    if(cardIndex == -1) {
                        showAddCardSuccessful(storeCardInfo());
                        masterController.getController("MainMenuController").goToPage();
                        proceedRunnable.run();
                    }
                    else{
                        int result = JOptionPane.showConfirmDialog(
                                masterView.getFrame(),
                                "A card with this name already exists in your collection.\n" +
                                        "Would you like to increase its count instead?",
                                "Warning",
                                JOptionPane.YES_NO_OPTION
                        );
                        if(result == JOptionPane.YES_OPTION){
                            Card card = masterModel.getCardCollection().getCards().get(cardIndex);
                            card.increaseCount(1);
                            showAddCardSuccessful(card);
                            masterController.getController("MainMenuController").goToPage();
                            proceedRunnable.run();
                        }
                    }
                }else {
                    JOptionPane.showMessageDialog(masterView.getFrame(),
                            "Your input is invalid!\nPlease try again.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
            case "Back" -> {
                masterController.getController("MainMenuController").goToPage();
            }
        }
    }

    public Card storeCardInfo(){
        int rarity = addCardsPage.getSelectedRarity();
        int variant = addCardsPage.getSelectedVariant();
        double price = addCardsPage.getCardPrice();
        String name = addCardsPage.getCardName();

        Card card = new Card(name, rarity, variant, price);
        masterModel.getCardCollection().addCard(card);
        return card;
    }

    public void showAddCardSuccessful(Card card){
        String message = "CARD ADDED:\n" +
                         "============================\n" +
           String.format("Name: %s\n", card.getName()) +
           String.format("Rarity: %s\n", card.getRarity().getStringRep()) +
           String.format("Variant: %s\n", card.getVariant().getStringRep()) +
           String.format("Original Value: $%.2f\n", card.getOrigValue()) +
           String.format("Real Value: $%.2f\n", card.getIncValue()) +
                         "============================";

        JOptionPane.showMessageDialog(
                masterView.getFrame(),
                message,
                "Card Added Successfully",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public boolean validateCardInfo(int rarity, int variant, double price){
        if(rarity > 0 && variant > 0 && price > 0){
            if(rarity <= 2)
                return variant == 1;
            return true;
        }
        return false;
    }

    @Override
    public String getControllerName() {
        return "AddCardController";
    }

    public void goToPage(Runnable runnable) {
        super.goToPage();
        addCardsPage = new AddCardsPage();
        masterView.getFrame().setPage(addCardsPage);
        this.addCardsPage.setActionListener(this);
        this.proceedRunnable = runnable;
    }
}
