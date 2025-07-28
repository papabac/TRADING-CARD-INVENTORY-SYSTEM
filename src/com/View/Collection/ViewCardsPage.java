package com.View.Collection;
import com.Model.*;
import com.View.AbstractPage;
import com.View.RoundedButton;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 * Shows the list of cards in the collection.
 * @author Adrian Bacolod
 */
public class ViewCardsPage extends AbstractPage {
    private JScrollPane scrollPanel;
    private JPanel viewPanel;
    private ArrayList<Card> cards;
    private ArrayList<JLabel> cardNames;
    private JPanel labelPanel;
    private ActionListener viewActionListener;

    /**
     * Creates the page.
     * @param cards the list of cards
     * @param pageTitle the title of the page
     * @param buttonText the text on the button
     */
    public ViewCardsPage(ArrayList<Card> cards, String pageTitle, String buttonText){
        this.cards = cards;
        this.init(pageTitle);
        displayCards(this.cards, buttonText);
    }

    /**
     * Initializes the layout.
     * @param pageTitle the title of the page
     */
    public void init(String pageTitle) {
        // Set layout for content panel
        this.contentPanel.setLayout(new BorderLayout());
        this.setPageTitle(pageTitle);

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

    /**
     * Displays the cards.
     * @param cards the list of cards
     * @param buttonText the text on the button
     */
    public void displayCards(ArrayList<Card> cards, String buttonText){
        for(Component c: viewPanel.getComponents()){
            if(c instanceof JPanel || c instanceof Box.Filler){
                viewPanel.remove(c);
            }
        }

        viewPanel.add(Box.createVerticalStrut(20));
        cardNames = new ArrayList<JLabel>();

        for (int i = 0; i < cards.size(); i++){
            cardNames.add(new JLabel(cards.get(i).getName()));
        }

        //card panels
        for (int j = 0; j < cardNames.size(); j++){
           labelPanel = new JPanel(new BorderLayout());
           labelPanel.setPreferredSize(new Dimension(300, 50));
           labelPanel.setMaximumSize(new Dimension(500, 50));
           labelPanel.setBorder(BorderFactory.createEmptyBorder(5,10,5,10));
           cardNames.get(j).setFont(new Font("Comic Sans MS", Font.BOLD, 20));

           JButton viewButton = new RoundedButton(buttonText, 10);
           Card currentCard = cards.get(j);

           viewButton.addActionListener(e -> {
               if (viewActionListener != null) {
                   viewActionListener.actionPerformed(
                           new ActionEvent(currentCard, ActionEvent.ACTION_PERFORMED, "View")
                   );
               }
           });

           labelPanel.add(cardNames.get(j), BorderLayout.WEST);
           labelPanel.add(viewButton, BorderLayout.EAST);
           labelPanel.setBackground(Color.decode("#d1d1d1"));

           viewPanel.add(labelPanel);
           viewPanel.add(Box.createVerticalStrut(15));
        }

    }

    /**
     * Sets the action listeners of the buttons.
     * @param listener The action listener to be set
     */
    public void setViewActionListener(ActionListener listener) {
        this.viewActionListener = listener;
    }

}
