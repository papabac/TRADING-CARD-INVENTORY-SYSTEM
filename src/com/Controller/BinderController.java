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
        int binderNumber;
        do {
            System.out.println("+-------------------------------------+");
            System.out.println("|             Your Binders            |");
            System.out.println("+-------------------------------------+");
            System.out.println("            List of Binders");
            display.displayBinderNames(binderCollection);
            System.out.println("Which binder would you like to view?");
            System.out.println("Enter [0] to go back.");
            binderNumber = input.inputOption(binderCollection.getNumBinders());
            if(binderNumber > 0) {
                this.binderOptions(cardCollection, binderCollection.getBinders().get(binderNumber - 1), input);
            }
        } while(binderNumber != 0);
    }

    public void binderOptions(CardCollection cardCollection, Binder binder, Input input) {
        int cardIndex;
        String choice;
        String cardName;

        do {
            System.out.println(" " + binder.getName() + " Binder Contents");
            display.displayBinder(binder);
            System.out.println("+-------------------------------------+");
            System.out.println("                Options");
            System.out.println(" [1] Add Card to Binder");
            System.out.println(" [2] Remove Card from Binder");
            System.out.println(" [3] Trade Card");
            System.out.println(" [Card Name] View Card Details");
            System.out.println(" [0] Back");
            System.out.println("+-------------------------------------+");
            System.out.print(" Enter choice: ");
            choice = input.inputString();
            cardIndex = binder.searchCard(choice);
            if (choice.equals("1")) {
                if(cardCollection.hasAvailableCards()) {
                    this.addCardsToBinder(cardCollection, binder, input);
                }
                else {
                    System.out.println("No available cards in collection");
                }
            } else if (choice.equals("2")) {
                System.out.println("+-------------------------------------+");

            } else if (choice.equals("3")) {
                System.out.println("+-------------------------------------+");

            } else if (cardIndex != -1) {
                System.out.println("+-------------------------------------+");
                display.displayCard(binder.getCards()[cardIndex]);
                input.proceed();
            } else if (!choice.equals("0")){
                System.out.println("Invalid input. Please try again!");
            }
        } while(!choice.equals("0"));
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
                if(cardCollection.hasAvailableCards()){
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
        String cardName;
        int cardIndex;

        do {
            System.out.println("+-------------------------------------+");
            System.out.println("|          Add Cards to Binder        |");
            System.out.println("+-------------------------------------+");
            display.displayAvailableCards(cardCollection);
            System.out.println("Which card would you like to add?");
            System.out.println("Enter [0] to go back.");
            cardName = input.inputName();
            cardIndex = cardCollection.searchCard(cardName);
            if (!cardName.equals("0") && cardIndex != -1) {
                cardCollection.transferToBinder(cardIndex, binder);
                System.out.println(" \"" + cardName + "\" added to binder.");
                input.proceed();
            } else if (!cardName.equals("0")) {
                System.out.println(" This card is not available");
                input.proceed();
            }
        } while(cardCollection.hasAvailableCards() && !cardName.equals("0"));
    }
}
