package com.Controller;

import com.View.*;

import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class BinderController extends AbstractController{
    private ManageBindersPage manageBindersPage;
    private ArrayList<AbstractController> controllers;

    public BinderController(MasterView view , MainController mainController){
        super(view, mainController);
        //this.manageBindersPage = new ManageBindersPage();
        this.controllers = new ArrayList<>();
        this.controllers.add(new AddCardsController(view, mainController));
        this.goTo();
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

    }
}
