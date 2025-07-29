package com.Controller.Deck;

import com.Controller.AbstractController;
import com.Controller.Binder.ViewBinderCardsController;
import com.Controller.MainMenuController;
import com.Controller.MasterController;
import com.Model.Binder;
import com.Model.CardSystem;
import com.Model.Deck;
import com.View.Binder.ViewBindersPage;
import com.View.Deck.ManageDecksPage;
import com.View.Deck.ViewDecksPage;
import com.View.MasterView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class DeckController extends AbstractController {
    private ManageDecksPage manageDecksPage;
    private ViewDecksPage viewDecksPage;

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
