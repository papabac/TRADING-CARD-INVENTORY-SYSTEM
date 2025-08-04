package com.Controller.Binder;

import com.Controller.AbstractController;
import com.Controller.MasterController;
import com.Model.Binder;
import com.Model.CardSystem;
import com.Model.SellableBinder;
import com.Model.Seller;
import com.View.*;
import com.View.Binder.ManageBindersPage;
import com.View.Binder.SellBinderPage;
import com.View.Binder.ViewBindersPage;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Objects;

/**
 * Controls all binder related actions in the system.
 * @author JR Santiago
 * @author Adrian Bacolod
 */
public class BinderController extends AbstractController {
    private ManageBindersPage manageBindersPage;
    private ViewBindersPage viewBindersPage;
    private SellBinderPage sellBinderPage;
    private ViewBindersPage deleteBindersPage;

    /**
     * Creates the binder controller.
     * @param masterModel The model that holds all collection objects
     * @param masterView The view of the system
     * @param masterController The controller that holds all other controllers
     */
    public BinderController(CardSystem masterModel, MasterView masterView, MasterController masterController){
        super(masterModel, masterView, masterController);
        this.manageBindersPage = new ManageBindersPage();
        this.manageBindersPage.setActionListener(this);
    }

    /**
     * Processes actions in the manage binders menu.
     * @param e The event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "View Binders" -> {
                viewBindersPage = new ViewBindersPage("View Binders");
                viewBindersPage.displayBinders(masterModel.getBinderCollection().getBinders(), "View");
                ViewBinderCardsController controller = (ViewBinderCardsController) masterController.getController("ViewBinderCardsController");
                //get the selected binder and pass it to the view binder controller
                viewBindersPage.setViewActionListener(v ->{
                    if (v.getSource() instanceof Binder){
                        Binder selectedBinder = (Binder) v.getSource();
                        controller.goToPage(selectedBinder);
                    }
                });
                masterView.getFrame().setPage(viewBindersPage);
                masterView.getFrame().setBackButtonActionListener(_ ->
                        this.goToPage());
            }
            case "Create Binder" -> {
                masterController.getController("CreateBinderController").goToPage();
            }
            case "Delete Binder" -> {
                deleteBindersPage = new ViewBindersPage("Delete Binder");
                deleteBindersPage.displayBinders(masterModel.getBinderCollection().getBinders(), "Delete");
                //confirming deletion of selected binder
                deleteBindersPage.setViewActionListener(v ->{
                    if (v.getSource() instanceof Binder){
                        String binderName = ((Binder) v.getSource()).getName();
                        int result = JOptionPane.showConfirmDialog(
                                masterView.getFrame(),
                                "Delete " + binderName + " Binder?",
                                "Confirm Delete",
                                JOptionPane.OK_CANCEL_OPTION);
                        if(result == JOptionPane.OK_OPTION){
                            int binderIndex = masterModel.getBinderCollection().searchBinder(binderName);
                            masterModel.getBinderCollection().deleteBinder(binderIndex, masterModel.getCardCollection());
                            JOptionPane.showMessageDialog(
                                    masterView.getFrame(),
                                    binderName + " Binder deleted.\nCards have been added back to your collection.",
                                    "Delete Successful",
                                    JOptionPane.INFORMATION_MESSAGE
                            );
                            if(masterModel.getBinderCollection().getNumBinders() > 0){
                                deleteBindersPage.displayBinders(masterModel.getBinderCollection().getBinders(), "Delete");
                            }else {
                                masterController.getController("MainMenuController").goToPage();
                            }
                        }
                    }
                });
                masterView.getFrame().setPage(deleteBindersPage);
                masterView.getFrame().setBackButtonActionListener(_ ->
                        this.goToPage()
                );
            }
            case "Sell Binder" -> {
                //getting sellable binders
                ArrayList<Binder> sellableBinders = new ArrayList<>();
                for(Binder binder: masterModel.getBinderCollection().getBinders()){
                    if(binder instanceof SellableBinder){
                        sellableBinders.add(binder);
                    }
                }
                viewBindersPage = new ViewBindersPage("Sell Binder");
                viewBindersPage.displayBinders(sellableBinders, "Sell");
                viewBindersPage.setViewActionListener(v -> {
                    if (v.getSource() instanceof SellableBinder) {
                        SellableBinder selectedBinder = (SellableBinder) v.getSource();
                        sellBinderPage = new SellBinderPage(selectedBinder);
                        masterView.getFrame().setPage(sellBinderPage);
                        masterView.getFrame().setBackButtonActionListener(_ -> {
                            masterView.getFrame().setPage(viewBindersPage);
                            masterView.getFrame().setBackButtonActionListener(_ ->
                                    this.goToPage());
                        });
                        sellBinderPage.setSellActionListener(z -> {
                            if (Objects.equals(z.getActionCommand(), "Sell")) {
                                double moneyReceived = Seller.sellBinder(masterModel.getBinderCollection(), selectedBinder);
                                masterView.getFrame().updateMoney();
                                String message = "Binder sold successfully!\n" +
                                   String.format("Binder Value: $%.2f\n", selectedBinder.getPrice()) +
                                   String.format("Handling fee: $%.2f * %.2f = $%.2f\n",
                                                 selectedBinder.getPrice(), selectedBinder.getTax(),
                                                 selectedBinder.getPrice() * selectedBinder.getTax()) +
                                   String.format("Amount Received: $%.2f", moneyReceived);
                                JOptionPane.showMessageDialog(
                                        masterView.getFrame(),
                                        message,
                                        "Binder Sold",
                                        JOptionPane.INFORMATION_MESSAGE
                                );
                                if (masterModel.getBinderCollection().getNumBinders() > 0) {
                                    this.goToPage();
                                } else {
                                    masterController.getController("MainMenuController").goToPage();
                                }
                            }
                            else if (Objects.equals(z.getActionCommand(), "Cancel")) {
                                masterView.getFrame().setPage(viewBindersPage);
                                masterView.getFrame().setBackButtonActionListener(_ ->
                                        this.goToPage());
                            }
                        });
                    }
                });
                masterView.getFrame().setPage(viewBindersPage);
                masterView.getFrame().setBackButtonActionListener(_ ->
                        this.goToPage());
            }
        }
    }

    /**
     * Gets the name of the controller.
     * @return The name of the controller
     */
    @Override
    public String getControllerName() {
        return "BinderController";
    }

    /**
     * Sets the page to the manage binder menu page.
     */
    @Override
    public void goToPage() {
        super.goToPage();
        masterView.getFrame().setPage(manageBindersPage);
        masterView.getFrame().setBackButtonActionListener(e ->
                masterController.getController("MainMenuController").goToPage()
        );
    }
}