package com.View;

import javax.swing.*;
import java.awt.*;

public class ErrorPage extends AbstractPage {
    protected JButton btn;
    protected JPanel buttonPanel;

    public ErrorPage(String message){
        this.init(message);
    }

    public void init(String message){
        this.setPageTitle("Error!");
        this.pageTitle.setForeground(Color.RED);
        this.contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        this.contentPanel.add(Box.createVerticalStrut(100));

        JLabel messageLabel = new JLabel(message);
        messageLabel.setFont(new Font("Verdana", Font.BOLD, 25));
        messageLabel.setAlignmentX(JComponent.CENTER_ALIGNMENT);
        this.contentPanel.add(messageLabel);

        buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btn = new RoundedButton("Proceed", 10);
        btn.setFont(new Font("Arial", Font.BOLD, 20));
        buttonPanel.add(btn);
        this.contentPanel.add(buttonPanel);
    }
}
