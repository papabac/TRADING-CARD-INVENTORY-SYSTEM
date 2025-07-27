package com.Controller.Binder;

import com.Controller.AbstractController;
import com.Controller.MainController;
import com.View.*;
import com.View.Binder.ManageBindersPage;

import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class BinderController extends AbstractController {
    private ManageBindersPage manageBindersPage;
    private ArrayList<AbstractController> controllers;

    public BinderController(MasterView view , MainController mainController){
        super(view, mainController);
        this.manageBindersPage = new ManageBindersPage();
        this.manageBindersPage.setActionListener(this);
        this.controllers = new ArrayList<>();
        //this.controllers.add(new ViewBindersController(view, mainController));
        //this.controllers.add(new CreateBinderController(view, mainController));
        //this.controllers.add(new DeleteBinderController(view, mainController));
        //this.controllers.add(new SellBinderController(view, mainController));
    }

    @Override
    public String getControllerName() {
        return "BinderController";
    }

    @Override
    public void goTo() {
        view.getFrame().setPage(manageBindersPage);
    }

    public AbstractController getController(String name){
        for(AbstractController c: controllers){
            if(c.getControllerName().equalsIgnoreCase(name))
                return c;
        }
        return null;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "View Binders" -> {
                System.out.println("View Binders executed");
            }
            case "Create Binder" -> {
                System.out.println("Create Binder executed");
            }

            case "Delete Binder" -> {
                System.out.println("Delete Binder executed");
            }
            case "Sell Binder" -> {
                System.out.println("Sell Binder executed");
            }
        }
    }
}
