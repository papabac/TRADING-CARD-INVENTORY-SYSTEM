package com.View.Collection;

import com.Model.Card;
import com.View.AbstractPage;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ViewSpecificCard extends AbstractPage {
    private JPanel viewCardPanel;
    private ArrayList <JLabel> detailLabels;
    private Card card;

    public ViewSpecificCard(/*Card card*/){

        this.init();
        displayCard(/*this.card*/);
    }

    public void init() {
        // Set layout for content panel
        this.contentPanel.setLayout(new BorderLayout());
        this.setPageTitle("Card Details");

        // Create the panel that will hold cards
        viewCardPanel = new JPanel();
        viewCardPanel.setLayout(new BoxLayout(viewCardPanel, BoxLayout.Y_AXIS));
        viewCardPanel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        viewCardPanel.setAlignmentX(CENTER_ALIGNMENT);
        contentPanel.add(viewCardPanel);
    }

    public void displayCard(/*Card */){
        this.detailLabels = new ArrayList<>();

        detailLabels.add(new JLabel("Name: "));
        detailLabels.add(new JLabel("Rarity: "));
        detailLabels.add(new JLabel("Variant: "));
        detailLabels.add(new JLabel("Original Price: "));
        detailLabels.add(new JLabel("Real Price: "));
        detailLabels.add(new JLabel("Count: "));

        for(JLabel label: detailLabels){
            label.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
            viewCardPanel.add(Box.createVerticalStrut(20));
            viewCardPanel.add(label);
        }
    }
}
