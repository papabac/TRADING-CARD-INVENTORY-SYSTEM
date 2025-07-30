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
    private ViewCardOptionsPage viewCardOptionsPage;
    private IncreaseCardCountView increaseCardCountView;
    private DecreaseCardCountView decreaseCardCountView;
    private SuccessfulPage successfulPage;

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
                    }
                });
                masterView.getFrame().setPage(viewCardsPage);
            }
            case "Increase Card Count" -> {
                viewCardsPage = new ViewCardsPage("Increase Card Count");
                viewCardsPage.displayCards(masterModel.getCardCollection().getCards(), "Select");
                masterView.getFrame().setPage(viewCardsPage);
                viewCardsPage.setButtonActionListener(v -> {
                    if (v.getSource() instanceof Card) {
                        Card selectedCard = (Card) v.getSource();
                        increaseCardCountView = new IncreaseCardCountView();
                        masterView.getFrame().setPage(increaseCardCountView);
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
                                }
                                viewCardsPage.displayCards(masterModel.getCardCollection().getCards(), "Select");
                                masterView.getFrame().setPage(viewCardsPage);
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
                viewCardsPage.setButtonActionListener(a -> {
                    if (a.getSource() instanceof Card) {
                        Card selectedCard = (Card) a.getSource();
                        decreaseCardCountView = new DecreaseCardCountView();
                        masterView.getFrame().setPage(decreaseCardCountView);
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
                                }
                                ArrayList<Card> newAvailableCards = this.getAvailableCards();
                                viewCardsPage.displayCards(newAvailableCards, "Select");
                                masterView.getFrame().setPage(viewCardsPage);
                            }
                        });
                    }
                });
            }
            case "Sell Card" -> {
                viewCardsPage = new ViewCardsPage("View Cards");
                viewCardsPage.displayCards(masterModel.getCardCollection().getCards(), "Sell");
                masterView.getFrame().setPage(viewCardsPage);
                viewCardsPage.setButtonActionListener(v ->{
                    if (v.getSource() instanceof Card) {
                        Card selectedCard = (Card) v.getSource();
                        viewCardOptionsPage = new ViewCardOptionsPage("Sell");
                        viewCardOptionsPage.displayCard(selectedCard);
                        masterView.getFrame().setPage(viewCardOptionsPage);
                        viewCardOptionsPage.setOptionActionListener(z ->{
                            if (Objects.equals(z.getActionCommand(), "Sell")){
                                masterModel.getCardCollection().removeCard(selectedCard.getName());
                                successfulPage = new SuccessfulPage("Card Sold Successfully!");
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
    }
}