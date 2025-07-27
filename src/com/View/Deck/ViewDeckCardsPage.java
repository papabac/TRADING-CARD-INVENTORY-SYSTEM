package com.View.Deck;

import com.Model.Card;
import com.Model.Deck;
import com.View.AbstractPage;
import com.View.RoundedButton;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ViewDeckCardsPage extends AbstractPage {
    private JScrollPane scrollPanel;
    private JPanel viewPanel;
    private JPanel infoPanel;
    protected JPanel btnOptionPanel;
    protected JButton btnOption;
    private Deck deck;
    private ArrayList<JLabel> cardNames;

    public ViewDeckCardsPage(/*ArrayList<Card> cards*/ String deckName){
        this.deck = deck;
        this.init(deckName, "Sellable", 0); //test values
        displayCards(/*this.cards*/);
    }

    public void init(String deckName, String deckType, double price) {
        // Set layout for content panel
        this.contentPanel.setLayout(new BorderLayout());
        this.setPageTitle(deckName + " Deck");

        // For Info
        infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBorder(BorderFactory.createEmptyBorder(5,30,5,30));

        // For Type
        JLabel typeLabel = new JLabel("Type: " + deckType);
        typeLabel.setFont(new Font("Verdana", Font.BOLD, 15));
        JPanel typePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        typePanel.add(typeLabel);
        infoPanel.add(typeLabel, BorderLayout.WEST);

        // For Price
        if(deckType.equalsIgnoreCase("Sellable")){
            JLabel priceLabel = new JLabel("Price: $" + price);
            priceLabel.setFont(new Font("Verdana", Font.BOLD, 15));
            JPanel pricePanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            pricePanel.add(priceLabel);
            infoPanel.add(pricePanel, BorderLayout.EAST);
        }

        contentPanel.add(infoPanel, BorderLayout.NORTH);

        // Create the panel that will hold cards
        viewPanel = new JPanel();
        viewPanel.setLayout(new BoxLayout(viewPanel, BoxLayout.Y_AXIS));
        viewPanel.setBorder(BorderFactory.createEmptyBorder(10,30,10,30));
        contentPanel.add(viewPanel);

        // Create scroll pane with viewPanel as its view
        scrollPanel = new JScrollPane(viewPanel);
        scrollPanel.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPanel.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        // Add scroll panel to content panel
        this.contentPanel.add(scrollPanel, BorderLayout.CENTER);

        // Add Card Button
        btnOption = new RoundedButton("Add Card", 10);
        btnOption.setFont(new Font("Arial", Font.BOLD, 15));

        btnOptionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnOptionPanel.add(btnOption);
        this.contentPanel.add(btnOptionPanel, BorderLayout.SOUTH);
    }

    public void displayCards(/*ArrayList<Card> cards*/){
        for(Component c: viewPanel.getComponents()){
            if(c instanceof JPanel || c instanceof Box.Filler){
                viewPanel.remove(c);
            }
        }

        viewPanel.add(Box.createVerticalStrut(20));
        /*cardNames = new ArrayList<JLabel>();

        for (int i = 0; i < cards.size(); i++){
            cardNames.add(new JLabel(cards.get(i).getName()));
        }

       for (int j = 0; j < cardNames.size(); j++){
           viewPanel.add(cardNames.get(j));
        } */

        for (int j = 0; j < 20; j++){
            JPanel labelPanel = new JPanel(new BorderLayout());
            labelPanel.setPreferredSize(new Dimension(300, 50));
            labelPanel.setBorder(BorderFactory.createEmptyBorder(5,10,5,10));

            JLabel name = new JLabel("PIKACHU");
            name.setFont(new Font("Comic Sans MS", Font.BOLD, 20));

            labelPanel.add(name, BorderLayout.WEST);

            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton btnView = new RoundedButton("View", 10);
            JButton btnRemove = new RoundedButton("Remove", 10);

            buttonPanel.add(btnView);
            buttonPanel.add(btnRemove);
            buttonPanel.setBackground(Color.decode("#d1d1d1"));
            labelPanel.add(buttonPanel, BorderLayout.EAST);

            labelPanel.setBackground(Color.decode("#d1d1d1"));
            viewPanel.add(labelPanel);
            viewPanel.add(Box.createVerticalStrut(15));
        }
    }
}
