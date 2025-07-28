package com.Controller.Deck;

import com.Controller.AbstractController;
import com.Controller.MasterController;
import com.Model.*;
import com.View.Deck.CreateDeckPage;
import com.View.ErrorPage;
import com.View.MasterView;
import com.View.SuccessfulPage;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CreateDeckController extends AbstractController {
    private CreateDeckPage createDeckPage;
    private SuccessfulPage successfulPage;
    private ErrorPage errorPage;

    public CreateDeckController(CardSystem model, MasterView view, MasterController masterController){
        super(model, view, masterController);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getActionCommand().equals("Enter")){
            if(this.masterModel.getDeckCollection().searchDeck(createDeckPage.getDeckName()) == -1){
                if (isValidDeckType(createDeckPage.getDeckName(), createDeckPage.getDeckType())) {
                    Deck temp = createNewDeck(createDeckPage.getDeckName(), createDeckPage.getDeckType());
                    System.out.println("Name: " + temp.getName());
                    if(temp instanceof SellableDeck){
                        System.out.println("Type: Sellable");
                    }
                    else{
                        System.out.println("Type: Normal");
                    }
                    if(masterModel.getCardCollection().hasAvailableCards()){
                        //insert code for adding cards to deck
                    }
                    else {
                        this.masterView.getFrame().setPage(successfulPage);
                    }
                    masterModel.getDeckCollection().addDeck(temp);
                    Sorter.sortDecks(masterModel.getDeckCollection().getDecks());
                }
                else {
                    masterView.getFrame().setPage(errorPage);
                }
            }
            else {
                errorPage.setMessageLabel("Deck name already exists.");
                masterView.getFrame().setPage(errorPage);
            }
        }
        else if (e.getActionCommand().equals("Back")) {
            this.masterController.getController("MainMenuController").goToPage();
        }
    }

    public boolean isValidDeckType(String deckName, int deckType){
        return deckName != null && deckType != -1;
    }

    public Deck createNewDeck(String deckName, int deckType){
        Deck temp = null;
        switch (deckType){
            case 0 -> temp = new Deck(deckName);
            case 1 -> temp = new SellableDeck(deckName);
        }
        return temp;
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

        ActionListener listener = e -> {
            if(e.getActionCommand().equals("Proceed")){
                masterController.getController("MainMenuController").goToPage();
                createDeckPage = null;
                successfulPage = null;
                runnable.run();
            }
        };

        errorPage = new ErrorPage("Your input is invalid!");
        errorPage.setActionListener(listener);
        successfulPage = new SuccessfulPage("Deck Created!");
        successfulPage.setActionListener(listener);
    }

    @Override
    public void goToPage() {
        super.goToPage();
        this.createDeckPage = new CreateDeckPage();
        this.masterView.getFrame().setPage(createDeckPage);
        this.createDeckPage.setActionListener(this);

        ActionListener listener = e -> {
            if(e.getActionCommand().equals("Proceed")){
                masterController.getController("MainMenuController").goToPage();
                createDeckPage = null;
                successfulPage = null;
            }
        };

        errorPage = new ErrorPage("Your input is invalid!");
        errorPage.setActionListener(listener);
        successfulPage = new SuccessfulPage("Deck Created!");
        successfulPage.setActionListener(listener);
    }
}