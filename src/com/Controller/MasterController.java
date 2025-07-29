package com.Controller;

import com.Controller.Binder.*;
import com.Controller.Collection.*;
import com.Controller.Deck.*;
import com.Model.CardSystem;
import com.View.MasterView;

import java.util.ArrayList;

/**
 * This class is the controller of all the controllers.
 * Also contains the card systems and main frame
 * @author JR Santiago
 */

public class MasterController {
    private CardSystem masterModel;
    private MasterView masterView;
    private ArrayList<AbstractController> controllers;

    /**
     * stores the card systems and main frame and
     * creates the list of controllers to be used in the whole
     * program, tbe main menu controller is then obtained
     * to go to the main menu
     * @param masterModel is the card system
     * @param masterView is the main frame of the program
     */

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

    /**
     * Gets a controller
     * @param name is the name of controller to get
     */

    public AbstractController getController(String name){
        for(AbstractController controller: controllers){
            if(controller.getControllerName().equalsIgnoreCase(name)){
                return controller;
            }
        }
        return null;
    }
}
