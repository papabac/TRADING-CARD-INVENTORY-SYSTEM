package com.Controller.Binder;

import com.Controller.AbstractController;
import com.Controller.MasterController;
import com.Model.Binder;
import com.Model.Card;
import com.Model.CardSystem;
import com.View.Binder.ViewBinderCardsPage;
import com.View.Binder.ViewBindersPage;
import com.View.Collection.ViewCardDetails;
import com.View.Collection.ViewCardsPage;
import com.View.MasterView;

import java.awt.event.ActionEvent;

public class ViewBinderCardsController extends AbstractController {
    private ViewBinderCardsPage viewBinderCardsPage;
    private ViewCardDetails viewCardDetails;
    private Binder binder;

    public ViewBinderCardsController(CardSystem masterModel, MasterView masterView, MasterController masterController){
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
            masterView.getFrame().setPage(viewBinderCardsPage);
        }
    }

    @Override
    public String getControllerName() {
        return "ViewBinderCardsController";
    }

    public void goToPage(Binder binder) {
        super.goToPage();
        System.out.println(" view binder cards executed");
        this.binder = binder;
        viewBinderCardsPage = new ViewBinderCardsPage(binder);
        viewBinderCardsPage.setViewActionListener(e->{
            if (e.getSource() instanceof Card) {
                Card selectedCard = (Card) e.getSource();
                viewCardDetails = new ViewCardDetails();
                viewCardDetails.displayCard(selectedCard);
                masterView.getFrame().setPage(viewCardDetails);
            }
        });
        viewBinderCardsPage.setTradeActionListener(e->{
            if (e.getSource() instanceof Card) {
                Card selectedCard = (Card) e.getSource();
                System.out.println("Trade: " + selectedCard.getName());
            }
        });
        viewBinderCardsPage.setRemoveActionListener(e->{
            if (e.getSource() instanceof Card) {
                Card selectedCard = (Card) e.getSource();
                System.out.println("Remove: " + selectedCard.getName());
            }
        });
        masterView.getFrame().setPage(viewBinderCardsPage);
    }
}
