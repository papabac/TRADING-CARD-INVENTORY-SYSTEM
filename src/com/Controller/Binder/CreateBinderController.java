package com.Controller.Binder;

import com.Controller.AbstractController;
import com.Controller.MasterController;
import com.Model.*;
import com.View.Binder.CreateBinderPage;
import com.View.MasterView;
import com.View.SuccessfulPage;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * The controller for creating a binder and
 * performing input validation on user input.
 * @author JR Santiago
 */
public class CreateBinderController extends AbstractController {
    private CreateBinderPage createBinderPage;
    private SuccessfulPage successfulPage;

    /**
     * Creates the create binder controller.
     * @param masterModel The model that holds all collection objects
     * @param masterView The view of the system
     * @param masterController The controller that holds all other controllers
     */
    public CreateBinderController(CardSystem masterModel, MasterView masterView, MasterController masterController){
        super(masterModel, masterView, masterController);
    }

    /**
     * Performs input validation when the user clicks enter
     * and creates a binder when input is valid.
     * @param e the event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getActionCommand().equals("Enter")){
            if(this.masterModel.getBinderCollection().searchBinder(createBinderPage.getBinderName()) == -1){
                if (isValidBinderType(createBinderPage.getBinderName(), createBinderPage.getBinderSellable(), createBinderPage.getBinderType())) {
                    Binder temp = createNewBinder(createBinderPage.getBinderName(), createBinderPage.getBinderType());
                    /*
                    switch (temp) {
                        case CollectorBinder collectorBinder -> System.out.println("Type: Collector Binder");
                        case PauperBinder pauperBinder -> System.out.println("Type: Pauper Binder");
                        case RaresBinder raresBinder -> System.out.println("Type: Rares Binder");
                        case LuxuryBinder luxuryBinder -> System.out.println("Type: Luxury Binder");
                        default -> System.out.println("Type: Non-Curated Binder");
                    }*/
                    if(masterModel.getCardCollection().hasAvailableCards()){
                        //insert code for adding cards to binder
                        this.masterView.getFrame().setPage(successfulPage); // remove
                    }
                    else {
                        this.masterView.getFrame().setPage(successfulPage);
                    }
                    masterModel.getBinderCollection().addBinder(temp);
                    Sorter.sortBinders(masterModel.getBinderCollection().getBinders());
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
                        "Binder with this name already exists.\nPlease enter a different name.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
        else if (e.getActionCommand().equals("Back")) {
            this.masterController.getController("MainMenuController").goToPage();
        }
    }

    /**
     * Validates the type of the binder.
     * @param binderName The name of the binder
     * @param binderSellable Whether the binder is sellable or not
     * @param binderType The type of binder
     * @return true when the input is valid, false when it is not
     */
    public boolean isValidBinderType(String binderName, int binderSellable, int binderType){
        if(binderName != null && binderSellable != -1 && binderType != -1){
            if (binderSellable == 1) {
                return binderType > 2;
            } else
                return binderType <= 2;
        }
        else return false;
    }

    /**
     * Creates a new binder.
     * @param binderName The name of the binder
     * @param binderType The type of the binder
     * @return a new binder
     */
    public Binder createNewBinder(String binderName, int binderType){
        Binder temp = null;
        switch (binderType){
            case 1 -> temp = new Binder(binderName);
            case 2 -> temp = new CollectorBinder(binderName);
            case 3 -> temp = new PauperBinder(binderName);
            case 4 -> temp = new RaresBinder(binderName);
            case 5 -> temp = new LuxuryBinder(binderName);
        }
        return temp;
    }

    /**
     * Gets the name of the controller.
     * @return The name of the controller
     */
    @Override
    public String getControllerName() {
        return "CreateBinderController";
    }

    /**
     * Sets the page to the create binder
     * page when coming from the main menu.
     * @param runnable The code to be run when the back button is clicked
     */
    public void goToPage(Runnable runnable) {
        super.goToPage();
        this.createBinderPage = new CreateBinderPage();
        this.masterView.getFrame().setPage(createBinderPage);
        this.createBinderPage.setActionListener(this);

        ActionListener listener = e -> {
            if(e.getActionCommand().equals("Proceed")){
                masterController.getController("MainMenuController").goToPage();
                createBinderPage = null;
                successfulPage = null;
                runnable.run();
            }
        };
        successfulPage = new SuccessfulPage("Binder Created!");
        successfulPage.setActionListener(listener);
    }

    /**
     * Sets the page to the create binder page
     * when coming from the manage binders page.
     */
    @Override
    public void goToPage() {
        super.goToPage();
        this.createBinderPage = new CreateBinderPage();
        this.masterView.getFrame().setPage(createBinderPage);
        this.createBinderPage.setActionListener(this);

        ActionListener listener = e -> {
            if(e.getActionCommand().equals("Proceed")){
                masterController.getController("MainMenuController").goToPage();
                createBinderPage = null;
                successfulPage = null;
            }
        };
        successfulPage = new SuccessfulPage("Binder Created!");
        successfulPage.setActionListener(listener);
    }
}