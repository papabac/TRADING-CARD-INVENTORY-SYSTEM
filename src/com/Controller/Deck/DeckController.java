package com.Controller.Deck;

import com.Controller.AbstractController;
import com.Controller.Deck.ViewDeckCardsController;
import com.Controller.MainMenuController;
import com.Controller.MasterController;
import com.Model.*;
import com.Model.Deck;
import com.View.Deck.SellDeckPage;
import com.View.Deck.ViewDecksPage;
import com.View.Deck.ViewDecksPage;
import com.View.Deck.ManageDecksPage;
import com.View.Deck.ViewDecksPage;
import com.View.MasterView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Objects;

public class DeckController extends AbstractController {
    private ManageDecksPage manageDecksPage;
    private ViewDecksPage viewDecksPage;
    private SellDeckPage sellDeckPage;
    private ViewDecksPage deleteDecksPage;

    public DeckController(CardSystem masterModel, MasterView masterView, MasterController masterController){
        super(masterModel, masterView, masterController);
        this.manageDecksPage = new ManageDecksPage();
        this.manageDecksPage.setActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "View Decks" -> {
                System.out.println("View Decks executed");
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
            }
            case "Create Deck" -> {
                masterController.getController("CreateDeckController").goToPage();
            }

            case "Delete Deck" -> {
                System.out.println("Delete Deck executed");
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
                            System.out.println("Num Decks: "+masterModel.getDeckCollection().getNumDecks());
                            deleteDecksPage.displayDecks(masterModel.getDeckCollection().getDecks(), "Delete");
                        }
                    }
                });
                masterView.getFrame().setPage(deleteDecksPage);
            }
            case "Sell Deck" -> {
                System.out.println("Sell Deck executed");
                viewDecksPage = new ViewDecksPage("Sell Deck");
                ArrayList<Deck> sellableDecks = new ArrayList<>();
                for(Deck deck: masterModel.getDeckCollection().getDecks()){
                    if(deck instanceof SellableDeck){
                        sellableDecks.add(deck);
                    }
                }
                viewDecksPage.displayDecks(sellableDecks, "Sell");
                viewDecksPage.setViewActionListener(v -> {
                    if (v.getSource() instanceof SellableDeck) {
                        SellableDeck selectedDeck = (SellableDeck) v.getSource();
                        sellDeckPage = new SellDeckPage(selectedDeck);
                        masterView.getFrame().setPage(sellDeckPage);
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
                                masterController.getController("MainMenuController").goToPage();
                            }
                            else if (Objects.equals(z.getActionCommand(), "Cancel")) {
                                masterController.getController("MainMenuController").goToPage();
                            }
                        });
                    }
                });
                masterView.getFrame().setPage(viewDecksPage);
            }
        }
    }

    @Override
    public String getControllerName() {
        return "DeckController";
    }

    public void goToPage(Runnable runnable) {
        super.goToPage();
        masterView.getFrame().setPage(manageDecksPage);
        ActionListener listener = e -> {
            if(e.getActionCommand().equalsIgnoreCase("Back")){
                masterController.getController("MainMenuController").goToPage();
                runnable.run();
            }
        };
        masterView.getFrame().setBackButtonActionListener(listener);
    }
}
