package com.Controller;
import com.Controller.Binder.BinderController;
import com.Controller.Binder.CreateBinderController;
import com.Controller.Collection.AddCardController;
import com.Controller.Deck.CreateDeckController;
import com.Controller.Deck.DeckController;
import com.Model.CardSystem;
import com.Model.MainMenu;
import com.View.*;

import java.awt.event.ActionEvent;

/**
 * This class is the controller responsible for
 * handling the main menu
 * @author JR Santiago
 * @author Adrian Bacolod
 */

public class MainMenuController extends AbstractController {
    private MainMenuPage mainMenuPage;
    private MainMenu mainMenu;

    /**
     * Stores the master components and creates a new main menu page and
     * stores the main menu model. An action listener for when buttons are clicked
     * is also set.
     * @param masterModel is the card system
     * @param masterView is the main frame of the program
     * @param masterController is the master controller of all the controllers
     */

    public MainMenuController(CardSystem masterModel, MasterView masterView, MasterController masterController){
        super(masterModel, masterView, masterController);
        this.mainMenu = masterModel.getMainMenu();
        this.mainMenuPage = new MainMenuPage(mainMenu.getOptions());

        mainMenuPage.setActionListener(this);
    }

    /**
     * Performs the functionalities of the main menu based on the button clicked
     * @param e is the button clicked or the action event that occured
     */

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "Add Card" -> {
                AddCardController controller = (AddCardController)this.masterController.getController("AddCardController");
                controller.goToPage(()->{
                    //Adds Manage Cards Menu Option after adding card
                    if(mainMenu.getNumOptions() < 4 && masterModel.getCardCollection().getNumUniqueCards() > 0){
                        mainMenu.addManageCardsOption();
                        mainMenuPage.setButtons(mainMenu.getOptions());
                        mainMenuPage.setActionListener(this);
                        mainMenuPage.revalidate();
                        mainMenuPage.repaint();
                    }
                });
            }
            case "Manage Cards" -> {
                this.masterController.getController("CollectionController").goToPage();
            }

            case "Create Binder" -> {
                CreateBinderController controller = (CreateBinderController)this.masterController.getController("CreateBinderController");

                controller.goToPage(()-> {
                    if (masterModel.getBinderCollection().getNumBinders() > 0 &&
                        mainMenu.getOptions().contains("Create Binder"))
                        changeBinderOption();
                });
            }
            case "Manage Binders" -> {
                BinderController controller = (BinderController)this.masterController.getController("BinderController");

                controller.goToPage(()->{
                    if(masterModel.getBinderCollection().getNumBinders() == 0 &&
                       mainMenu.getOptions().contains("Manage Binders"))
                        changeBinderOption();
                });
            }
            case "Create Deck" -> {
                CreateDeckController controller = (CreateDeckController)this.masterController.getController("CreateDeckController");

                controller.goToPage(() -> {
                    if (masterModel.getDeckCollection().getNumDecks() > 0)
                        changeDeckOption();
                });
            }
            case "Manage Decks" -> {
                DeckController controller = (DeckController) this.masterController.getController("DeckController");

                controller.goToPage(() -> {
                    if (masterModel.getDeckCollection().getNumDecks() == 0 &&
                        mainMenu.getOptions().contains("Manage Decks"))
                        changeDeckOption();
                });
            }
        }
    }

    /**
     * The binder option changes from "create binder" to
     * "manage binders" when a binder is created in the system
     */

    public void changeBinderOption(){
        mainMenu.changeBinderOption();
        mainMenuPage.changeBinderOption();
    }

    /**
     * The deck option changes from "create deck" to
     * "manage decks" when a deck is created in the system
     */

    public void changeDeckOption(){
        mainMenu.changeDeckOption();
        mainMenuPage.changeDeckOption();
    }

    /**
     * Gets the name of the controller
     * @return "MainMenuController" (name of the class controller)
     */

    @Override
    public String getControllerName() {
        return "MainMenuController";
    }

    /**
     * Goes to the page set (main menu page)
     */

    public void goToPage() {
        masterView.getFrame().setPage(mainMenuPage);
        masterView.getFrame().removeBackButton();
    }
}
