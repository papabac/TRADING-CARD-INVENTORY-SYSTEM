package com.Controller.Deck;

import com.Controller.AbstractController;
import com.Controller.MasterController;
import com.Model.*;
import com.Model.Deck;
import com.View.Deck.SellDeckPage;
import com.View.Deck.ViewDecksPage;
import com.View.Deck.ManageDecksPage;
import com.View.MasterView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Objects;

/**
 * Controls all deck related actions in the system.
 * @author JR Santiago
 * @author Adrian Bacolod
 */
public class DeckController extends AbstractController {
    private ManageDecksPage manageDecksPage;
    private ViewDecksPage viewDecksPage;
    private SellDeckPage sellDeckPage;
    private ViewDecksPage deleteDecksPage;

    /**
     * Creates the deck controller.
     * @param masterModel The model that holds all collection objects
     * @param masterView The view of the system
     * @param masterController The controller that holds all other controllers
     */
    public DeckController(CardSystem masterModel, MasterView masterView, MasterController masterController){
        super(masterModel, masterView, masterController);
        this.manageDecksPage = new ManageDecksPage();
        this.manageDecksPage.setActionListener(this);
    }

    /**
     * Processes actions in the manage decks menu.
     * @param e The event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "View Decks" -> {
                viewDecksPage = new ViewDecksPage("View Decks");
                viewDecksPage.displayDecks(masterModel.getDeckCollection().getDecks(), "View");
                ViewDeckCardsController controller = (ViewDeckCardsController) masterController.getController("ViewDeckCardsController");
                viewDecksPage.setViewActionListener(v ->{
                    if (v.getSource() instanceof Deck){
                        Deck selectedDeck = (Deck) v.getSource();
                        controller.goToPage(selectedDeck);
                    }
                });
                masterView.getFrame().setPage(viewDecksPage);
                masterView.getFrame().setBackButtonActionListener(_ ->
                        this.goToPage());
            }
            case "Create Deck" -> {
                masterController.getController("CreateDeckController").goToPage();
            }

            case "Delete Deck" -> {
                deleteDecksPage = new ViewDecksPage("Delete Deck");
                deleteDecksPage.displayDecks(masterModel.getDeckCollection().getDecks(), "Delete");
                deleteDecksPage.setViewActionListener(v ->{
                    if (v.getSource() instanceof Deck){
                        String deckName = ((Deck) v.getSource()).getName();
                        int result = JOptionPane.showConfirmDialog(
                                masterView.getFrame(),
                                "Are you sure you want to delete " + deckName + " Deck?",
                                "Confirm Delete",
                                JOptionPane.OK_CANCEL_OPTION);
                        if(result == JOptionPane.OK_OPTION){
                            int deckIndex = masterModel.getDeckCollection().searchDeck(deckName);
                            masterModel.getDeckCollection().deleteDeck(deckIndex, masterModel.getCardCollection());
                            JOptionPane.showMessageDialog(
                                    masterView.getFrame(),
                                    deckName + " Deck deleted.\nCards have been added back to your collection.",
                                    "Delete Successful",
                                    JOptionPane.INFORMATION_MESSAGE
                            );
                            if(masterModel.getDeckCollection().getNumDecks() > 0){
                                deleteDecksPage.displayDecks(masterModel.getDeckCollection().getDecks(), "Delete");
                            }else {
                                masterController.getController("MainMenuController").goToPage();
                            }
                        }
                    }
                });
                masterView.getFrame().setPage(deleteDecksPage);
                masterView.getFrame().setBackButtonActionListener(_ ->
                        this.goToPage()
                );
            }
            case "Sell Deck" -> {
                //get sellable decks
                ArrayList<Deck> sellableDecks = new ArrayList<>();
                for(Deck deck: masterModel.getDeckCollection().getDecks()){
                    if(deck instanceof SellableDeck){
                        sellableDecks.add(deck);
                    }
                }
                viewDecksPage = new ViewDecksPage("Sell Deck");
                viewDecksPage.displayDecks(sellableDecks, "Sell");
                viewDecksPage.setViewActionListener(v -> {
                    if (v.getSource() instanceof SellableDeck) {
                        SellableDeck selectedDeck = (SellableDeck) v.getSource();
                        sellDeckPage = new SellDeckPage(selectedDeck);
                        masterView.getFrame().setPage(sellDeckPage);
                        masterView.getFrame().setBackButtonActionListener(_ -> {
                            masterView.getFrame().setPage(viewDecksPage);
                            masterView.getFrame().setBackButtonActionListener(_ ->
                                    this.goToPage());
                        });
                        sellDeckPage.setSellActionListener(z -> {
                            if (Objects.equals(z.getActionCommand(), "Sell")) {
                                double moneyReceived = Seller.sellDeck(masterModel.getDeckCollection(), selectedDeck);
                                masterView.getFrame().updateMoney();
                                String message = "Deck sold successfully!\n" +
                                   String.format("Deck Value: $%.2f\n", selectedDeck.getPrice()) +
                                   String.format("Amount Received: $%.2f", moneyReceived);
                                JOptionPane.showMessageDialog(
                                        masterView.getFrame(),
                                        message,
                                        "Deck Sold",
                                        JOptionPane.INFORMATION_MESSAGE
                                );
                                if(masterModel.getDeckCollection().getNumDecks() > 0){
                                    this.goToPage();
                                } else {
                                    masterController.getController("MainMenuController").goToPage();
                                }
                            }
                            else if (Objects.equals(z.getActionCommand(), "Cancel")) {
                                masterView.getFrame().setPage(viewDecksPage);
                                masterView.getFrame().setBackButtonActionListener(_ ->
                                        this.goToPage());
                            }
                        });
                    }
                });
                masterView.getFrame().setPage(viewDecksPage);
                masterView.getFrame().setBackButtonActionListener(_ ->
                        this.goToPage());
            }
        }
    }

    /**
     * Gets the name of the controller.
     * @return The name of the controller
     */
    @Override
    public String getControllerName() {
        return "DeckController";
    }

    /**
     * Sets the page to the manage deck menu page.
     */
    @Override
    public void goToPage(/*Runnable runnable*/) {
        super.goToPage();
        masterView.getFrame().setPage(manageDecksPage);
        masterView.getFrame().setBackButtonActionListener(e ->
                masterController.getController("MainMenuController").goToPage()
        );
    }
}