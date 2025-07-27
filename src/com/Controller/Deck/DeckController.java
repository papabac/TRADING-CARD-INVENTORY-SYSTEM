package com.Controller.Deck;

import com.Controller.AbstractController;
import com.Controller.MainController;
import com.View.Deck.ManageDecksPage;
import com.View.MasterView;

import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class DeckController extends AbstractController {
    private ManageDecksPage manageDecksPage;
    private ArrayList<AbstractController> controllers;

    public DeckController(MasterView view , MainController mainController){
        super(view, mainController);
        this.manageDecksPage = new ManageDecksPage();
        this.manageDecksPage.setActionListener(this);
        this.controllers = new ArrayList<>();
        //this.controllers.add(new ViewDecksController(view, mainController));
        //this.controllers.add(new CreateDeckController(view, mainController));
        //this.controllers.add(new DeleteDeckController(view, mainController));
        //this.controllers.add(new SellDeckController(view, mainController));
    }

    @Override
    public String getControllerName() {
        return "DeckController";
    }

    @Override
    public void goTo() {
        view.getFrame().setPage(manageDecksPage);
    }

    @Override
    public AbstractController getController(String name){
        for(AbstractController c: controllers){
            if(c.getControllerName().equalsIgnoreCase(name))
                return c;
        }
        return null;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "View Decks" -> {
                System.out.println("View Decks executed");
            }
            case "Create Deck" -> {
                System.out.println("Create Deck executed");
            }

            case "Delete Deck" -> {
                System.out.println("Delete Deck executed");
            }
            case "Sell Deck" -> {
                System.out.println("Sell Deck executed");
            }
        }
    }
}
