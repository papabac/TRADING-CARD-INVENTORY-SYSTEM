package com.Controller.Deck;

import com.Controller.AbstractController;
import com.Controller.MasterController;
import com.Model.*;
import com.View.Deck.CreateDeckPage;
import com.View.MasterView;
import com.View.SuccessfulPage;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CreateDeckController extends AbstractController {
    private CreateDeckPage createDeckPage;
    private Runnable proceedRunnable;

    public CreateDeckController(CardSystem model, MasterView view, MasterController masterController){
        super(model, view, masterController);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getActionCommand().equals("Enter")){
            if(this.masterModel.getDeckCollection().searchDeck(createDeckPage.getDeckName()) == -1){
                if (isValidDeckType(createDeckPage.getDeckName(), createDeckPage.getDeckType())) {
                    showCreateDeckSuccessful(storeDeck());
                    proceedRunnable.run();
                }
                else {
                    JOptionPane.showMessageDialog(masterView.getFrame(),
                            "Your input is invalid!\nPlease try again.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
            else {
                JOptionPane.showMessageDialog(masterView.getFrame(),
                        "Deck with this name already exists.\nPlease enter a different name.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
        else if (e.getActionCommand().equals("Back")) {
            this.masterController.getController("MainMenuController").goToPage();
        }
    }

    public boolean isValidDeckType(String deckName, int deckType){
        return deckName != null && deckType != -1;
    }

    public Deck storeDeck(){
        Deck temp = null;
        switch (createDeckPage.getDeckType()){
            case 0 -> temp = new Deck(createDeckPage.getDeckName());
            case 1 -> temp = new SellableDeck(createDeckPage.getDeckName());
        }
        masterModel.getDeckCollection().addDeck(temp);
        return temp;
    }

    /**
     * Displays a pop-up notifying the user that the deck was created.
     * @param deck The created deck
     */
    public void showCreateDeckSuccessful(Deck deck){
        String deckType;

        if(deck instanceof SellableDeck){
            deckType = "Sellable";
        } else {
            deckType = "Non-sellable";
        }

        String message = "BINDER Created:\n" +
                "=============================\n" +
                String.format("Name: %s\n", deck.getName()) +
                String.format("Type: %s\n", deckType) +
                "=============================\n" +
                "View this deck in Manage Decks\n" +
                "menu to add cards.";

        JOptionPane.showMessageDialog(
                masterView.getFrame(),
                message,
                "Deck Created Successfully",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    @Override
    public String getControllerName() {
        return "CreateDeckController";
    }

    public void goToPage(Runnable runnable) {
        super.goToPage();
        this.createDeckPage = new CreateDeckPage();
        this.masterView.getFrame().setPage(createDeckPage);
        this.createDeckPage.setActionListener(this);

        this.proceedRunnable = () -> {
            masterController.getController("MainMenuController").goToPage();
            runnable.run();
        };
    }

    @Override
    public void goToPage() {
        super.goToPage();
        this.createDeckPage = new CreateDeckPage();
        this.masterView.getFrame().setPage(createDeckPage);
        this.createDeckPage.setActionListener(this);

        this.proceedRunnable = () -> masterController.getController("MainMenuController").goToPage();
    }
}