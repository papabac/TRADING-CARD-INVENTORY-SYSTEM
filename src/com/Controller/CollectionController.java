package com.Controller;
import com.View.*;

import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class CollectionController extends AbstractController{
    private ManageCardsPage manageCardsPage;
    private ArrayList<AbstractController> controllers;

    public CollectionController(MasterView view ,MainController mainController){
        super(view, mainController);
        this.manageCardsPage = new ManageCardsPage();
        this.controllers = new ArrayList<>();
        this.controllers.add(new AddCardsController(view, mainController));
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
