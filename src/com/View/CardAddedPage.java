package com.View;

import javax.swing.*;

public class CardAddedPage extends AbstractPage{

    JPanel buttonPanel;

    public CardAddedPage(){
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setAlignmentX(CENTER_ALIGNMENT);
        this.contentPanel.add(buttonPanel);
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setPageTitle("Card Added!");
        RoundedButton doneButton = new RoundedButton("Proceed!", 5);
        this.buttonPanel.add(doneButton);
    }
}
