package com.Controller.Binder;

import com.Controller.AbstractController;
import com.Controller.MasterController;
import com.Model.Binder;
import com.Model.CardSystem;
import com.View.Binder.ViewBinderCardsPage;
import com.View.Binder.ViewBindersPage;
import com.View.Collection.ViewCardsPage;
import com.View.MasterView;

import java.awt.event.ActionEvent;

public class ViewBinderCardsController extends AbstractController {
    private ViewBinderCardsPage viewBinderCardsPage;

    public ViewBinderCardsController(CardSystem masterModel, MasterView masterView, MasterController masterController){
        super(masterModel, masterView, masterController);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof Binder) {
            Binder selectedBinder = (Binder) e.getSource();
            viewBinderCards = new ViewCardsPage(selectedBinder.getName());
            viewCardDetails.displayCard(selectedCard);
            masterView.getFrame().setPage(viewCardDetails);
        }
    }

    @Override
    public String getControllerName() {
        return "ViewBindersController";
    }

    public void goToPage(Binder binder) {
        super.goToPage();
        viewBinderCardsPage = new ViewBinderCardsPage("");
        viewBinderCardsPage.setViewActionListener(this);

        masterView.getFrame().setPage(viewBindersPage);
    }
}
