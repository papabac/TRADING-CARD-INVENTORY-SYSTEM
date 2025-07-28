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
                CreateBinderController controller = (CreateBinderController)this.masterController.getController("CreateBinderController");

                controller.goToPage(()-> {
                    if (masterModel.getBinderCollection().getNumBinders() > 0 &&
                        mainMenu.getOptions().contains("Create Binder"))
                        changeBinderOption();
                });
            }
            case "Manage Binders" -> {
                System.out.println("Manage Binders executed");
                BinderController controller = (BinderController)this.masterController.getController("BinderController");

                controller.goToPage(()->{
                    if(masterModel.getBinderCollection().getNumBinders() == 0 &&
                       mainMenu.getOptions().contains("Manage Binders"))
                        changeBinderOption();
                });
            }
            case "Create Deck" -> {
                System.out.println("Create Deck executed");
                CreateDeckController controller = (CreateDeckController)this.masterController.getController("CreateDeckController");

                controller.goToPage(() -> {
                    if (masterModel.getDeckCollection().getNumDecks() > 0)
                        changeDeckOption();
                });
            }
            case "Manage Decks" -> {
                System.out.println("Manage Decks executed");
                DeckController controller = (DeckController) this.masterController.getController("DeckController");

                controller.goToPage(() -> {
                    if (masterModel.getDeckCollection().getNumDecks() == 0 &&
                        mainMenu.getOptions().contains("Manage Decks"))
                        changeDeckOption();
                });
            }
        }
    }

    public void changeBinderOption(){
        mainMenu.changeBinderOption();
        mainMenuPage.changeBinderOption();
    }

    public void changeDeckOption(){
        mainMenu.changeDeckOption();
        mainMenuPage.changeDeckOption();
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
