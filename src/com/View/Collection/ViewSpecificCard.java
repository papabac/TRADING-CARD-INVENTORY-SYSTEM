package com.View.Collection;

import com.Model.Card;
import com.View.AbstractPage;

import javax.swing.*;
import java.awt.*;

public class ViewSpecificCard extends AbstractPage {
    private JPanel viewCardPanel;
    private Card card;

    public ViewSpecificCard(/*Card card*/){

        this.init();
        displayCard(/*this.card*/);

    }

    public void init() {
        // Set layout for content panel
        this.contentPanel.setLayout(new BorderLayout());
        this.setPageTitle("View Card");

        // Create the panel that will hold cards
        viewCardPanel = new JPanel();
        viewCardPanel.setLayout(new BoxLayout(viewCardPanel, BoxLayout.Y_AXIS));
        viewCardPanel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        viewCardPanel.setAlignmentX(CENTER_ALIGNMENT);
        contentPanel.add(viewCardPanel);
    }

    public void displayCard(/*Card */){

        viewCardPanel.add(Box.createVerticalStrut(20));
        viewCardPanel.add(new JLabel("Name: ")); //name
        viewCardPanel.add(Box.createVerticalStrut(20));
        viewCardPanel.add(new JLabel("Rarity: ")); //name
        viewCardPanel.add(Box.createVerticalStrut(20));
        viewCardPanel.add(new JLabel("Variant: ")); //name
        viewCardPanel.add(Box.createVerticalStrut(20));
        viewCardPanel.add(new JLabel("Original Price: ")); //name
        viewCardPanel.add(Box.createVerticalStrut(20));
        viewCardPanel.add(new JLabel("Increased Price: "));//name
        viewCardPanel.add(Box.createVerticalStrut(20));
        viewCardPanel.add(new JLabel("Count: ")); //name
    }
}
