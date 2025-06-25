import com.inventory.*;

public class Main {


    public static void main(String[] args) {
        Input input = new Input();
        CardCollection cardCollection = new CardCollection();
        BinderCollection binderCollection = new BinderCollection();
        DeckCollection deckCollection = new DeckCollection();
        Binder binder = new Binder("LOL");
        binderCollection.createBinder("LOL");

        Card incoming = new Card("pikachu", 3, 4, 200.00 );
        Card outgoing = new Card("charizard", 2, 1, 2500.00 );
        Display display = new Display();

        //situations
        cardCollection.addCard(incoming);
        cardCollection.addCard(outgoing);
        cardCollection.getCards().get(1).decreaseCount(1);

        binderCollection.getBinders().get(0).addCard(outgoing);

        System.out.println("Before Switch:\n");
        display.displayCollection(cardCollection);
        display.displayCard(incoming);
        display.displayCard(outgoing);

        display.displayBinder(binderCollection.getBinders().get(0));

        binderCollection.getBinders().get(0).makeTrade(incoming, outgoing);

        binderCollection.getBinders().get(0).getTrader().switchCards(cardCollection, binderCollection.getBinders().get(0));

        System.out.println("After Switch:\n");
        display.displayCollection(cardCollection);
        display.displayBinder(binderCollection.getBinders().get(0));
        display.displayCard(incoming);
        display.displayCard(outgoing);

        System.out.println();




        input.closeScanner();
    }
}
