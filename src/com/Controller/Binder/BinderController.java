package com.Controller.Binder;

import com.Controller.AbstractController;
import com.Controller.MainMenuController;
import com.Controller.MasterController;
import com.Model.CardSystem;
import com.View.*;
import com.View.Binder.ManageBindersPage;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class BinderController extends AbstractController {
    private ManageBindersPage manageBindersPage;

    public BinderController(CardSystem model, MasterView view, MasterController masterController){
        super(model, view, masterController);
        this.manageBindersPage = new ManageBindersPage();
        this.manageBindersPage.setActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "View Binders" -> {
                System.out.println("View Binders executed");
            }
            case "Create Binder" -> {
                System.out.println("Create Binder executed");
                masterController.getController("CreateBinderController").goToPage();
            }

            case "Delete Binder" -> {
                System.out.println("Delete Binder executed");
            }
            case "Sell Binder" -> {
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
