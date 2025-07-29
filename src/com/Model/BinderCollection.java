package com.Model;
import java.util.ArrayList;

/**
 * Represents a collection of binders where users can
 * transfer cards to.
 * @author JR Santiago
 */
public class BinderCollection {
    private ArrayList<Binder> binders;
    private int numBinders;

    /**
     * Creates a binder collection and initializes the
     * binder array list and the number of binders to 0.
     */
    public BinderCollection() {
        this.binders = new ArrayList<>();
        this.numBinders = 0;
    }

    /**
     * Searches for a binder given a name.
     * @param name name of binder to search
     * @return index of binder if found, or -1 if not found
     */
    public int searchBinder(String name) {
        for(int i = 0; i < numBinders; i++)
            if(this.binders.get(i).getName().equalsIgnoreCase(name)) {
                return i;
            }
        return -1;
    }

    /**
     * Creates a new binder given a name.
     * @param name the name of the new binder
     */
    public void createBinder(String name) {
        this.binders.add(new Binder(name));
        numBinders++;
    }

    /**
     * Adds a binder to the collection.
     * @param binder the binder to be added
     */
    public void addBinder(Binder binder){
        this.binders.add(binder);
        numBinders++;
        Sorter.sortBinders(this.binders);
    }

    /**
     * Removes a binder from the collection.
     * @param binder The binder to be removed
     */
    public void removeBinder(Binder binder){
        this.binders.remove(binder);
        this.numBinders--;
    }

    /**
     * Deletes an entire binder and transfers its cards back to the collection.
     * @param binderIndex the index of the binder to be deleted
     * @param collection the collection where the cards in the binder will be transferred
     */
    public void deleteBinder(int binderIndex, CardCollection collection) {
        int cardIndexCol;
        // remove binder
        Binder deletedBinder = this.binders.remove(binderIndex);

        for(int i = 0; i < deletedBinder.getNumTotalCards(); i++) {
            // increment the cards in the collection by 1
            cardIndexCol = collection.searchCard(deletedBinder.getCards()[i].getName());
            collection.getCards().get(cardIndexCol).increaseCount(1);
        }
        this.numBinders--;
    }

    /**
     * Gets the array list of binders.
     * @return Array list of binders
     */
    public ArrayList<Binder> getBinders() {
        return binders;
    }

    /**
     * Gets the number of binders in the collection.
     * @return the number of binders in the collection
     */
    public int getNumBinders() {
        return numBinders;
    }
}
