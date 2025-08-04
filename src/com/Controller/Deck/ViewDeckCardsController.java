package com.Controller.Deck;

import com.Controller.AbstractController;
import com.Controller.MasterController;
import com.Model.*;
import com.View.Collection.ViewCardsPage;
import com.View.Deck.ViewDeckCardsPage;
import com.View.Collection.ViewCardDetails;
import com.View.MasterView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

/**
 * The controller for viewing cards inside a deck.
 * @author JR Santiago
 * @author Adrian Bacolod
 */
public class ViewDeckCardsController extends AbstractController {
    private ViewDeckCardsPage viewDeckCardsPage;
    private ViewCardDetails viewCardDetails;
    private ViewCardsPage viewCardsPage;
    private Deck deck;

    /**
     * Creates the view deck controller.
     * @param masterModel The model that holds all collection objects
     * @param masterView The view of the system
     * @param masterController The controller that holds all other controllers
     */
    public ViewDeckCardsController(CardSystem masterModel, MasterView masterView, MasterController masterController){
        super(masterModel, masterView, masterController);
    }

    /**
     * Controls actions for adding a card to the deck
     * and validation if the card cannot be added.
     * @param e the event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("Add Card")) {
            if (deck.getNumTotalCards() < 10) {
                //get available cards
                ArrayList<Card> cardsToAdd = getCardsToAdd();
                viewCardsPage = new ViewCardsPage("Add Cards to Deck");
                viewCardsPage.displayCards(cardsToAdd, "Add");
                masterView.getFrame().setPage(viewCardsPage);
                masterView.getFrame().setBackButtonActionListener(_ ->
                        this.goToPage(deck));
                viewCardsPage.setButtonActionListener(v -> {
                    if (v.getSource() instanceof Card) {
                        Card selectedCard = (Card) v.getSource();
                        String message = "Add this card to deck?\n" +
                                "============================\n" +
                                String.format("Name: %s\n", selectedCard.getName()) +
                                String.format("Rarity: %s\n", selectedCard.getRarity().getStringRep()) +
                                String.format("Variant: %s\n", selectedCard.getVariant().getStringRep()) +
                                String.format("Original Value: $%.2f\n", selectedCard.getOrigValue()) +
                                String.format("Real Value: $%.2f\n", selectedCard.getIncValue()) +
                                "============================";
                        int result = JOptionPane.showConfirmDialog(
                                masterView.getFrame(),
                                message,
                                "Confirm",
                                JOptionPane.YES_NO_OPTION
                        );
                        if(result == JOptionPane.YES_OPTION){
                            if (deck.searchCard(selectedCard.getName()) == -1) {
                                int cardIndexCol = masterModel.getCardCollection().searchCard(selectedCard.getName());
                                masterModel.getCardCollection().transferToDeck(cardIndexCol, deck);
                                JOptionPane.showMessageDialog(masterView.getFrame(),
                                        selectedCard.getName() + " added to deck!",
                                        "Success",
                                        JOptionPane.INFORMATION_MESSAGE);
                                this.goToPage(deck);
                            } else {
                                JOptionPane.showMessageDialog(masterView.getFrame(),
                                        "This card is already in this deck.\nPlease select a different card.",
                                        "Error",
                                        JOptionPane.ERROR_MESSAGE);
                            }
                        }
                    }
                });
            }
            else{
                JOptionPane.showMessageDialog(masterView.getFrame(),
                        "This deck is already full!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Gets the cards that have a count greater than 0.
     * @return the array list of available cards
     */
    public ArrayList<Card> getCardsToAdd(){
        ArrayList<Card> cardsToAdd = new ArrayList<>();
        for(Card card: masterModel.getCardCollection().getCards()){
            if(card.getCount() > 0){
                cardsToAdd.add(card);
            }
        }

        return cardsToAdd;
    }

    /**
     * Gets the name of the controller.
     * @return The name of the controller
     */
    @Override
    public String getControllerName() {
        return "ViewDeckCardsController";
    }

    /**
     * Sets the current page to the view deck page and
     * sets the action listeners fot he buttons.
     * @param deck The selected deck for viewing.
     */
    public void goToPage(Deck deck) {
        super.goToPage();
        this.deck = deck;
        viewDeckCardsPage = new ViewDeckCardsPage(deck);
        viewDeckCardsPage.setBtnOptionActionListener(this);

        //action listener for viewing card from the deck
        viewDeckCardsPage.setViewActionListener(e->{
            if (e.getSource() instanceof Card) {
                Card selectedCard = (Card) e.getSource();
                viewCardDetails = new ViewCardDetails();
                viewCardDetails.displayCard(selectedCard);
                masterView.getFrame().setPage(viewCardDetails);
                masterView.getFrame().setBackButtonActionListener(_ ->
                        this.goToPage(deck));
            }
        });

        //action listener for removing card deck
        viewDeckCardsPage.setRemoveActionListener(e->{
            if (e.getSource() instanceof Card) {
                Card selectedCard = (Card) e.getSource();
                int cardIndexDeck = deck.searchCard(selectedCard.getName());
                deck.removeCard(cardIndexDeck, masterModel.getCardCollection());
                JOptionPane.showMessageDialog(masterView.getFrame(),
                        "Card removed and added back to your collection!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                viewDeckCardsPage.displayCards(deck);
            }
        });
        masterView.getFrame().setPage(viewDeckCardsPage);
        masterView.getFrame().setBackButtonActionListener(_ ->
                masterController.getController("DeckController").goToPage());
    }
}
