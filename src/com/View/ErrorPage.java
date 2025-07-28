package com.View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Page for notifying the user of an error.
 * @author JR Santiago
 * @author Adrian Bacolod
 */
public class ErrorPage extends AbstractPage {
    protected JLabel messageLabel;
    protected JButton btn;
    protected JPanel buttonPanel;

    /**
     * Creates the error page.
     * @param message The error message
     */
    public ErrorPage(String message){
        this.init(message);
    }

    /**
     * Initializes the page.
     * @param message The error message
     */
    public void init(String message){
        this.setPageTitle("Error!");
        this.pageTitle.setForeground(Color.RED);
        this.contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        this.contentPanel.add(Box.createVerticalStrut(100));

        messageLabel = new JLabel(message);
        messageLabel.setFont(new Font("Verdana", Font.BOLD, 20));
        messageLabel.setAlignmentX(JComponent.CENTER_ALIGNMENT);
        this.contentPanel.add(messageLabel);

        buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btn = new RoundedButton("Proceed", 10);
        btn.setFont(new Font("Arial", Font.BOLD, 20));
        buttonPanel.add(btn);
        this.contentPanel.add(buttonPanel);
    }

    /**
     * Sets the <code>ActionListener</code> of the proceed button.
     * @param listener the listener of the button
     */
    public void setActionListener(ActionListener listener){
        btn.addActionListener(listener);
    }

    /**
     * Sets the error message of the <code>messageLabel</code>.
     * @param messageLabel the listener of the button
     */
    public void setMessageLabel(String messageLabel){
        this.messageLabel.setText(messageLabel);
    }
}
