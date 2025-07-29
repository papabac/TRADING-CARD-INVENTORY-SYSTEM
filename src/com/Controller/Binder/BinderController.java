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

public class BinderController extends AbstractController {
    private ManageBindersPage manageBindersPage;
    private ViewBindersPage viewBindersPage;
    private SellBinderPage sellBinderPage;
    private ViewBindersPage deleteBindersPage;
    private SuccessfulPage successfulPage;

    public BinderController(CardSystem model, MasterView view, MasterController masterController){
        super(model, view, masterController);
        this.manageBindersPage = new ManageBindersPage();
        this.manageBindersPage.setActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "View Binders" -> {
                viewBindersPage = new ViewBindersPage("View Binders");
                viewBindersPage.displayBinders(masterModel.getBinderCollection().getBinders(), "View");
                ViewBinderCardsController controller = (ViewBinderCardsController) masterController.getController("ViewBinderCardsController");
                viewBindersPage.setViewActionListener(v ->{
                    if (v.getSource() instanceof Binder){
                        Binder selectedBinder = (Binder) v.getSource();
                        controller.goToPage(selectedBinder);
                    }
                });
                masterView.getFrame().setPage(viewBindersPage);
            }
            case "Create Binder" -> {
                masterController.getController("CreateBinderController").goToPage();
            }

            case "Delete Binder" -> {
                deleteBindersPage = new ViewBindersPage("Delete Binder");
                deleteBindersPage.displayBinders(masterModel.getBinderCollection().getBinders(), "Delete");
                deleteBindersPage.setViewActionListener(v ->{
                    if (v.getSource() instanceof Binder){
                        String binderName = ((Binder) v.getSource()).getName();
                        int result = JOptionPane.showConfirmDialog(
                                masterView.getFrame(),
                                "Are you sure you want to delete " + binderName + " Binder?",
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
                            System.out.println("Num Binders: "+masterModel.getBinderCollection().getNumBinders());
                            deleteBindersPage.displayBinders(masterModel.getBinderCollection().getBinders(), "Delete");
                        }
                    }
                });
                masterView.getFrame().setPage(deleteBindersPage);
            }
            case "Sell Binder" -> {
                viewBindersPage = new ViewBindersPage("Sell Binder");
                ArrayList<Binder> sellableBinders = new ArrayList<>();
                for(Binder binder: masterModel.getBinderCollection().getBinders()){
                    if(binder instanceof SellableBinder){
                        sellableBinders.add(binder);
                    }
                }
                viewBindersPage.displayBinders(sellableBinders, "Sell");
                viewBindersPage.setViewActionListener(v -> {
                    if (v.getSource() instanceof SellableBinder) {
                        SellableBinder selectedBinder = (SellableBinder) v.getSource();
                        sellBinderPage = new SellBinderPage(selectedBinder, selectedBinder.getName());
                        masterView.getFrame().setPage(sellBinderPage);
                        sellBinderPage.setSellActionListener(z -> {
                            if (Objects.equals(z.getActionCommand(), "Sell")) {
                                double moneyReceived = Seller.sellBinder(masterModel.getBinderCollection(), selectedBinder);
                                masterView.getFrame().updateMoney();
                                String message = "Binder sold successfully!\n" +
                                                 String.format("Binder Value: $%.2f\n", selectedBinder.getPrice()) +
                                                 String.format("Handling fee: $%.2f * %.2f = $%.2f\n",
                                                         selectedBinder.getPrice(), selectedBinder.getTax(),
                                                         selectedBinder.getPrice() * selectedBinder.getTax()) +
                                                 String.format("Total Received: $%.2f", moneyReceived);
                                JOptionPane.showMessageDialog(
                                        masterView.getFrame(),
                                        message,
                                        "Successful",
                                        JOptionPane.INFORMATION_MESSAGE
                                );
                                masterController.getController("MainMenuController").goToPage();
                            }
                            else if (Objects.equals(z.getActionCommand(), "Cancel")) {
                                masterController.getController("MainMenuController").goToPage();
                            }
                        });
                    }
                });
                masterView.getFrame().setPage(viewBindersPage);
                System.out.println("Sell Binder executed");
            }
        }
    }



    @Override
    public String getControllerName() {
        return "BinderController";
    }

    public void goToPage(Runnable runnable) {
        super.goToPage();
        masterView.getFrame().setPage(manageBindersPage);

        ActionListener listener = e -> {
            if(e.getActionCommand().equalsIgnoreCase("Back")){
                masterController.getController("MainMenuController").goToPage();
                runnable.run();
            }
        };
        masterView.getFrame().setBackButtonActionListener(listener);
    }
}