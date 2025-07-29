package com.View.Binder;

import com.View.Collection.AddCardsPage;

/**
 * Page for adding an incoming card. This class
 * extends AddCardsPage
 * @author Adrian Bacolod
 */

public class EnterIncomingCardPage extends AddCardsPage {
    /**
     * Creates the page and changes the page
     * title to "enter incoming card details"
     */
    public EnterIncomingCardPage(){
        super();
        this.pageTitle.setText("Enter Incoming Card Details");
    }
}
