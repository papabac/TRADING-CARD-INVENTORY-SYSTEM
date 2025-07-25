package com.ControllerCLI;
import com.Model.*;
import com.ViewCLI.Display;

/**
 * Controls all binder related actions in the system
 * such as creating binders, deleting binders, adding cards
 * to binders, and removing cards from binders.
 * @author Adrian Bacolod
 * @author JR Santiago
 */
public class BinderControllerCLI {
    private int manageBindersOption;
    private Display display;

    /**
     * Creates a Binder Controller object
     * and initializes the option to -1 and creates
     * a new display object.
     */
    public BinderControllerCLI() {
        this.manageBindersOption = -1;
        this.display = new Display();
    }

    /**
     * Displays the manage binders menu and prompts the user to select an option.
     * @param cardCollection the card collection where cards may come from or transferred to
     * @param binderCollection the binder collection where changes may be made
     * @param input the input object which will take input from the user
     */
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
            //user may not manage binders anymore if there are no more binders
        } while (manageBindersOption != 0 && binderCollection.getNumBinders() > 0);
    }

    /**
     * Allows the user to view available binders in
     * the collection, to view their details, and make changes to it.
     * @param cardCollection the card collection where cards may come from or transferred to
     * @param binderCollection the binder collection where changes may be made
     * @param input the input object which will take input from the user
     */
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

    /**
     * Allows the user to create a new binder and add cards to it.
     * @param cardCollection the card collection where cards may come from
     * @param binderCollection the binder collection where binders will be added to
     * @param input the input object which will take input from the user
     */
    public void createBinder(CardCollection cardCollection, BinderCollection binderCollection, Input input) {
        boolean created = false;
        String binderName;

        System.out.println("+-------------------------------------+");
        System.out.println("|            Create Binder            |");
        System.out.println("+-------------------------------------+");
        do {
            System.out.println("Enter [name] of new binder.");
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
            // to allow user to enter a different name if the entered name is already taken
        } while(!created && !binderName.equals("0"));
    }

    /**
     * Allows the user to delete a binder which transfers
     * all of its cards back to the collection.
     * @param cardCollection the card collection where cards will be transferred back to
     * @param binderCollection the binder collection where binders may be deleted
     * @param input the input object which will take input from the user
     */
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
        if(binderNumber > 0) { // only deletes if user doesn't cancel
            System.out.println("Binder \"" + binderCollection.getBinders().get(binderNumber - 1).getName() + "\" deleted");
            System.out.println("Cards transferred back to your collection.");
            binderCollection.deleteBinder(binderNumber - 1, cardCollection);
        }
    }

    /**
     * Allows user to make changes to a selected binder or trade a card.
     * @param cardCollection the card collection where cards may come from or transferred to
     * @param binder the binder where changes may be made
     * @param input the input object which will take input from the user
     */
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
            if (choice.equals("1")) { // add card to binder
                this.addCardsToBinder(cardCollection, binder, input);
            } else if (choice.equals("2")) { // remove card from binder
                this.removeCardsFromBinder(cardCollection, binder, input);
            } else if (choice.equals("3")) { // trade card
                this.tradeCard(cardCollection, binder, input);
            } else if (cardIndex != -1) { // view card details
                System.out.println("+-------------------------------------+");
                display.displayCard(binder.getCards()[cardIndex]);
                input.proceed();
            } else if (!choice.equals("0")) { // invalid input
                System.out.println(".......................................");
                System.out.println("Invalid input. Please try again!");
            }
        } while(!choice.equals("0"));
    }

    /**
     * Allows user to add cards to a selected binder.
     * @param cardCollection the card collection where cards will come from
     * @param binder the binder where cards will be added to
     * @param input the input object which will take input from the user
     */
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
                if (!cardName.equals("0") && cardIndex != -1) { // add card to a binder if found
                    cardCollection.transferToBinder(cardIndex, binder);
                    System.out.println("\"" + cardName + "\" added to binder.");
                    System.out.println("New Binder Contents: "); // diplay new binder contents
                    display.displayBinder(binder);
                    input.proceed();
                } else if (!cardName.equals("0")) { // invalid input
                    System.out.println(" This card is not available");
                    input.proceed();
                }
            }
            else if (binder.getNumTotalCards() == 20){ // when binder is full
                System.out.println("This binder is already full.");
                input.proceed();
                cardName = "0";
            }
            else { // no cards available to be added
                System.out.println("No available cards in collection.");
                input.proceed();
                cardName = "0";
            }
            System.out.println(".......................................");
            // allow user to continuously add cards while there are still cards in the collection
        } while(cardCollection.hasAvailableCards() && !cardName.equals("0"));
    }

    /**
     * Allows a user to remove cards from a selected binder.
     * @param cardCollection the card collection where cards may be transferred back to
     * @param binder the binder where cards will be removed from
     * @param input the input object which will take input from the user
     */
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
                if (!cardName.equals("0") && cardIndex != -1) { // when card is found in the binder
                    binder.removeCard(cardIndex, cardCollection);
                    System.out.println("\"" + cardName + "\" removed from binder.");
                    input.proceed();
                    if(binder.getNumTotalCards() > 0) { // display contents if the binder still has cards in it
                        System.out.println("New Binder Contents:");
                        display.displayBinder(binder);
                        input.proceed();
                    }
                }
                else if (!cardName.equals("0")) { // when entered card name is not found in the binder
                    System.out.println("This card is not in this binder.");
                    input.proceed();
                }
            }
            else { // does not allow removal of cards if binder is empty
                System.out.println("This binder is empty.");
                input.proceed();
                cardName = "0";
            }
            System.out.println(".......................................");
            // allows user to continuously remove cards while binder is not empty
        } while(binder.getNumTotalCards() > 0 && !cardName.equals("0"));
    }

    /**
     * Allows a user to trade a card from a selected binder.
     * @param cardCollection the collection where the incoming card will be added
     * @param binder the binder where a card will be traded from
     * @param input the input object which will take input from the user
     */
    public void tradeCard(CardCollection cardCollection, Binder binder, Input input) {
        String cardName;
        String choice = "Y";
        Card incomingCard;
        int cardIndexBin;
        int cardIndexCol;

        System.out.println("+--------------Trade Card-------------+");
        display.displayBinder(binder);
        do { // input outgoing card name
            System.out.println("Enter [card name] to trade.");
            System.out.println("Enter [0] to go back.");
            cardName = input.inputName();
            cardIndexBin = binder.searchCard(cardName);
            System.out.println(".......................................");
            if (cardIndexBin == -1 && !cardName.equals("0")) {
                System.out.println("Invalid input. Please try again!");
            }
        } while(cardIndexBin == -1 && !cardName.equals("0"));
        if(!cardName.equals("0")){ // input incoming card details
            System.out.println("Input incoming card details: ");
            cardName = input.inputName();
            if(!cardName.equals("0")) { // check if card is already in the collection
                cardIndexCol = cardCollection.searchCard(cardName);
                if (cardIndexCol == -1) { // input remaining details if card is not found
                    incomingCard = input.inputCard(cardName);
                    if (incomingCard != null) {
                        // add a copy of the incoming card to the collection
                        cardCollection.addCard(new Card(incomingCard.getName(),
                                                        incomingCard.getRarity().getIntRep(),
                                                        incomingCard.getVariant().getIntRep(),
                                                        incomingCard.getOrigValue()));
                    }
                    else { // cancel trade if user cancels input of incoming card details
                        System.out.println(".......................................");
                        System.out.println("Trade canceled.");
                        input.proceed();
                    }
                }
                else {
                    // create a copy of incoming card if it is found in the collection
                    incomingCard = new Card(cardCollection.getCards().get(cardIndexCol).getName(),
                                            cardCollection.getCards().get(cardIndexCol).getRarity().getIntRep(),
                                            cardCollection.getCards().get(cardIndexCol).getVariant().getIntRep(),
                                            cardCollection.getCards().get(cardIndexCol).getOrigValue());
                    System.out.println(".......................................");
                    System.out.println("Warning: This card is already in the collection.");
                    System.out.println("Would you like to increase its count instead?");
                    System.out.println("Note: Entering [N] will cancel the trade.");
                    choice = input.inputYorN();
                    if (choice.equalsIgnoreCase("Y")) { // card count increments by 1
                        cardCollection.getCards().get(cardIndexCol).increaseCount(1);
                    }
                    else { // trade cancels
                        System.out.println("Trade canceled.");
                        input.proceed();
                    }
                }

                if (choice.equalsIgnoreCase("Y") && incomingCard != null) {
                    // makes trader object within binder
                    binder.makeTrade(incomingCard, binder.getCards()[cardIndexBin]);
                    if (binder.getTrader().compareValue()) {
                        // when the difference of the 2 cards' values is greater than $1
                        System.out.println(".......................................");
                        System.out.println("Warning: The difference of the values of the");
                        System.out.println("two cards is greater than $1.");
                        System.out.println("INCOMING CARD VALUE: " + binder.getTrader().getIncomingCard().getIncValue());
                        System.out.println("OUTGOING CARD VALUE: " + binder.getTrader().getOutgoingCard().getIncValue());
                        System.out.println("VALUE DIFFERENCE: $" + binder.getTrader().getValueDifference());
                        System.out.println("Would you still like to proceed with the trade?");
                        choice = input.inputYorN();
                        System.out.println(".......................................");
                        if (choice.equalsIgnoreCase("Y")) { // proceeds with trade
                            binder.getTrader().switchCards(cardCollection, binder);
                            System.out.println("Card successfully traded.");
                            display.displayTradeResults(binder.getTrader());
                        }
                        else { // canceled trade
                            cardCollection.removeCard(incomingCard.getName());
                            System.out.println("Trade canceled.");
                        }
                        input.proceed();
                    }
                    else { // successful trade if the value difference is less than $1
                        binder.getTrader().switchCards(cardCollection, binder);
                        System.out.println("Card successfully traded.");
                        display.displayTradeResults(binder.getTrader());
                        input.proceed();
                    }
                }
            }
            else { // cancel trade if user inputs 0 in incoming card name
                System.out.println("Trade canceled.");
                input.proceed();
            }
        }
    }
}