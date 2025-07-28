package com.Controller.Binder;

import com.Controller.AbstractController;
import com.Controller.Collection.CollectionController;
import com.Controller.MasterController;
import com.Model.CardSystem;
import com.View.Binder.ViewBindersPage;
import com.View.MasterView;

import java.awt.event.ActionEvent;

public class ViewBindersController extends AbstractController {
    private ViewBindersPage viewBindersPage;

    public ViewBindersController(CardSystem masterModel, MasterView masterView, MasterController masterController){
        super(masterModel, masterView, masterController);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }

    @Override
    public String getControllerName() {
        return "ViewBindersController";
    }

    @Override
    public void goToPage() {
        super.goToPage();
        viewBindersPage = new ViewBindersPage("View");
        masterView.getFrame().setPage(viewBindersPage);
    }
}
