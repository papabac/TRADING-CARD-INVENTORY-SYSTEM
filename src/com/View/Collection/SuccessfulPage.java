package com.View.Collection;

import com.View.AbstractPage;
import com.View.RoundedButton;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class SuccessfulPage extends AbstractPage {
    JButton doneButton;
    JPanel buttonPanel;

    public SuccessfulPage(String pageTitle){
        this.init(pageTitle);
    }

    public void init(String pageTitle){
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setAlignmentX(CENTER_ALIGNMENT);
        this.contentPanel.add(buttonPanel);
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setPageTitle(pageTitle);
        this.doneButton = new RoundedButton("Proceed!", 5);
        this.doneButton.setBackground(Color.decode("#e9a07c"));
        this.buttonPanel.add(doneButton);
    }

    public void setActionListener(ActionListener listener){
        this.doneButton.addActionListener(listener);
    }
}
