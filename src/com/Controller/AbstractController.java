package com.Controller;
import com.Model.CardSystem;
import com.View.MasterView;

import java.awt.event.ActionListener;

public abstract class AbstractController implements ActionListener {
    protected CardSystem masterModel;
    protected MasterView masterView;
    protected MasterController masterController;

    public AbstractController(CardSystem masterModel, MasterView masterView, MasterController masterController){
        this.masterModel = masterModel;
        this.masterView = masterView;
        this.masterController = masterController;
    }

    public abstract String getControllerName();

    public void goToPage(){
        masterView.getFrame().addBackButton();
        masterView.getFrame().setBackButtonActionListener(this);
    }
}
