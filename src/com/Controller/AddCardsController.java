package com.Controller;

import com.View.AddCardsPage;
import java.awt.event.ActionEvent;
import java.lang.foreign.AddressLayout;

public class AddCardsController extends AbstractController{
    private MainController controller;

    public AddCardsController(MainController mainController){
        super(mainController);
        this.view = new AddCardsPage();
        this.view.setVisible(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }

    @Override
    public String getControllerName() {
        return "AddCardsController";
    }
}
