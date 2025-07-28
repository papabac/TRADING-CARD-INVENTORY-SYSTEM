package com.View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Shows a warning and asks the user if
 * they wish to proceed.
 * @author JR Santiago
 * @author Adrian Bacolod
 */
public class WarningPage extends ErrorPage {
    JButton btn2;

    /**
     * Creates the Warning page.
     * @param message The warning message
     */
    public WarningPage(String message){
        super(message);
        this.init();
    }

    /**
     * Initializes the page.
     */
    public void init(){
        this.pageTitle.setText("Warning!");

        btn.setText("Yes");
        //add a no button
        btn2 = new RoundedButton("No", 10);
        btn2.setFont(new Font("Arial", Font.BOLD, 20));

        buttonPanel.add(btn2);
    }

    /**
     * Sets the <code>ActionListener</code> of the buttons.
     * @param listener the listener of the buttons
     */
    @Override
    public void setActionListener(ActionListener listener){
        super.setActionListener(listener);
        btn2.addActionListener(listener);
    }
}
