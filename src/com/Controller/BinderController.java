package com.Controller;
import com.Model.*;
import com.View.Display;

/**
 * Controls all binder related actions in the system
 * such as creating binders, deleting binders, adding cards
 * to binders, and removing cards from binders.
 * @author Adrian Bacolod
 * @author JR Santiago
 */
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
                    this.deleteBinder(cardCollection, binderCollection, input);
                    break;
            }
        } while (manageBindersOption != 0 && binderCollection.getNumBinders() > 0);
    }

    public void viewBinder(CardCollection cardCollection, BinderCollection binderCollection, Input input) {
        int binderNumber;
        do {
            System.out.println("+-------------------------------------+");
            System.out.println("|             Your Binders            |");
            System.out.println("+-------------------------------------+");
            System.out.println("            List of Binders");
            display.displayBinderNames(binderCollection);
            System.out.println(".......................................");
            System.out.println("Enter Binder [#] to view contents.");
            System.out.println("Enter [0] to go back.");
            binderNumber = input.inputOption(binderCollection.getNumBinders());
            if(binderNumber > 0) {
                this.binderOptions(cardCollection, binderCollection.getBinders().get(binderNumber - 1), input);
            }
        } while(binderNumber != 0);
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
                    this.addCardsToBinder(cardCollection, binderCollection.getBinders().getLast(), input);
                }
                created = true;
                Sorter.sortBinders(binderCollection.getBinders());
            }
            else if (!binderName.equals("0")) {
                System.out.println(".......................................");
                System.out.println("Error: You already have a binder with this name.");
                System.out.println("Please enter a different name");
                System.out.println(".......................................");
            }
        } while(!created && !binderName.equals("0"));
    }

    public void deleteBinder(CardCollection cardCollection, BinderCollection binderCollection, Input input) {
        int binderNumber;

        System.out.println("+-------------Delete Binder-----------+");
        System.out.println("             List of Binders");
        display.displayBinderNames(binderCollection);
        System.out.println(".......................................");
        System.out.println("Enter Binder [#] to delete.");
        System.out.println("Enter [0] to go back.");
        binderNumber = input.inputOption(binderCollection.getNumBinders());
        System.out.println(".......................................");
        if(binderNumber > 0) {
            System.out.println("Binder " + binderNumber + " deleted");
            System.out.println("Cards transferred back to your collection.");
            binderCollection.deleteBinder(binderNumber - 1, cardCollection);
        }
    }

    public void binderOptions(CardCollection cardCollection, Binder binder, Input input) {
        int cardIndex;
        String choice;

        do {
            System.out.println("\"" + binder.getName() + "\" Binder Contents");
            display.displayBinder(binder);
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
                this.addCardsToBinder(cardCollection, binder, input);
            } else if (choice.equals("2")) {
                this.removeCardsFromBinder(cardCollection, binder, input);
            } else if (choice.equals("3")) {
                this.tradeCard(cardCollection, binder, input);
            } else if (cardIndex != -1) {
                System.out.println("+-------------------------------------+");
                display.displayCard(binder.getCards()[cardIndex]);
                input.proceed();
            } else if (!choice.equals("0")) {
                System.out.println(".......................................");
                System.out.println("Invalid input. Please try again!");
            }
        } while(!choice.equals("0"));
    }

    public void addCardsToBinder(CardCollection cardCollection, Binder binder, Input input) {
        String cardName;
        int cardIndex;

        do {
            System.out.println("+----------Add Cards to Binder--------+");
            if (cardCollection.hasAvailableCards() && binder.getNumTotalCards() < 20){
                display.displayAvailableCards(cardCollection);
                System.out.println("Enter [card name] to add to binder.");
                System.out.println("Enter [0] to go back.");
                cardName = input.inputName();
                cardIndex = cardCollection.searchCard(cardName);
                System.out.println(".......................................");
                if (!cardName.equals("0") && cardIndex != -1) {
                    cardCollection.transferToBinder(cardIndex, binder);
                    System.out.println("\"" + cardName + "\" added to binder.");
                    System.out.println("New Binder Contents: ");
                    display.displayBinder(binder);
                    input.proceed();
                } else if (!cardName.equals("0")) {
                    System.out.println(" This card is not available");
                    input.proceed();
                }
            }
            else if (binder.getNumTotalCards() == 20){
                System.out.println("This binder is already full.");
                input.proceed();
                cardName = "0";
            }
            else {
                System.out.println("No available cards in collection.");
                input.proceed();
                cardName = "0";
            }
            System.out.println(".......................................");
        } while(cardCollection.hasAvailableCards() && !cardName.equals("0"));
    }

    public void removeCardsFromBinder(CardCollection cardCollection, Binder binder, Input input) {
        String cardName;
        int cardIndex;

        do {
            System.out.println("+-------Remove Cards from Binder------+");
            if (binder.getNumTotalCards() > 0){
                display.displayBinder(binder);
                System.out.println("Enter [card name] to remove.");
                System.out.println("Enter [0] to go back.");
                cardName = input.inputName();
                cardIndex = binder.searchCard(cardName);
                System.out.println(".......................................");
                if (!cardName.equals("0") && cardIndex != -1) {
                    binder.removeCard(cardIndex, cardCollection);
                    System.out.println("\"" + cardName + "\" removed from binder.");
                    input.proceed();
                    if(binder.getNumTotalCards() > 0) {
                        System.out.println("New Binder Contents:");
                        display.displayBinder(binder);
                        input.proceed();
                    }
                }
                else if (!cardName.equals("0")) {
                    System.out.println("This card is not in this binder.");
                    input.proceed();
                }
            }
            else {
                System.out.println("This binder is empty.");
                input.proceed();
                cardName = "0";
            }
            System.out.println(".......................................");
        } while(binder.getNumTotalCards() > 0 && !cardName.equals("0"));
    }

    public void tradeCard(CardCollection cardCollection, Binder binder, Input input) {
        String cardName;
        String choice = "Y";
        Card incomingCard;
        int cardIndexBin;
        int cardIndexCol;

        System.out.println("+--------------Trade Card-------------+");
        display.displayBinder(binder);
        do {
            System.out.println("Enter [card name] to trade.");
            System.out.println("Enter [0] to go back.");
            cardName = input.inputName();
            cardIndexBin = binder.searchCard(cardName);
            System.out.println(".......................................");
            if (cardIndexBin == -1 && !cardName.equals("0")) {
                System.out.println("Invalid input. Please try again!");
            }
        } while(cardIndexBin == -1 && !cardName.equals("0"));
        if(!cardName.equals("0")){
            System.out.println("Input incoming card details: ");
            cardName = input.inputName();
            if(!cardName.equals("0")) {
                cardIndexCol = cardCollection.searchCard(cardName);
                if (cardIndexCol == -1) {
                    incomingCard = input.inputCard(cardName);
                    if (incomingCard != null) {
                        cardCollection.addCard(incomingCard);
                    }
                    else {
                        System.out.println(".......................................");
                        System.out.println("Trade canceled.");
                        input.proceed();
                    }
                }
                else {
                    incomingCard = new Card(cardCollection.getCards().get(cardIndexCol).getName(),
                                            cardCollection.getCards().get(cardIndexCol).getRarity().getIntRep(),
                                            cardCollection.getCards().get(cardIndexCol).getVariant().getIntRep(),
                                            cardCollection.getCards().get(cardIndexCol).getOrigValue());
                    System.out.println(".......................................");
                    System.out.println("Warning: This card is already in the collection.");
                    System.out.println("Would you like to increase its count instead?");
                    System.out.println("Note: Entering [N] will cancel the trade.");
                    choice = input.inputYorN();
                    if (choice.equalsIgnoreCase("Y")) {
                        cardCollection.getCards().get(cardIndexCol).increaseCount(1);
                    }
                    else {
                        System.out.println("Trade canceled.");
                        input.proceed();
                    }
                }

                if (choice.equalsIgnoreCase("Y") && incomingCard != null) {
                    binder.makeTrade(incomingCard, binder.getCards()[cardIndexBin]);
                    if (binder.getTrader().compareValue()) {
                        System.out.println(".......................................");
                        System.out.println("Warning: The difference of the values of the");
                        System.out.println("two cards is greater than $1.");
                        System.out.println("INCOMING CARD VALUE: " + binder.getTrader().getIncomingCard().getIncValue());
                        System.out.println("OUTGOING CARD VALUE: " + binder.getTrader().getOutgoingCard().getIncValue());
                        System.out.println("VALUE DIFFERENCE: $" + binder.getTrader().getValueDifference());
                        System.out.println("Would you still like to proceed with the trade?");
                        choice = input.inputYorN();
                        System.out.println(".......................................");
                        if (choice.equalsIgnoreCase("Y")) {
                            binder.getTrader().switchCards(cardCollection, binder);
                            System.out.println("Card successfully traded.");
                            display.displayTradeResults(binder.getTrader());
                        } else {
                            cardCollection.removeCard(incomingCard.getName());
                            System.out.println("Trade canceled.");
                        }
                        input.proceed();
                    } else {
                        binder.getTrader().switchCards(cardCollection, binder);
                        System.out.println("Card successfully traded.");
                        display.displayTradeResults(binder.getTrader());
                        input.proceed();
                    }
                }
            }
            else {
                System.out.println("Trade canceled.");
                input.proceed();
            }
        }
    }
}