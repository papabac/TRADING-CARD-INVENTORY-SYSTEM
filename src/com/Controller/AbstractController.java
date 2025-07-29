package com.Controller;
import com.Model.CardSystem;
import com.View.MasterView;

import java.awt.event.ActionListener;

/**
 * This class is a template controller for
 * other controllers to use
 * @author JR Santiago
 */

public abstract class AbstractController implements ActionListener {
    protected CardSystem masterModel;
    protected MasterView masterView;
    protected MasterController masterController;

    /**
     * Stores the card systems, main frame and
     * master controller
     * @param masterModel is the card system
     * @param masterView is the main frame of the program
     * @param masterController is the master controller of all the controllers
     */

    public AbstractController(CardSystem masterModel, MasterView masterView, MasterController masterController){
        this.masterModel = masterModel;
        this.masterView = masterView;
        this.masterController = masterController;
    }

    /**
     * Gets the name of the controller, every controller under
     * this class has to implement this function
     */

    public abstract String getControllerName();

    /**
     * Goes to the page set, adds a back button each time
     * a page is set
     */

    public void goToPage(){
        masterView.getFrame().addBackButton();
        masterView.getFrame().setBackButtonActionListener(this);
    }
}
