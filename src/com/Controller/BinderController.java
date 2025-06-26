package com.Controller;

import com.Model.*;
import com.View.Display;

public class BinderController {
    private int manageBindersOption;
    private Display display;

    public BinderController() {
        this.manageBindersOption = -1;
        this.display = new Display();
    }

    public void manageBinders(CardCollection cardCollection, BinderCollection binderCollection, Input input) {
        do {
            display.displayManageBindersMenu();
            manageBindersOption = input.inputOption(3);
            switch (manageBindersOption){
                case 1: //view binder
                    this.viewBinder(cardCollection, binderCollection, input);
                    break;
                case 2: // create binder
                    this.createBinder(cardCollection, binderCollection, input);
                    break;
                case 3: // delete binder

                    break;
            }

        } while (manageBindersOption != 0);
    }

    public void viewBinder(CardCollection cardCollection, BinderCollection binderCollection, Input input) {
        int binderIndex;
        int binderOption;
        do {
            System.out.println("+-------------------------------------+");
            System.out.println("|             View Binders            |");
            System.out.println("+-------------------------------------+");
            System.out.println("            List of Binders");
            display.displayBinderNames(binderCollection);
            System.out.println("Which binder would you like to view?");
            System.out.println("Enter [0] to go back.");
            binderIndex = input.inputOption(binderCollection.getNumBinders());
            if(binderIndex > 0) {
                display.displayBinder(binderCollection.getBinders().get(binderIndex));

            }
        } while(binderIndex != 0);
    }

    public void createBinder(CardCollection cardCollection, BinderCollection binderCollection, Input input) {
        System.out.println("+-------------------------------------+");
        System.out.println("|            Create Binder            |");
        System.out.println("+-------------------------------------+");
        boolean created = false;
        String binderName;
        do {
            System.out.println("Enter [0] to go back");
            binderName = input.inputName();
            if (binderCollection.searchBinder(binderName) == -1 && !binderName.equals("0")) {
                binderCollection.createBinder(binderName);
                if(cardCollection.getNumTotalCards() > 0){
                    addCardsToBinder(cardCollection, binderCollection.getBinders().getLast(), input);
                }
                created = true;
            }
            else if (!binderName.equals("0")) {
                System.out.println("Error: You already have a binder with this name.");
                System.out.println("Please enter a different name");
            }
        } while(!created && !binderName.equals("0"));
    }

    public void addCardsToBinder(CardCollection cardCollection, Binder binder, Input input) {
        System.out.println("+-------------------------------------+");
        System.out.println("|          Add Cards to Binder        |");
        System.out.println("+-------------------------------------+");
        display.displayAvailableCards(cardCollection);
    }
}
