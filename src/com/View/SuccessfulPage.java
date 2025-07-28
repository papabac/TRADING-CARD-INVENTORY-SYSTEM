package com.View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Page for when an action is successful.
 * @author JR Santiago
 * @author Adrian Bacolod
 */
public class SuccessfulPage extends AbstractPage {
    JButton doneButton;
    JPanel buttonPanel;

    /**
     * Creates the page.
     * @param pageTitle The description of the action
     */
    public SuccessfulPage(String pageTitle){
        this.init(pageTitle);
    }

    /**
     * Initializes the page.
     * @param pageTitle The description of the action
     */
    public void init(String pageTitle){
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setAlignmentX(CENTER_ALIGNMENT);
        this.contentPanel.add(buttonPanel);
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setPageTitle(pageTitle);
        this.doneButton = new RoundedButton("Proceed", 10);
        this.buttonPanel.add(doneButton);
    }

    /**
     * Sets the <code>ActionListener</code> of the proceed button.
     * @param listener the listener of the button
     */
    public void setActionListener(ActionListener listener){
        this.doneButton.addActionListener(listener);
    }
}
