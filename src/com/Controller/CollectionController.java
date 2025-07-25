package com.Controller;
import com.View.*;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class CollectionController extends AbstractController{
    private CollectionPage collectionPage;
    private ArrayList<AbstractController> controllers;

    public CollectionController(MasterView view ,MainController mainController){
        super(view, mainController);
        this.collectionPage = new CollectionPage();
        this.controllers = new ArrayList<>();
        this.controllers.add(new AddCardsController(view, mainController));
        this.goTo();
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
        view.getFrame().setPage(collectionPage);
    }
}
