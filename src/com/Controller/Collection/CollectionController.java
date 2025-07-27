package com.Controller.Collection;
import com.Controller.AbstractController;
import com.Controller.MainController;
import com.View.*;
import com.View.Collection.ManageCardsPage;

import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class CollectionController extends AbstractController {
    private ManageCardsPage manageCardsPage;
    private ArrayList<AbstractController> controllers;

    public CollectionController(MasterView view , MainController mainController){
        super(view, mainController);
        this.manageCardsPage = new ManageCardsPage();
        this.manageCardsPage.setActionListener(this);
        this.controllers = new ArrayList<>();
        this.controllers.add(new AddCardsController(view, mainController));
    }

    @Override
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
            case "View Cards" -> {
                System.out.println("View Cards executed");
            }
            case "Increase Card Count" -> {
                System.out.println("Increase Card Count executed");
            }

            case "Decrease Card Count" -> {
                System.out.println("Decrease Card Count executed");
            }
            case "Sell Card" -> {
                System.out.println("Sell Card executed");
            }
        }
    }

    @Override
    public String getControllerName() {
        return "CollectionController";
    }

    @Override
    public void goTo() {
        view.getFrame().setPage(manageCardsPage);
    }
}
