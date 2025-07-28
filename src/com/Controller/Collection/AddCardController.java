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
                        System.out.println("Card already exists");
                        //ask user to increase card count instead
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
        System.out.println("Added card successfully to collection");
        System.out.println(card.getName());
        System.out.println(card.getRarity().getStringRep());
        System.out.println(card.getVariant().getStringRep());
        System.out.println(card.getOrigValue());
        System.out.println(card.getIncValue());
        System.out.println(card.getCount());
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
