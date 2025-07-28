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
        this.addCardsPage = new AddCardsPage();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch(e.getActionCommand()){
            case "Done" -> {
                if (addCardsPage.getCardName() != null && addCardsPage.getCardPrice() != -1 && addCardsPage.getSelectedRarity() != -1
                        && addCardsPage.getSelectedVariant() != -1) {
                    storeCardInfo();
                    successfulPage = new SuccessfulPage("Card Added!");
                    ActionListener proceedListener = new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            if (e.getActionCommand().equals("Proceed")) {
                                masterController.getController("MainMenuController").goToPage();
                            }
                        }

                    };
                    successfulPage.setActionListener(proceedListener);
                    this.masterView.getFrame().setPage(successfulPage);
                }else {
                    JOptionPane panel= new JOptionPane();
                    JOptionPane.showMessageDialog(masterView.getFrame(),
                            "Please fill all required fields!",
                            "Incomplete Form",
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
        System.out.println(masterModel.getCardCollection().getCards().getFirst().getName());
        System.out.println(masterModel.getCardCollection().getCards().getFirst().getRarity().getStringRep());
        System.out.println(masterModel.getCardCollection().getCards().getFirst().getVariant().getStringRep());
        System.out.println(masterModel.getCardCollection().getCards().getFirst().getOrigValue());
        System.out.println(masterModel.getCardCollection().getCards().getFirst().getIncValue());
        System.out.println(masterModel.getCardCollection().getCards().getFirst().getCount());


    }

    @Override
    public String getControllerName() {
        return "AddCardController";
    }

    @Override
    public void goToPage() {
        super.goToPage();
        addCardsPage = new AddCardsPage();
        masterView.getFrame().setPage(addCardsPage);
        this.addCardsPage.setActionListener(this);
    }
}
