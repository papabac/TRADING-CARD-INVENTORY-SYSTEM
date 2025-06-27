package com.Controller;
import java.util.ArrayList;

/**
 * The main menu that contains the options of the system
 * which changes based on what is available (i.e. cards,
 * binders, decks)
 * @author JR Santiago
 */
public class MainMenu {
    private ArrayList<String> options;
    private int numOptions;

    /**
     * Creates a main menu object and initializes the options
     * to what is initially available when the system is run.
     */
    public MainMenu() {
        this.options = new ArrayList<>();
        this.options.add("Add Card");
        this.options.add("Create Binder");
        this.options.add("Create Deck");
        this.numOptions = 3;
    }

    /**
     * Adds a "Manage Cards" option to index 1 in the array list.
     */
    public void addManageCardsOption() {
        this.options.add(1,"Manage Cards");
        this.numOptions++;
    }

    /**
     * Changes the "Create Binder" option to "Manage Binders"
     * and vice versa.
     */
    public void changeBinderOption() {
        if(this.options.contains("Create Binder")) {
            this.options.remove("Create Binder");
            this.options.add(this.options.size() - 1, "Manage Binders");
        } else if (this.options.contains("Manage Binders")) {
            this.options.remove("Manage Binders");
            this.options.add(this.options.size() - 1, "Create Binder");
        }
    }

    /**
     * Changes the "Create Deck" option to "Manage Decks"
     * and vice versa.
     */
    public void changeDeckOption() {
        if(this.options.contains("Create Deck")) {
            this.options.removeLast();
            this.options.add("Manage Decks");
        } else if(this.options.contains("Manage Decks")) {
            this.options.removeLast();
            this.options.add("Create Deck");
        }
    }

    /**
     * Gets the array list of options.
     * @return the array list of options
     */
    public ArrayList<String> getOptions() {
        return this.options;
    }

    /**
     * Gets the number of options.
     * @return the number of options
     */
    public int getNumOptions() {
        return this.numOptions;
    }
}
