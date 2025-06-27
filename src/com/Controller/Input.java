package com.Controller;

import com.Model.*;
import java.util.Scanner;

public class Input {
    private Scanner sc;

    public Input() {
        this.sc = new Scanner(System.in);
    }

    public int inputOption(int numOptions) {
        int option;

        do {
            System.out.print("Input choice: ");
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

    public void proceed() {
        System.out.print("Press [Enter] to proceed: ");
        sc.nextLine();
    }

    public Card inputCard(String name) {
        Card card = null;
        int rarityInt = 0, variantInt = 0;
        double value = 0;

        System.out.println("Card Rarity: ");
        System.out.println("  [1] Common");
        System.out.println("  [2] Uncommon");
        System.out.println("  [3] Rare");
        System.out.println("  [4] Legendary");
        rarityInt = this.inputOption(4);
        if(rarityInt > 0) {
            if(rarityInt > 2) {
                System.out.println("Card Variant: ");
                System.out.println("  [1] Normal");
                System.out.println("  [2] Extended-art");
                System.out.println("  [3] Full-art");
                System.out.println("  [4] Alt-art");
                variantInt = this.inputOption(4);
            }
            else{
                variantInt = 1;
            }
        }
        if (rarityInt > 0 && variantInt > 0) {
            System.out.print("Input Card Value: ");
            value = this.inputDouble();
        }

        if(rarityInt > 0 && variantInt > 0 && value > 0) {
            card = new Card(name, rarityInt, variantInt, value);
        }
        return card;
    }

    public String inputName() {
        System.out.print("Input name: ");
        return sc.nextLine();
    }

    public int inputCount() {
        int count;

        do {
            System.out.print("Enter count: ");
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

    public String inputString() {
        return sc.nextLine();
    }

    public Double inputDouble() {
        double value;
        do {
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

    public void closeScanner() {
        this.sc.close();
    }
}
