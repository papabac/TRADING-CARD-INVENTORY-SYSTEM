package com.View.Deck;

import com.Model.*;
import com.View.AbstractPage;
import com.View.RoundedButton;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ViewDeckCardsPage extends AbstractPage {
    private JScrollPane scrollPanel;
    protected JPanel viewPanel;
    private JPanel infoPanel;
    private JPanel labelPanel;
    protected JPanel btnOptionPanel;
    protected JButton btnOption;
    private JLabel priceLabel;
    private ArrayList<JLabel> cardNames;
    private ActionListener viewActionListener;
    private ActionListener removeActionListener;

    public ViewDeckCardsPage(Deck deck){
        String deckType;
        if (deck instanceof SellableDeck) {
            deckType = "Sellable";
        } else{
            deckType = "Normal";
        }

        this.init(deck, deckType); //test values
        displayCards(deck);
    }

    public void init(Deck deck, String deckType) {
        // Set layout for content panel
        this.contentPanel.setLayout(new BorderLayout());
        this.setPageTitle(deck.getName() + " Deck");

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
        if(deck instanceof SellableDeck){
            priceLabel = new JLabel("Price: $" + ((SellableDeck)deck).getPrice());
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

    public void displayCards(Deck deck){
        for (Component c : viewPanel.getComponents()) {
            if (c instanceof JPanel || c instanceof Box.Filler) {
                viewPanel.remove(c);
            }
        }

        if(deck instanceof SellableDeck){
            priceLabel.setText("Price: $" + ((SellableDeck) deck).getPrice());
        }
        viewPanel.add(Box.createVerticalStrut(20));
        cardNames = new ArrayList<>();

        for (int i = 0; i < deck.getNumTotalCards(); i++) {
            cardNames.add(new JLabel(deck.getCards()[i].getName()));
        }

        for (int j = 0; j < cardNames.size(); j++) {
            labelPanel = new JPanel(new BorderLayout());
            labelPanel.setPreferredSize(new Dimension(300, 50));
            labelPanel.setMaximumSize(new Dimension(500, 50));
            labelPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            cardNames.get(j).setFont(new Font("Comic Sans MS", Font.BOLD, 20));

            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            Card currentCard = deck.getCards()[j];

            // place if statement for trade button when binder is sellable
            JButton btnView = new RoundedButton("View", 10);
            btnView.addActionListener(e -> {
                if (viewActionListener != null) {
                    viewActionListener.actionPerformed(
                            new ActionEvent(currentCard, ActionEvent.ACTION_PERFORMED, "View")
                    );
                }
            });
            JButton btnRemove = new RoundedButton("Remove", 10);
            btnRemove.addActionListener(e -> {
                if (removeActionListener != null) {
                    removeActionListener.actionPerformed(
                            new ActionEvent(currentCard, ActionEvent.ACTION_PERFORMED, "Remove")
                    );
                }
            });

            buttonPanel.add(btnView);
            buttonPanel.add(btnRemove);
            buttonPanel.setBackground(Color.decode("#d1d1d1"));

            labelPanel.add(cardNames.get(j), BorderLayout.WEST);
            labelPanel.add(buttonPanel, BorderLayout.EAST);
            labelPanel.setBackground(Color.decode("#d1d1d1"));

            viewPanel.add(labelPanel);
            viewPanel.add(Box.createVerticalStrut(15));
        }
        viewPanel.revalidate();
        viewPanel.repaint();
    }

    public void setBtnOptionActionListener(ActionListener listener){
        this.btnOption.addActionListener(listener);
    }

    public void setViewActionListener(ActionListener listener) {
        this.viewActionListener = listener;
    }

    public void setRemoveActionListener(ActionListener listener) {
        this.removeActionListener = listener;
    }
}
