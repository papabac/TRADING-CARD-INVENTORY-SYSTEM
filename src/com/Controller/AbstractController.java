package com.Controller;
import com.View.BasicPage;

import javax.swing.*;
import java.awt.event.ActionListener;

public abstract class AbstractController implements ActionListener {
    protected BasicPage view;
    protected MainController mainController;

    public AbstractController(MainController mainController){
        this.mainController = mainController;
    }

    public abstract String getControllerName();

    public void goTo(JFrame currentFrame) {
        currentFrame.setVisible(false);
        this.view.setVisible(true);
    }
}
