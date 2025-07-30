package com.Controller.Binder;

import com.Controller.AbstractController;
import com.Controller.MasterController;
import com.Model.*;
import com.View.Binder.CreateBinderPage;
import com.View.MasterView;

import javax.swing.*;
import java.awt.event.ActionEvent;

/**
 * The controller for creating a binder and
 * performing input validation on user input.
 * @author JR Santiago
 */
public class CreateBinderController extends AbstractController {
    private CreateBinderPage createBinderPage;
    private Runnable proceedRunnable;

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
                    showCreateBinderSuccessful(storeBinder());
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
     * Creates a new binder and stores it in the binder collection
     * with the name and type inputted by the user.
     * @return a new binder
     */
    public Binder storeBinder(){
        Binder temp = null;
        switch (createBinderPage.getBinderType()){
            case 1 -> temp = new Binder(createBinderPage.getBinderName());
            case 2 -> temp = new CollectorBinder(createBinderPage.getBinderName());
            case 3 -> temp = new PauperBinder(createBinderPage.getBinderName());
            case 4 -> temp = new RaresBinder(createBinderPage.getBinderName());
            case 5 -> temp = new LuxuryBinder(createBinderPage.getBinderName());
        }
        masterModel.getBinderCollection().addBinder(temp);
        return temp;
    }

    /**
     * Displays a pop-up notifying the user that the binder was created.
     * @param binder The created binder
     */
    public void showCreateBinderSuccessful(Binder binder){
        String binderType = switch (binder) {
            case LuxuryBinder luxuryBinder -> "Luxury";
            case RaresBinder raresBinder -> "Rares";
            case PauperBinder pauperBinder -> "Pauper";
            case CollectorBinder collectorBinder -> "Collector";
            default -> "Non-curated";
        };

        String message = "BINDER CREATED!\n" +
                         "=============================\n" +
           String.format("Name: %s\n", binder.getName()) +
           String.format("Type: %s\n", binderType) +
                         "=============================\n" +
                         "View this binder in Manage Binders\n" +
                         "menu to add cards.";

        JOptionPane.showMessageDialog(
                masterView.getFrame(),
                message,
                "Binder Created Successfully",
                JOptionPane.INFORMATION_MESSAGE
        );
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
        //for changing the option in the main menu when a binder is created
        this.proceedRunnable = () -> {
            masterController.getController("MainMenuController").goToPage();
            runnable.run();
        };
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

        this.proceedRunnable = () -> masterController.getController("MainMenuController").goToPage();
    }
}