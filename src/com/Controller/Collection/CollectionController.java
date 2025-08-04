package com.Controller.Collection;
import com.Controller.AbstractController;
import com.Controller.MasterController;
import com.Model.Card;
import com.Model.CardSystem;
import com.Model.Seller;
import com.View.*;
import com.View.Collection.*;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/**
 * This class is the controller responsible for
 * handling the cards and card collection functionalities
 * @author JR Santiago
 * @author Adrian Bacolod
 */
public class CollectionController extends AbstractController {
    private ManageCardsPage manageCardsPage;
    private ViewCardsPage viewCardsPage;
    private ViewCardDetails viewCardDetails;
    private IncreaseCardCountView increaseCardCountView;
    private DecreaseCardCountView decreaseCardCountView;

    /**
     * Stores the master components and creates a new manage cards page
     * which is the page for the card functionalities and sets an action
     * listener for when buttons are clicked
     * @param masterModel is the card system
     * @param masterView is the main frame of the program
     * @param masterController is the master controller of all the controllers
     */
    public CollectionController(CardSystem masterModel, MasterView masterView, MasterController masterController){
        super(masterModel, masterView, masterController);
        this.manageCardsPage = new ManageCardsPage();
        this.manageCardsPage.setActionListener(this);
    }

    /**
     * Performs the card functionalities based on the button clicked
     * @param e is the button clicked or the action event that occured
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "View Cards" -> {
                ArrayList<Card> availableCards = new ArrayList<>();
                for(Card card: masterModel.getCardCollection().getCards()){
                    if(card.getCount() > 0){
                        availableCards.add(card);
                    }
                }
                viewCardsPage = new ViewCardsPage("View Cards");
                viewCardsPage.displayCards(availableCards, "View");
                viewCardsPage.setButtonActionListener(v ->{
                    if (v.getSource() instanceof Card) {
                        Card selectedCard = (Card) v.getSource();
                        viewCardDetails = new ViewCardDetails();
                        viewCardDetails.displayCard(selectedCard);
                        masterView.getFrame().setPage(viewCardDetails);
                        masterView.getFrame().setBackButtonActionListener(e1 -> {
                            masterView.getFrame().setPage(viewCardsPage);
                            masterView.getFrame().setBackButtonActionListener(e2 ->
                                    this.goToPage());
                        });
                    }
                });
                masterView.getFrame().setPage(viewCardsPage);
                masterView.getFrame().setBackButtonActionListener(e1 ->
                        this.goToPage());
            }
            case "Increase Card Count" -> {
                viewCardsPage = new ViewCardsPage("Increase Card Count");
                viewCardsPage.displayCards(masterModel.getCardCollection().getCards(), "Select");
                masterView.getFrame().setPage(viewCardsPage);
                masterView.getFrame().setBackButtonActionListener(e1 ->
                        this.goToPage());
                viewCardsPage.setButtonActionListener(v -> {
                    if (v.getSource() instanceof Card) {
                        Card selectedCard = (Card) v.getSource();
                        increaseCardCountView = new IncreaseCardCountView();
                        masterView.getFrame().setPage(increaseCardCountView);
                        masterView.getFrame().setBackButtonActionListener(v1 -> {
                            masterView.getFrame().setPage(viewCardsPage);
                            masterView.getFrame().setBackButtonActionListener(v2 ->
                                    this.goToPage());
                        });
                        increaseCardCountView.setActionListener(i -> {
                            if ("Done".equals(i.getActionCommand())) {
                                int count = increaseCardCountView.getCount();
                                if(count < 0){
                                    JOptionPane.showMessageDialog(
                                            masterView.getFrame(),
                                            "Invalid input.\nPlease try again.",
                                            "Error",
                                            JOptionPane.ERROR_MESSAGE
                                    );
                                } else{
                                    selectedCard.increaseCount(count);
                                    String message = "Increase Card Count Successful!\n" +
                                       String.format("Previous card count: %d\n", selectedCard.getCount() - count) +
                                       String.format("New card count: %d\n", selectedCard.getCount());

                                    JOptionPane.showMessageDialog(
                                            masterView.getFrame(),
                                            message,
                                            "Successful",
                                            JOptionPane.INFORMATION_MESSAGE
                                    );
                                    viewCardsPage.displayCards(masterModel.getCardCollection().getCards(), "Select");
                                    masterView.getFrame().setPage(viewCardsPage);
                                    masterView.getFrame().setBackButtonActionListener(e1 ->
                                            this.goToPage());
                                }
                            }
                        });
                    }
                });
            }

            case "Decrease Card Count" -> {
                ArrayList<Card> availableCards = getAvailableCards();
                viewCardsPage = new ViewCardsPage("Decrease Card Count");
                viewCardsPage.displayCards(availableCards, "Select");
                masterView.getFrame().setPage(viewCardsPage);
                masterView.getFrame().setBackButtonActionListener(e1 ->
                        this.goToPage());
                viewCardsPage.setButtonActionListener(a -> {
                    if (a.getSource() instanceof Card) {
                        Card selectedCard = (Card) a.getSource();
                        decreaseCardCountView = new DecreaseCardCountView();
                        masterView.getFrame().setPage(decreaseCardCountView);
                        masterView.getFrame().setBackButtonActionListener(v1 -> {
                            masterView.getFrame().setPage(viewCardsPage);
                            masterView.getFrame().setBackButtonActionListener(v2 ->
                                    this.goToPage());
                        });
                        decreaseCardCountView.setActionListener(b -> {
                            if ("Done".equals(b.getActionCommand())) {
                                int count = decreaseCardCountView.getCount();
                                if(count < 0){
                                    JOptionPane.showMessageDialog(
                                            masterView.getFrame(),
                                            "Invalid input.\nPlease try again.",
                                            "Error",
                                            JOptionPane.ERROR_MESSAGE
                                    );
                                } else if (count > selectedCard.getCount()) {
                                    JOptionPane.showMessageDialog(
                                            masterView.getFrame(),
                                            "Count inputted is greater than the card count.\n" +
                                                     "Current Card Count: " + selectedCard.getCount(),
                                            "Error",
                                            JOptionPane.ERROR_MESSAGE
                                    );
                                } else{
                                    selectedCard.decreaseCount(count);
                                    String message = "Decrease Card Count Successful!\n" +
                                       String.format("Previous card count: %d\n", selectedCard.getCount() + count) +
                                       String.format("New card count: %d\n", selectedCard.getCount());

                                    JOptionPane.showMessageDialog(
                                            masterView.getFrame(),
                                            message,
                                            "Successful",
                                            JOptionPane.INFORMATION_MESSAGE
                                    );
                                    ArrayList<Card> newAvailableCards = this.getAvailableCards();
                                    viewCardsPage.displayCards(newAvailableCards, "Select");
                                    masterView.getFrame().setPage(viewCardsPage);
                                    masterView.getFrame().setBackButtonActionListener(e1 ->
                                            this.goToPage());
                                }
                            }
                        });
                    }
                });
            }
            case "Sell Card" -> {
                ArrayList<Card> availableCards = getAvailableCards();
                viewCardsPage = new ViewCardsPage("Sell Cards");
                viewCardsPage.displayCards(availableCards, "Sell");
                masterView.getFrame().setPage(viewCardsPage);
                masterView.getFrame().setBackButtonActionListener(e1 ->
                        this.goToPage());
                viewCardsPage.setButtonActionListener(v ->{
                    if (v.getSource() instanceof Card) {
                        Card selectedCard = (Card) v.getSource();
                        String message = "Sell one copy of this card?\n" +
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
                                "Confirm Sell Card",
                                JOptionPane.YES_NO_OPTION
                        );
                        if(result == JOptionPane.YES_OPTION){
                            double amountReceived = Seller.sellCard(masterModel.getCardCollection(), selectedCard);
                            masterView.getFrame().updateMoney();
                            message = selectedCard.getName() + " sold!\n" +
                                    String.format("Original Value: $%.2f\n", selectedCard.getOrigValue()) +
                                    String.format("Real Value: $%.2f\n", selectedCard.getIncValue()) +
                                    String.format("Amount Received: $%.2f", amountReceived);
                            JOptionPane.showMessageDialog(
                                    masterView.getFrame(),
                                    message,
                                    "Card Sold Successfully",
                                    JOptionPane.INFORMATION_MESSAGE
                            );
                            ArrayList<Card> newAvailableCards = getAvailableCards();
                            viewCardsPage.displayCards(newAvailableCards, "Sell");
                        }
                    }
                });
            }
        }
    }

    /**
     * Gets cards from the collection whose card count is greater than 0.
     * @return The Array List of available cards
     */
    public ArrayList<Card> getAvailableCards(){
        ArrayList<Card> availableCards = new ArrayList<>();
        for(Card card: masterModel.getCardCollection().getCards()){
            if(card.getCount() > 0){
                availableCards.add(card);
            }
        }
        return availableCards;
    }

    /**
     * Gets the name of the controller
     * @return "CollectionController" (name of the class controller)
     */
    @Override
    public String getControllerName() {
        return "CollectionController";
    }

    /**
     * Goes to the page set (manage cards page)
     */
    @Override
    public void goToPage() {
        super.goToPage();
        masterView.getFrame().setPage(manageCardsPage);
        masterView.getFrame().setBackButtonActionListener(e ->
                masterController.getController("MainMenuController").goToPage());
    }
}