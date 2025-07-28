package com.Controller.Collection;
import com.Controller.AbstractController;
import com.Controller.MainMenuController;
import com.Controller.MasterController;
import com.Model.Card;
import com.Model.CardSystem;
import com.View.*;
import com.View.Collection.ManageCardsPage;
import com.View.Collection.ViewCardDetails;
import com.View.Collection.ViewCardsPage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class CollectionController extends AbstractController {
    private ManageCardsPage manageCardsPage;
    private ViewCardsPage viewCardsPage;
    private ViewCardDetails viewCardDetails;

    public CollectionController(CardSystem masterModel, MasterView masterView, MasterController masterController){
        super(masterModel, masterView, masterController);
        this.manageCardsPage = new ManageCardsPage();
        this.manageCardsPage.setActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "View Cards" -> {
                viewCardsPage = new ViewCardsPage("View Cards");
                viewCardsPage.displayCards(masterModel.getCardCollection().getCards(), "View");
                viewCardsPage.setViewActionListener(v ->{
                    if (v.getSource() instanceof Card) {
                        Card selectedCard = (Card) v.getSource();
                        viewCardDetails = new ViewCardDetails();
                        viewCardDetails.displayCard(selectedCard);
                        masterView.getFrame().setPage(viewCardDetails);
                    }
                });
                masterView.getFrame().setPage(viewCardsPage);
                System.out.println("View Cards executed");
            }
            case "Increase Card Count" -> {
                System.out.println("Increase Card Count executed");
            }

            case "Decrease Card Count" -> {
                System.out.println("Decrease Card Count executed");
            }
            case "Sell Card" -> {
                System.out.println("Sell Card executed");
            }
        }
    }

    @Override
    public String getControllerName() {
        return "CollectionController";
    }

    @Override
    public void goToPage() {
        super.goToPage();
        masterView.getFrame().setPage(manageCardsPage);
    }
}
