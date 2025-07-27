package com.View.Binder;

import com.View.AbstractPage;
import com.View.RoundedButton;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class BinderCreatedPage extends AbstractPage {
    JButton doneButton;
    JPanel buttonPanel;

    public BinderCreatedPage(){
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setAlignmentX(CENTER_ALIGNMENT);
        this.contentPanel.add(buttonPanel);
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setPageTitle("Binder Created!");
        this.doneButton = new RoundedButton("Proceed!", 5);
        this.doneButton.setBackground(Color.decode("#e9a07c"));
        this.buttonPanel.add(doneButton);
    }

    public void setActionListener(ActionListener listener){
        this.doneButton.addActionListener(listener);
    }
}
