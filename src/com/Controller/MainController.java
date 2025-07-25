package com.Controller;
import com.Model.MainMenu;
import com.View.*;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class MainController implements ActionListener {
    private MainMenuPage view;
    private MainMenu mainMenu;
    private ArrayList<AbstractController> controllers;

    public MainController(MainMenuPage view, MainMenu menu){
        this.view = view;
        this.mainMenu = menu;
        this.controllers = new ArrayList<>();

        this.controllers.add(new CollectionController(this));
        //this.controllers.add(new BinderController(this));
        //this.controllers.add(new DeckController(this));

        view.setActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "Add Card" -> {
                System.out.println("Add Card executed");
                AbstractController collectionController = this.getController("CollectionController");
                if(collectionController instanceof CollectionController){
                    ((CollectionController)collectionController).getController("AddCardsController").goTo(this.view);
                }
                if(mainMenu.getNumOptions() < 4){
                    mainMenu.addManageCardsOption();
                    view.setButtons(mainMenu.getOptions());
                    view.setActionListener(this);
                    view.revalidate();
                    view.repaint();
                }
            }
            case "Manage Cards" -> {
                System.out.println("Manage Cards executed");
            }

            case "Create Binder" -> {
                System.out.println("Create Binder executed");
                mainMenu.changeBinderOption();
                view.changeBinderOption();
            }
            case "Manage Binders" -> {
                System.out.println("Manage Binders executed");
                mainMenu.changeBinderOption();
                view.changeBinderOption();
            }
            case "Create Deck" -> {
                System.out.println("Create Deck executed");
                mainMenu.changeDeckOption();
                view.changeDeckOption();
            }
            case "Manage Decks" -> {
                System.out.println("Manage Decks executed");
                mainMenu.changeDeckOption();
                view.changeDeckOption();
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

    public void goTo(JFrame currentFrame) {
        currentFrame.setVisible(false);
        this.view.setVisible(true);
    }
}
