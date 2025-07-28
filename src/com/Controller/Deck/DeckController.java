package com.Controller.Deck;

import com.Controller.AbstractController;
import com.Controller.MainMenuController;
import com.Controller.MasterController;
import com.Model.CardSystem;
import com.View.Deck.ManageDecksPage;
import com.View.MasterView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class DeckController extends AbstractController {
    private ManageDecksPage manageDecksPage;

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
            }
            case "Create Deck" -> {
                System.out.println("Create Deck executed");
                masterController.getController("CreateDeckController").goToPage();
            }

            case "Delete Deck" -> {
                System.out.println("Delete Deck executed");
            }
            case "Sell Deck" -> {
                System.out.println("Sell Deck executed");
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
                masterController.getController("MainMenu").goToPage();
                runnable.run();
            }
        };
    }
}
