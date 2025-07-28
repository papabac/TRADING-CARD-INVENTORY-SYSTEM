package com.View.Collection;

import com.Model.Card;
import com.View.AbstractPage;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ViewCardDetails extends AbstractPage {
    private JPanel viewCardPanel;
    private ArrayList <JLabel> detailLabels;
    private Card card;

    public ViewCardDetails(){

        this.init();
        this.card= card;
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

    public void displayCard(Card card){
        this.detailLabels = new ArrayList<>();

        detailLabels.add(new JLabel("Name: " + card.getName()));
        detailLabels.add(new JLabel("Rarity: " + card.getRarity().getStringRep()));
        detailLabels.add(new JLabel("Variant: " + card.getVariant().getStringRep()));
        detailLabels.add(new JLabel("Original Price: " + card.getOrigValue()));
        detailLabels.add(new JLabel("Real Price: " + card.getIncValue()));
        detailLabels.add(new JLabel("Count: " + card.getCount()));

        for(JLabel label: detailLabels){
            label.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
            viewCardPanel.add(Box.createVerticalStrut(20));
            viewCardPanel.add(label);
        }
    }
}
