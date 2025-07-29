package com.Controller.Collection;

import com.Controller.AbstractController;
import com.Controller.MainMenuController;
import com.Controller.MasterController;
import com.Model.Card;
import com.Model.CardSystem;
import com.View.Collection.AddCardsPage;
import com.View.MasterView;
import com.View.SuccessfulPage;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

public class AddCardController extends AbstractController {
    private AddCardsPage addCardsPage;
    private SuccessfulPage successfulPage;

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
                        storeCardInfo();
                        this.masterView.getFrame().setPage(successfulPage);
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
                            masterModel.getCardCollection().getCards().get(cardIndex).increaseCount(1);
                            this.masterView.getFrame().setPage(successfulPage);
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

    public void storeCardInfo(){
        int rarity = addCardsPage.getSelectedRarity();
        int variant = addCardsPage.getSelectedVariant();
        double price = addCardsPage.getCardPrice();
        String name = addCardsPage.getCardName();

        Card card = new Card(name, rarity, variant, price);
        masterModel.getCardCollection().addCard(card);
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

        ActionListener proceedListener = e -> {
            if (e.getActionCommand().equalsIgnoreCase("Proceed")) {
                masterController.getController("MainMenuController").goToPage();
                runnable.run();
            }
        };
        successfulPage = new SuccessfulPage("Card Added!");
        successfulPage.setActionListener(proceedListener);
    }
}
