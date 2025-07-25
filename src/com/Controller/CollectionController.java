package com.Controller;
import com.View.*;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class CollectionController extends AbstractController{
    private MainController mainController;
    private ArrayList<AbstractController> controllers;

    public CollectionController(MainController mainController){
        super(mainController);
        this.view = new CollectionPage();
        this.view.setVisible(false);

        this.controllers = new ArrayList<>();

        this.controllers.add(new AddCardsController(mainController));
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }

    @Override
    public String getControllerName() {
        return "CollectionController";
    }

    public AbstractController getController(String name){
        for(AbstractController c: controllers){
            if(c.getControllerName().equalsIgnoreCase(name))
                return c;
        }
        return null;
    }
}
