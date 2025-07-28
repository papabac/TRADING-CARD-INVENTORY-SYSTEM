package com.Controller;
import com.Controller.Collection.AddCardController;
import com.Model.CardSystem;
import com.Model.MainMenu;
import com.View.*;

import java.awt.event.ActionEvent;

public class MainMenuController extends AbstractController {
    private MainMenuPage mainMenuPage;
    private MainMenu mainMenu;

    public MainMenuController(CardSystem masterModel, MasterView masterView, MasterController masterController){
        super(masterModel, masterView, masterController);
        this.mainMenu = masterModel.getMainMenu();
        this.mainMenuPage = new MainMenuPage(mainMenu.getOptions());

        mainMenuPage.setActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "Add Card" -> {
                System.out.println("Add Card executed");
                AbstractController c = this.masterController.getController("AddCardController");
                if(c instanceof AddCardController){
                    c.goToPage();
                    ((AddCardController)c).getCardInfo();
                }
                //Adds Manage Cards Menu Option after adding card
                if(mainMenu.getNumOptions() < 4 && masterModel.getCardCollection().getNumUniqueCards() > 0){
                    mainMenu.addManageCardsOption();
                    mainMenuPage.setButtons(mainMenu.getOptions());
                    mainMenuPage.setActionListener(this);
                    mainMenuPage.revalidate();
                    mainMenuPage.repaint();
                }
            }
            case "Manage Cards" -> {
                System.out.println("Manage Cards executed");
                this.masterController.getController("CollectionController").goToPage();
            }

            case "Create Binder" -> {
                System.out.println("Create Binder executed");
                this.masterController.getController("CreateBinderController").goToPage();
                if(masterModel.getBinderCollection().getNumBinders() > 0){
                    mainMenu.changeBinderOption();
                    mainMenuPage.changeBinderOption();
                }
            }
            case "Manage Binders" -> {
                System.out.println("Manage Binders executed");
                this.masterController.getController("BinderController").goToPage();
                mainMenu.changeBinderOption();
                mainMenuPage.changeBinderOption();
            }
            case "Create Deck" -> {
                System.out.println("Create Deck executed");
                //this.masterController.getController("   ").goToPage();
                mainMenu.changeDeckOption();
                mainMenuPage.changeDeckOption();
            }
            case "Manage Decks" -> {
                System.out.println("Manage Decks executed");
                this.masterController.getController("DeckController").goToPage();
                mainMenu.changeDeckOption();
                mainMenuPage.changeDeckOption();
            }
        }
    }

    @Override
    public String getControllerName() {
        return "MainMenuController";
    }

    public void goToPage() {
        masterView.getFrame().setPage(mainMenuPage);
        masterView.getFrame().removeBackButton();
    }
}
