package com.View.Collection;

import com.View.AbstractPage;
import com.View.RoundedButton;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 * The page for the manage cards menu.
 * @author JR Santiago
 * @author Adrian Bacolod
 */
public class ManageCardsPage extends AbstractPage {
    private ArrayList<RoundedButton> buttons;

    /**
     * Creates the page.
     */
    public ManageCardsPage(){
        this.init();
    }

    /**
     * Initializes the layout.
     */
    public void init(){
        this.contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        this.setPageTitle("Manage Cards");
        this.setButtons();
    }

    /**
     * Sets the option buttons.
     */
    public void setButtons(){
        buttons = new ArrayList<>();
        buttons.add(new RoundedButton("View Cards", 20));
        buttons.add(new RoundedButton("<html><center>Increase Card Count</center></html>", 20));
        buttons.getLast().setActionCommand("Increase Card Count");
        buttons.add(new RoundedButton("<html><center>Decrease Card Count</center></html>", 20));
        buttons.getLast().setActionCommand("Decrease Card Count");
        buttons.add(new RoundedButton("Sell Card", 20));

        Dimension buttonSize = new Dimension(200, 75);
        this.contentPanel.add(Box.createVerticalStrut(10));
        //center align and add
        for(RoundedButton button: buttons){
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.setMaximumSize(buttonSize);
            button.setAlignmentX(JComponent.CENTER_ALIGNMENT);
            button.setBackground(Color.decode("#e9a07c"));
            this.contentPanel.add(button);
            this.contentPanel.add(Box.createVerticalStrut(30));
        }
    }

    /**
     * Sets the action listeners of the buttons.
     * @param listener The action listener to be set
     */
    public void setActionListener(ActionListener listener){
        for(JButton button: buttons){
            button.addActionListener(listener);
        }
    }
}
