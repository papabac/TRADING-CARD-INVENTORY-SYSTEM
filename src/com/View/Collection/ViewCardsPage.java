package com.View.Collection;
import com.Model.*;
import com.View.AbstractPage;
import com.View.RoundedButton;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ViewCardsPage extends AbstractPage {
    private JScrollPane scrollPanel;
    private JPanel viewCardPanel;
    private ArrayList<Card> cards;
    private ArrayList<JLabel> cardNames;

    public ViewCardsPage(/*ArrayList<Card> cards*/){
        this.cards = cards;
        this.init();
        displayCards(/*this.cards*/);
    }

    public void init() {
        // Set layout for content panel
        this.contentPanel.setLayout(new BorderLayout());
        this.setPageTitle("View Card");

        // Create the panel that will hold cards
        viewCardPanel = new JPanel();
        viewCardPanel.setLayout(new BoxLayout(viewCardPanel, BoxLayout.Y_AXIS));
        viewCardPanel.setBorder(BorderFactory.createEmptyBorder(10,30,10,30));
        contentPanel.add(viewCardPanel);

        // Create scroll pane with viewCardPanel as its view
        scrollPanel = new JScrollPane(viewCardPanel);
        scrollPanel.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPanel.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        // Add scroll panel to content panel
        this.contentPanel.add(scrollPanel, BorderLayout.CENTER);
    }

    public void displayCards(/*ArrayList<Card> cards*/){
        viewCardPanel.add(Box.createVerticalStrut(20));
        /*cardNames = new ArrayList<JLabel>();

        for (int i = 0; i < cards.size(); i++){
            cardNames.add(new JLabel(cards.get(i).getName()));
        }

       for (int j = 0; j < cardNames.size(); j++){
           viewCardPanel.add(cardNames.get(j));
        } */

        for (int j = 0; j < 20; j++){
            JPanel labelPanel = new JPanel(new BorderLayout());
            labelPanel.setPreferredSize(new Dimension(300, 50));
            labelPanel.setBorder(BorderFactory.createEmptyBorder(5,10,5,10));

            JLabel name = new JLabel("PIKACHU");
            name.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
            labelPanel.add(name, BorderLayout.WEST);
            labelPanel.add(new RoundedButton("View", 10), BorderLayout.EAST);
            labelPanel.setBackground(Color.decode("#d1d1d1"));

            viewCardPanel.add(labelPanel);
            viewCardPanel.add(Box.createVerticalStrut(15));
        }
    }
}
