package com.Controller.Collection;

import com.Controller.AbstractController;
import com.Controller.MainMenuController;
import com.Controller.MasterController;
import com.Model.CardSystem;
import com.View.Collection.AddCardsPage;
import com.View.MasterView;

import java.awt.event.ActionEvent;

public class AddCardController extends AbstractController {
    private AddCardsPage addCardsPage;

    public AddCardController(CardSystem model, MasterView view, MasterController masterController){
        super(model, view, masterController);
        this.addCardsPage = new AddCardsPage();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch(e.getActionCommand()){
            case "Back" -> {
                masterController.getController("MainMenuController").goToPage();
            }
        }
    }

    public void getCardInfo(){

    }

    @Override
    public String getControllerName() {
        return "AddCardController";
    }

    @Override
    public void goToPage() {
        super.goToPage();
        masterView.getFrame().setPage(addCardsPage);
    }
}
