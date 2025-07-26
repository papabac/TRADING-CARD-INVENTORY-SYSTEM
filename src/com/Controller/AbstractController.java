package com.Controller;
import com.View.MasterView;

import java.awt.event.ActionListener;

public abstract class AbstractController implements ActionListener {
    //protected CardSystem model;
    protected MasterView view;
    protected MainController mainController;

    public AbstractController(MasterView view, MainController mainController){
        //this.model = model;
        this.view = view;
        this.mainController = mainController;
    }

    public abstract AbstractController getController(String name);

    public abstract String getControllerName();

    public abstract void goTo();
}
