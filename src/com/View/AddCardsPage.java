package com.View;

import javax.swing.*;

public class AddCardsPage extends AbstractPage {
    public AddCardsPage(){
        this.init();
    }

    public void init(){
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setPageTitle("Add Cards");
    }
}