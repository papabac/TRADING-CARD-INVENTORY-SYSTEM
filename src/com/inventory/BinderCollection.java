package com.inventory;
import java.util.ArrayList;

public class BinderCollection {
    private ArrayList<Binder> binders;
    private int numBinders;

    public BinderCollection() {
        this.binders = new ArrayList<>();
        this.numBinders = 0;
    }

    public int searchBinder(String name) {
        String lowercaseName = name.toLowerCase();

        for(int i = 0; i < numBinders; i++)
            if(this.binders.get(i).getName().toLowerCase().equals(lowercaseName)) {
                return i;
            }
        return -1;
    }

    public void createBinder(String name) {
        this.binders.add(new Binder(name));
        numBinders++;
    }

    //public void deleteBinder(String name, CardCollection collection) {

    //}

    public ArrayList<Binder> getBinders() {
        return binders;
    }

    public int getNumBinders() {
        return numBinders;
    }
}
