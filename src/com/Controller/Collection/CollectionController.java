package com.Controller.Collection;
import com.Controller.AbstractController;
import com.Controller.MainMenuController;
import com.Controller.MasterController;
import com.Model.Card;
import com.Model.CardSystem;
import com.Model.Seller;
import com.View.*;
import com.View.Collection.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Objects;

public class CollectionController extends AbstractController {
    private ManageCardsPage manageCardsPage;
    private ViewCardsPage viewCardsPage;
    private ViewCardDetails viewCardDetails;
    private ViewCardOptionsPage viewCardOptionsPage;
    private IncreaseCardCountView increaseCardCountView;
    private DecreaseCardCountView decreaseCardCountView;
    private SuccessfulPage successfulPage;

    public CollectionController(CardSystem masterModel, MasterView masterView, MasterController masterController){
        super(masterModel, masterView, masterController);
        this.manageCardsPage = new ManageCardsPage();
        this.manageCardsPage.setActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "View Cards" -> {
                viewCardsPage = new ViewCardsPage(masterModel.getCardCollection().getCards(), "View Cards",  "View");
                masterView.getFrame().setPage(viewCardsPage);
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
                viewCardsPage = new ViewCardsPage(masterModel.getCardCollection().getCards(), "View Cards",  "Select");
                masterView.getFrame().setPage(viewCardsPage);
                viewCardsPage.setViewActionListener(v -> {
                    if (v.getSource() instanceof Card) {
                        Card selectedCard = (Card) v.getSource();
                        increaseCardCountView = new IncreaseCardCountView();
                        masterView.getFrame().setPage(increaseCardCountView);

                        increaseCardCountView.setActionListener(i -> {
                            if ("Done".equals(i.getActionCommand())) {
                                try {
                                    int count = increaseCardCountView.getIncreasedCount();
                                        selectedCard.increaseCount(count);

                                        successfulPage = new SuccessfulPage("Card count increased!");
                                        successfulPage.setActionListener(j -> {
                                            if ("Proceed".equals(j.getActionCommand())) {
                                                masterController.getController("MainMenuController").goToPage();
                                            }
                                        });
                                        masterView.getFrame().setPage(successfulPage);

                                } catch (NumberFormatException c) {
                                    JOptionPane.showMessageDialog(masterView.getFrame(),
                                            "Invalid",
                                            "Invalid Input",
                                            JOptionPane.ERROR_MESSAGE);
                                }
                            }
                        });
                    }
                });
                System.out.println("Increase Card Count executed");
            }

            case "Decrease Card Count" -> {
                viewCardsPage = new ViewCardsPage(masterModel.getCardCollection().getCards(), "View Cards",  "Select");
                masterView.getFrame().setPage(viewCardsPage);
                viewCardsPage.setViewActionListener(a -> {
                    if (a.getSource() instanceof Card) {
                        Card selectedCard = (Card) a.getSource();
                        decreaseCardCountView = new DecreaseCardCountView();
                        masterView.getFrame().setPage(decreaseCardCountView);

                        decreaseCardCountView.setActionListener(b -> {
                            if ("Done".equals(b.getActionCommand())) {
                                try {
                                    int count = decreaseCardCountView.getDecreasedCount();
                                    selectedCard.decreaseCount(count);

                                    successfulPage = new SuccessfulPage("Card count decreased!");
                                    successfulPage.setActionListener(d -> {
                                        if ("Proceed".equals(d.getActionCommand())) {
                                            masterController.getController("MainMenuController").goToPage();
                                        }
                                    });
                                    masterView.getFrame().setPage(successfulPage);

                                } catch (NumberFormatException c) {
                                    JOptionPane.showMessageDialog(masterView.getFrame(),
                                            "Invalid",
                                            "Invalid Input",
                                            JOptionPane.ERROR_MESSAGE);
                                }
                            }
                        });
                    }
                });
                System.out.println("Decrease Card Count executed");
            }
            case "Sell Card" -> {
                viewCardsPage = new ViewCardsPage(masterModel.getCardCollection().getCards(), "View Cards",  "Sell");
                masterView.getFrame().setPage(viewCardsPage);
                viewCardsPage.setViewActionListener(v ->{
                    if (v.getSource() instanceof Card) {
                        Card selectedCard = (Card) v.getSource();
                        viewCardOptionsPage = new ViewCardOptionsPage("Sell");
                        viewCardOptionsPage.displayCard(selectedCard);
                        masterView.getFrame().setPage(viewCardOptionsPage);
                        viewCardOptionsPage.setOptionActionListener(z ->{
                            if (Objects.equals(z.getActionCommand(), "Sell")){
                                masterModel.getCardCollection().removeCard(selectedCard.getName());
                                successfulPage = new SuccessfulPage("Card sold successfully");
                                masterView.getFrame().setPage(successfulPage);
                                Seller.sellCard(selectedCard);
                                masterView.getFrame().updateMoney();
                                successfulPage.setActionListener(d -> {
                                    if ("Proceed".equals(d.getActionCommand())) {
                                        masterController.getController("MainMenuController").goToPage();
                                    }
                                });
                            }

                            else if (Objects.equals(z.getActionCommand(), "Cancel")){
                                masterController.getController("MainMenuController").goToPage();
                            }
                        });
                    }
                });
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
