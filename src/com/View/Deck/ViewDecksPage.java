package com.View.Deck;

import com.Model.Binder;
import com.Model.Deck;
import com.View.AbstractPage;
import com.View.RoundedButton;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ViewDecksPage extends AbstractPage {
    private JScrollPane scrollPanel;
    private JPanel viewPanel;
    private ArrayList<Deck> decks;
    private ArrayList<JLabel> deckNames;

    public ViewDecksPage(/*ArrayList<Deck> decks*/String buttonText){
        this.decks = decks;
        this.init();
        displayDecks(/*this.decks*/buttonText);
    }

    public void init() {
        // Set layout for content panel
        this.contentPanel.setLayout(new BorderLayout());
        this.setPageTitle("View Decks");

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
    }

    public void displayDecks(/*ArrayList<Card> cards*/String buttonText){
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
        }*/

        for (int j = 0; j < 20; j++){
            JPanel labelPanel = new JPanel(new BorderLayout());
            labelPanel.setPreferredSize(new Dimension(300, 50));
            labelPanel.setBorder(BorderFactory.createEmptyBorder(5,10,5,10));

            String text = "Deck " + (j+1);
            JLabel name = new JLabel(text);
            name.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
            labelPanel.add(name, BorderLayout.WEST);
            labelPanel.add(new RoundedButton(buttonText, 10), BorderLayout.EAST);
            labelPanel.setBackground(Color.decode("#d1d1d1"));

            viewPanel.add(labelPanel);
            viewPanel.add(Box.createVerticalStrut(15));
        }
    }
}
