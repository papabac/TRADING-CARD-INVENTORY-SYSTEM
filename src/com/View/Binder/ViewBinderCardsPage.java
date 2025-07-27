package com.View.Binder;

import com.Model.Card;
import com.View.AbstractPage;
import com.View.RoundedButton;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ViewBinderCardsPage extends AbstractPage {
    private JScrollPane scrollPanel;
    private JPanel viewPanel;
    private ArrayList<Card> cards;
    private ArrayList<JLabel> cardNames;

    public ViewBinderCardsPage(/*ArrayList<Card> cards*/ String pageTitle){
        this.cards = cards;
        this.init(pageTitle);
        displayCards(/*this.cards*/);
    }

    public void init(String pageTitle) {
        // Set layout for content panel
        this.contentPanel.setLayout(new BorderLayout());
        this.setPageTitle(pageTitle + " Binder");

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
        JButton btnAddCard = new RoundedButton("Add Card", 10);
        btnAddCard.setBackground(Color.decode("#e9a07c"));
        btnAddCard.setPreferredSize(new Dimension(50,30));
        btnAddCard.setAlignmentX(JComponent.CENTER_ALIGNMENT);
        this.add(btnAddCard);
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
            JButton btnTrade = new RoundedButton("Trade", 10);
            JButton btnRemove = new RoundedButton("Remove", 10);

            btnView.setBackground(Color.decode("#e9a07c"));
            btnTrade.setBackground(Color.decode("#e9a07c"));
            btnRemove.setBackground(Color.decode("#e9a07c"));

            buttonPanel.add(btnView);
            buttonPanel.add(btnTrade);
            buttonPanel.add(btnRemove);
            buttonPanel.setBackground(Color.decode("#d1d1d1"));

            labelPanel.add(buttonPanel, BorderLayout.EAST);

            labelPanel.setBackground(Color.decode("#d1d1d1"));
            viewPanel.add(labelPanel);
            viewPanel.add(Box.createVerticalStrut(15));
        }
    }
}
