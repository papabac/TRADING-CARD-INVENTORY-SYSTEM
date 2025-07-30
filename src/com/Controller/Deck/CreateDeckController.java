package com.Controller.Deck;

import com.Controller.AbstractController;
import com.Controller.MasterController;
import com.Model.*;
import com.View.Deck.CreateDeckPage;
import com.View.MasterView;

import javax.swing.*;
import java.awt.event.ActionEvent;

/**
 * The controller for creating a deck and
 * performing input validation on user input.
 * @author JR Santiago
 * @author Adrian Bacolod
 */
public class CreateDeckController extends AbstractController {
    private CreateDeckPage createDeckPage;
    private Runnable proceedRunnable;

    /**
     * Creates the create deck controller.
     * @param masterModel The model that holds all collection objects
     * @param masterView The view of the system
     * @param masterController The controller that holds all other controllers
     */
    public CreateDeckController(CardSystem masterModel, MasterView masterView, MasterController masterController){
        super(masterModel, masterView, masterController);
    }

    /**
     * Performs input validation when the user clicks enter
     * and creates a deck when input is valid.
     * @param e the event to be processed
     */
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

    /**
     * Validates the type of the deck.
     * @param deckName The name of the deck
     * @param deckType The type of deck
     * @return true when the input is valid, false when it is not
     */
    public boolean isValidDeckType(String deckName, int deckType){
        return deckName != null && deckType != -1;
    }

    /**
     * Creates a new deck and stores it in the deck collection
     * with the name and type inputted by the user.
     * @return a new deck
     */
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

        String message = "DECK CREATED!\n" +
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

    /**
     * Gets the name of the controller.
     * @return The name of the controller
     */
    @Override
    public String getControllerName() {
        return "CreateDeckController";
    }

    /**
     * Sets the page to the create deck
     * page when coming from the main menu.
     * @param runnable The code to be run when the back button is clicked
     */
    public void goToPage(Runnable runnable) {
        super.goToPage();
        this.createDeckPage = new CreateDeckPage();
        this.masterView.getFrame().setPage(createDeckPage);
        this.createDeckPage.setActionListener(this);
        //for changing the option in the main menu when a deck is created
        this.proceedRunnable = () -> {
            masterController.getController("MainMenuController").goToPage();
            runnable.run();
        };
    }

    /**
     * Sets the page to the create deck page
     * when coming from the manage decks page.
     */
    @Override
    public void goToPage() {
        super.goToPage();
        this.createDeckPage = new CreateDeckPage();
        this.masterView.getFrame().setPage(createDeckPage);
        this.createDeckPage.setActionListener(this);

        this.proceedRunnable = () -> masterController.getController("MainMenuController").goToPage();
    }
}