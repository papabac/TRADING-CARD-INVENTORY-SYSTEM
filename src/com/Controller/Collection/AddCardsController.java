package com.Controller.Collection;

import com.Controller.AbstractController;
import com.Controller.MainController;
import com.View.Collection.AddCardsPage;
import com.View.MasterView;

import java.awt.event.ActionEvent;

public class AddCardsController extends AbstractController {
    private AddCardsPage addCardsPage;

    public AddCardsController(MasterView view, MainController mainController){
        super(view, mainController);
        this.addCardsPage = new AddCardsPage();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }

    @Override
    public AbstractController getController(String name) {
        return null;
    }

    @Override
    public String getControllerName() {
        return "AddCardsController";
    }

    @Override
    public void goTo() {
        view.getFrame().setPage(addCardsPage);
    }
}
