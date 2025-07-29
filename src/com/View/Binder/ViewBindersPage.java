package com.View.Binder;

import com.Model.Binder;
import com.Model.Card;
import com.Model.SellableBinder;
import com.View.AbstractPage;
import com.View.Collection.ViewCardsPage;
import com.View.RoundedButton;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ViewBindersPage extends AbstractPage {
    private JScrollPane scrollPanel;
    private JPanel viewPanel;
    private ArrayList<JLabel> binderNames;
    private JPanel labelPanel;
    private ActionListener viewActionListener;

    public ViewBindersPage(String pageTitle){
        this.init(pageTitle);
    }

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

    public void displaySellableBinders(ArrayList<Binder> binders, String buttonText){
        for(Component c: viewPanel.getComponents()){
            if(c instanceof JPanel || c instanceof Box.Filler){
                viewPanel.remove(c);
            }
        }

        viewPanel.add(Box.createVerticalStrut(20));
        binderNames = new ArrayList<>();

        for (int i = 0; i < binders.size(); i++){
            if(binders.get(i) instanceof SellableBinder){
                binderNames.add(new JLabel(binders.get(i).getName()));
            }
        }

        for (int j = 0; j < binderNames.size(); j++){
            labelPanel = new JPanel(new BorderLayout());
            labelPanel.setPreferredSize(new Dimension(300, 50));
            labelPanel.setMaximumSize(new Dimension(500, 50));
            labelPanel.setBorder(BorderFactory.createEmptyBorder(5,10,5,10));
            binderNames.get(j).setFont(new Font("Comic Sans MS", Font.BOLD, 20));

            JButton viewButton = new RoundedButton(buttonText, 10);
            Binder currentBinder = binders.get(j);

            viewButton.addActionListener(e -> {
                if (viewActionListener != null) {
                    viewActionListener.actionPerformed(
                            new ActionEvent(currentBinder, ActionEvent.ACTION_PERFORMED, buttonText)
                    );
                }
            });

            labelPanel.add(binderNames.get(j), BorderLayout.WEST);
            labelPanel.add(viewButton, BorderLayout.EAST);
            labelPanel.setBackground(Color.decode("#d1d1d1"));

            viewPanel.add(labelPanel);
            viewPanel.add(Box.createVerticalStrut(15));
        }

    }

    public void displayBinders(ArrayList<Binder> binders, String buttonText){
        for(Component c: viewPanel.getComponents()){
            if(c instanceof JPanel || c instanceof Box.Filler){
                viewPanel.remove(c);
            }
        }

        viewPanel.add(Box.createVerticalStrut(20));
        binderNames = new ArrayList<>();

        for (int i = 0; i < binders.size(); i++){
            binderNames.add(new JLabel(binders.get(i).getName()));
        }

        for (int j = 0; j < binderNames.size(); j++){
            labelPanel = new JPanel(new BorderLayout());
            labelPanel.setPreferredSize(new Dimension(300, 50));
            labelPanel.setMaximumSize(new Dimension(500, 50));
            labelPanel.setBorder(BorderFactory.createEmptyBorder(5,10,5,10));
            binderNames.get(j).setFont(new Font("Comic Sans MS", Font.BOLD, 20));

            JButton viewButton = new RoundedButton(buttonText, 10);
            Binder currentBinder = binders.get(j);

            viewButton.addActionListener(e -> {
                if (viewActionListener != null) {
                    viewActionListener.actionPerformed(
                            new ActionEvent(currentBinder, ActionEvent.ACTION_PERFORMED, buttonText)
                    );
                }
            });

            labelPanel.add(binderNames.get(j), BorderLayout.WEST);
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
