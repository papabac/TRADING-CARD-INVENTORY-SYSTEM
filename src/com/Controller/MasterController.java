package com.Controller;

import com.Controller.Binder.*;
import com.Controller.Collection.*;
import com.Controller.Deck.*;
import com.Model.CardSystem;
import com.View.MasterView;

import java.util.ArrayList;

public class MasterController {
    private CardSystem masterModel;
    private MasterView masterView;
    private ArrayList<AbstractController> controllers;

    public MasterController(CardSystem masterModel, MasterView masterView){
        this.masterModel = masterModel;
        this.masterView = masterView;
        this.controllers = new ArrayList<>();

        controllers.add(new MainMenuController(masterModel, masterView, this));

        //Collection related controllers
        controllers.add(new CollectionController(masterModel, masterView, this));
        controllers.add(new AddCardController(masterModel, masterView, this));

        //Binder related controllers
        controllers.add(new BinderController(masterModel, masterView, this));
        controllers.add(new CreateBinderController(masterModel, masterView, this));
        controllers.add(new ViewBinderCardsController(masterModel, masterView, this));

        //Deck related controllers
        controllers.add(new DeckController(masterModel, masterView, this));
        controllers.add(new CreateDeckController(masterModel, masterView, this));
        controllers.add(new ViewDeckCardsController(masterModel, masterView, this));

        this.getController("MainMenuController").goToPage();
    }

    public AbstractController getController(String name){
        for(AbstractController controller: controllers){
            if(controller.getControllerName().equalsIgnoreCase(name)){
                return controller;
            }
        }
        return null;
    }
}
