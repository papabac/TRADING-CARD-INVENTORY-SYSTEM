package com.Controller;
import com.Controller.Binder.BinderController;
import com.Controller.Collection.CollectionController;
import com.Controller.Deck.DeckController;
import com.Model.MainMenu;
import com.View.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class MainController implements ActionListener {
    private MasterView view;
    private MainMenuPage mainMenuPage;
    private MainMenu mainMenu;
    private ArrayList<AbstractController> controllers;

    public MainController(MasterView view, MainMenu menu){
        this.view = view;
        this.mainMenu = menu;
        this.mainMenuPage = new MainMenuPage(mainMenu.getOptions());

        this.controllers = new ArrayList<>();
        this.controllers.add(new CollectionController(view, this));
        this.controllers.add(new BinderController(view, this));
        this.controllers.add(new DeckController(view, this));

        mainMenuPage.setActionListener(this);
        this.goTo();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "Add Card" -> {
                System.out.println("Add Card executed");
                this.getController("CollectionController").getController("AddCardsController").goTo();
                if(mainMenu.getNumOptions() < 4){
                    mainMenu.addManageCardsOption();
                    mainMenuPage.setButtons(mainMenu.getOptions());
                    mainMenuPage.setActionListener(this);
                    mainMenuPage.revalidate();
                    mainMenuPage.repaint();
                }
            }
            case "Manage Cards" -> {
                System.out.println("Manage Cards executed");
                this.getController("CollectionController").goTo();
            }

            case "Create Binder" -> {
                System.out.println("Create Binder executed");
                mainMenu.changeBinderOption();
                mainMenuPage.changeBinderOption();
            }
            case "Manage Binders" -> {
                System.out.println("Manage Binders executed");
                getController("BinderController").goTo();
                mainMenu.changeBinderOption();
                mainMenuPage.changeBinderOption();
            }
            case "Create Deck" -> {
                System.out.println("Create Deck executed");
                mainMenu.changeDeckOption();
                mainMenuPage.changeDeckOption();
            }
            case "Manage Decks" -> {
                System.out.println("Manage Decks executed");
                getController("DeckController").goTo();
                mainMenu.changeDeckOption();
                mainMenuPage.changeDeckOption();
            }
        }
    }

    public AbstractController getController(String name){
        for(AbstractController c: controllers){
            if(c.getControllerName().equalsIgnoreCase(name))
                return c;
        }
        return null;
    }

    public void goTo() {
        view.getFrame().setPage(mainMenuPage);
    }
}
