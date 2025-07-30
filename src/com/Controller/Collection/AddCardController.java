package com.Controller.Collection;

import com.Controller.AbstractController;
import com.Controller.MasterController;
import com.Model.Card;
import com.Model.CardSystem;
import com.View.Collection.AddCardsPage;
import com.View.MasterView;

import javax.swing.*;
import java.awt.event.ActionEvent;

/**
 * This class is the controller responsible for
 * adding a card to the system
 * @author JR Santiago
 * @author Adrian Bacolod
 */

public class AddCardController extends AbstractController {
    private AddCardsPage addCardsPage;
    private Runnable proceedRunnable;

    /**
     * Stores the master components
     * @param model is the card system
     * @param view is the main frame of the program
     * @param masterController is the master controller of all the controllers
     */

    public AddCardController(CardSystem model, MasterView view, MasterController masterController){
        super(model, view, masterController);
    }

    /**
     * Performs the functionalities based on the cases of
     * which button is clicked
     * @param e is the button clicked or the action event that occured
     */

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

    /**
     * Stores the card information the user inputs
     * @return the card that the user inputted
     */

    public Card storeCardInfo(){
        int rarity = addCardsPage.getSelectedRarity();
        int variant = addCardsPage.getSelectedVariant();
        double price = addCardsPage.getCardPrice();
        String name = addCardsPage.getCardName();

        Card card = new Card(name, rarity, variant, price);
        masterModel.getCardCollection().addCard(card);
        return card;
    }
    /**
     * Shows a panel that gives a message that card is successfully added
     * @param card is the card added to the system
     */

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

    /**
     * Checks if the card rarity matches the variant assigned
     * @return true if values are greater than and if common and uncommon
     * rarity have a variant of normal
     */

    public boolean validateCardInfo(int rarity, int variant, double price){
        if(rarity > 0 && variant > 0 && price > 0){
            if(rarity <= 2)
                return variant == 1;
            return true;
        }
        return false;
    }

    /**
     * Gets the name of the controller
     * @return "AddCardController" (name of the class controller)
     */

    @Override
    public String getControllerName() {
        return "AddCardController";
    }

    /**
     * Sets the page to the add cards page.
     * @param runnable The code to be run when the back button is clicked
     */

    public void goToPage(Runnable runnable) {
        super.goToPage();
        addCardsPage = new AddCardsPage();
        masterView.getFrame().setPage(addCardsPage);
        this.addCardsPage.setActionListener(this);
        this.proceedRunnable = runnable;
    }
}
