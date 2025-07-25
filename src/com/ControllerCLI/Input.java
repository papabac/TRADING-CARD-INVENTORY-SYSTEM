package com.ControllerCLI;
import com.Model.*;
import java.util.Scanner;

/**
 * The input class where all user input and
 * input validation takes place.
 * @author Adrian Bacolod
 * @author JR Santiago
 */
public class Input {
    private Scanner sc;

    /**
     * Creates an input object and instantiates a scanner object.
     */
    public Input() {
        this.sc = new Scanner(System.in);
    }

    /**
     * Receives user-input for an option and validates input.
     * @param numOptions the number of options
     * @return the input of the user
     */
    public int inputOption(int numOptions) {
        int option;

        do {
            System.out.print("Input choice: ");
            // validate input
            try{
                option = Integer.parseInt(sc.nextLine());
                if(option < 0 || option > numOptions) {
                    System.out.println("Invalid input. Please try again!");
                }
            }
            catch(Exception e) {
                System.out.println("Invalid input. Please try again!");
                option = -1;
            }

        } while(option < 0 || option > numOptions);

        return option;
    }

    /**
     * Prompts the user to input either Y or N for Yes or No questions.
     * @return the choice of the user
     */
    public String inputYorN() {
        String choice;
        do {
            System.out.print("[Y]es or [N]o: ");
            choice = sc.nextLine();
            if(!choice.equalsIgnoreCase("Y") && !choice.equalsIgnoreCase("N"))
                System.out.println("Invalid input. Please try again!");
        } while(!choice.equalsIgnoreCase("Y") && !choice.equalsIgnoreCase("N"));

        return choice;
    }

    /**
     * Prompts the user to press enter to proceed to allow the user
     * to view what was printed prior before the system proceeds.
     */
    public void proceed() {
        System.out.print("Press [Enter] to proceed: ");
        sc.nextLine();
    }

    /**
     * Receives user input for card information.
     * @param name the name of the new card assuming it wasn't found in the collection
     * @return the card object or null if the user cancels input
     */
    public Card inputCard(String name) {
        Card card = null;
        int rarityInt, variantInt = 0;
        double value = 0;

        System.out.println("Card Rarity: ");
        System.out.println("  [1] Common");
        System.out.println("  [2] Uncommon");
        System.out.println("  [3] Rare");
        System.out.println("  [4] Legendary");
        rarityInt = this.inputOption(4);
        // check if user inputted "0"
        if(rarityInt > 0) {
            if(rarityInt > 2) {
                System.out.println("Card Variant: ");
                System.out.println("  [1] Normal");
                System.out.println("  [2] Extended-art");
                System.out.println("  [3] Full-art");
                System.out.println("  [4] Alt-art");
                variantInt = this.inputOption(4);
            }
            else {
                variantInt = 1;
            }
        }
        // check if user inputted "0"
        if (rarityInt > 0 && variantInt > 0) {
            System.out.print("Input Card Value: ");
            value = this.inputDouble();
        }
        // check if user inputted "0"
        if(rarityInt > 0 && variantInt > 0 && value > 0) {
            card = new Card(name, rarityInt, variantInt, value);
        }
        return card;
    }

    /**
     * Prompts the user to input a name.
     * @return the string that the user inputted
     */
    public String inputName() {
        System.out.print("Input name: ");
        return sc.nextLine();
    }

    /**
     * Asks for a count from the user.
     * @return the count that the user inputted
     */
    public int inputCount() {
        int count;

        do {
            System.out.print("Enter count: ");
            // validate input
            try{
                count = Integer.parseInt(sc.nextLine());
                if(count < 0) {
                    System.out.println("Invalid input. Please try again!");
                }
            }
            catch(Exception e) {
                System.out.println("Invalid input. Please try again!");
                count = -1;
            }
        } while(count < 0);

        return count;
    }

    /**
     * Prompts the user to input a string.
     * @return the string the user inputted
     */
    public String inputString() {
        return sc.nextLine();
    }

    /**
     * Prompts the user to input a double value.
     * @return the number the user inputted
     */
    public Double inputDouble() {
        double value;
        do {
            // validate input
            try{
                value = Double.parseDouble(sc.nextLine());
                if(value < 0)
                    System.out.println("Invalid input. Please try again!");
            }
            catch(Exception e) {
                System.out.println("Invalid input. Please try again!");
                value = -1;
            }
        } while(value < 0);

        return value;
    }

    /**
     * Closes the scanner object.
     */
    public void closeScanner() {
        this.sc.close();
    }
}
