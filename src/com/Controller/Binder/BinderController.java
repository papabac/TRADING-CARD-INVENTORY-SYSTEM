package com.Controller.Binder;

import com.Controller.AbstractController;
import com.Controller.MainMenuController;
import com.Controller.MasterController;
import com.Model.Binder;
import com.Model.Card;
import com.Model.CardSystem;
import com.View.*;
import com.View.Binder.ManageBindersPage;
import com.View.Binder.SellBinderPage;
import com.View.Binder.ViewBindersPage;
import com.View.Collection.ViewCardDetails;
import com.View.Collection.ViewCardsPage;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class BinderController extends AbstractController {
    private ManageBindersPage manageBindersPage;
    private ViewBindersPage viewBindersPage;
    private SellBinderPage sellBinderPage;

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
                System.out.println("Delete Binder executed");
            }
            case "Sell Binder" -> {
                viewBindersPage = new ViewBindersPage("Sell Binder");
                viewBindersPage.displaySellableBinders(masterModel.getBinderCollection().getBinders(), "Sell");
                viewBindersPage.setViewActionListener(v ->{
                    if (v.getSource() instanceof Binder){
                        Binder selectedBinder = (Binder) v.getSource();
                        sellBinderPage = new SellBinderPage(selectedBinder, selectedBinder.getName());
                        masterView.getFrame().setPage(sellBinderPage);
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
                masterController.getController("MainMenu").goToPage();
                runnable.run();
            }
        };
    }
}
