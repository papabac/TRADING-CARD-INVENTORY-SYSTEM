package com.Controller;
import com.View.MainFrame;
import com.View.MasterView;

import javax.swing.*;
import java.awt.event.ActionListener;

public abstract class AbstractController implements ActionListener {
    //protected CardSystem model;
    protected MasterView view;
    protected MainController mainController;

    public AbstractController(MasterView view, MainController mainController){
        this.view = view;
        this.mainController = mainController;
    }

    public abstract String getControllerName();

    public abstract void goTo();
}
