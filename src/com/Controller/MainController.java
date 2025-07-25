package com.Controller;
import com.View.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainController implements ActionListener {
    private MainMenuPage view;
    private MainMenu mainMenu;

    public MainController(MainMenuPage view, MainMenu menu){
        this.view = view;
        this.mainMenu = menu;

        view.setActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "Add Card" -> {
                System.out.println("Add Card executed");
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
}
