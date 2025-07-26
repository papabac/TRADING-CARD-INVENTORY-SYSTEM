package com.View;

import javax.swing.*;

public class ManageCardsPage extends AbstractPage {
    private JLabel pageTitle;

    public ManageCardsPage(){
        this.init();
    }

    public void init(){
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setPageTitle("Manage Cards");
    }
}
