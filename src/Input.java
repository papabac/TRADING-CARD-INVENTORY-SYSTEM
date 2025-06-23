import com.inventory.Card;
import java.util.Scanner;

public class Input {
    private Scanner sc;

    public Input() {
        this.sc = new Scanner(System.in);
    }

    public int inputOption(int numOptions) {
        int option;

        System.out.println("Enter option: ");
        do {
            try{
                option = Integer.parseInt(sc.nextLine());
                if(option < 0 || option > numOptions) {
                    System.out.println("Invalid Input. Please try again!");
                }
            }
            catch(Exception e) {
                System.out.println("Invalid Input. Please try again!");
                option = -1;
            }

        } while(option < 0 || option > numOptions);

        return option;
    }


    /*
    public Card inputCard() {
        Card card;
        int rarityInt, variantInt;
        double value;

        String name = this.inputName();
        System.out.println("Card Rarity: ");
        System.out.println("  [1] Common");
        System.out.println("  [2] Uncommon");
        System.out.println("  [3] Rare");
        System.out.println("  [4] Legendary");
        rarityInt = this.inputOption(4);
        if(rarityInt > 2) {
            System.out.println("Card Variant: ");
            System.out.println("  [1] Normal");
            System.out.println("  [2] Extended-art");
            System.out.println("  [3] Full-art");
            System.out.println("  [4] Alt-art");
            variantInt = this.inputOption(4);
        }
        else variantInt = 1;
        System.out.println("Input Card Value: ");

        do {
            try{
                value = Double.parseDouble(sc.nextLine());
                if(value < 0)
                    System.out.println("Invalid Input. Please try again!");
            }
            catch(Exception e) {
                System.out.println("Invalid Input. Please try again!");
                value = -1;
            }
        } while(value < 0);

        card = new Card(name, rarityInt, variantInt, value);

        return card;
    }
    */

    public String inputName() {
        System.out.println("Input name: ");
        return sc.nextLine();
    }

    public void closeScanner() {
        this.sc.close();
    }
}
