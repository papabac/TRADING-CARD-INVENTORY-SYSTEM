package com.Controller.Deck;

import com.Controller.AbstractController;
import com.Controller.MasterController;
import com.Model.Deck;
import com.Model.Card;
import com.Model.CardSystem;
import com.View.Deck.ViewDeckCardsPage;
import com.View.Collection.ViewCardDetails;
import com.View.MasterView;

import java.awt.event.ActionEvent;

public class ViewDeckCardsController extends AbstractController {
    private ViewDeckCardsPage viewDeckCardsPage;
    private ViewCardDetails viewCardDetails;
    private Deck deck;

    public ViewDeckCardsController(CardSystem masterModel, MasterView masterView, MasterController masterController){
        super(masterModel, masterView, masterController);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof Card && e.getActionCommand().equals("View")) {
            Card selectedCard = (Card) e.getSource();
            viewCardDetails = new ViewCardDetails();
            viewCardDetails.displayCard(selectedCard);
            masterView.getFrame().setPage(viewCardDetails);
        } else if (e.getActionCommand().equals("Back")) {
            masterView.getFrame().setPage(viewDeckCardsPage);
        }
    }

    @Override
    public String getControllerName() {
        return "ViewDeckCardsController";
    }

    public void goToPage(Deck deck) {
        super.goToPage();
        System.out.println(" view deck cards executed");
        this.deck = deck;
        viewDeckCardsPage = new ViewDeckCardsPage(deck);
        viewDeckCardsPage.setViewActionListener(e->{
            if (e.getSource() instanceof Card) {
                Card selectedCard = (Card) e.getSource();
                viewCardDetails = new ViewCardDetails();
                viewCardDetails.displayCard(selectedCard);
                masterView.getFrame().setPage(viewCardDetails);
            }
        });
        viewDeckCardsPage.setRemoveActionListener(e->{
            if (e.getSource() instanceof Card) {
                Card selectedCard = (Card) e.getSource();
                System.out.println("Remove: " + selectedCard.getName());
            }
        });
        masterView.getFrame().setPage(viewDeckCardsPage);
    }
}
