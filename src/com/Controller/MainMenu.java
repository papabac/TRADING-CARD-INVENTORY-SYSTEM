package com.Controller;

import java.util.ArrayList;

public class MainMenu {
    private ArrayList<String> options;
    private int numOptions;

    public MainMenu() {
        this.options = new ArrayList<String>();
        this.options.add("Add Card");
        this.options.add("Create Binder");
        this.options.add("Create Deck");
        this.numOptions = 3;
    }

    public void addManageCardsOption() {
        this.options.add(1,"Manage Cards");
        this.numOptions++;
    }

    public void changeBinderOption() {
        if(this.options.contains("Create Binder")) {
            this.options.remove("Create Binder");
            this.options.add(this.options.size() - 1, "Manage Binders");
        } else if (this.options.contains("Manage Binders")) {
            this.options.remove("Manage Binders");
            this.options.add(this.options.size() - 1, "Create Binder");
        }
    }

    public void changeDeckOption() {
        if(this.options.contains("Create Deck")) {
            this.options.removeLast();
            this.options.add("Manage Decks");
        } else if(this.options.contains("Manage Decks")) {
            this.options.removeLast();
            this.options.add("Create Deck");
        }
    }

    public ArrayList<String> getOptions() {
        return this.options;
    }

    public int getNumOptions() {
        return this.numOptions;
    }
}
