package com.View.Collection;

import com.View.RoundedButton;

import javax.swing.*;
import java.awt.*;

public class ViewCardOptionsPage extends ViewCardDetails {
    JButton btnOption;
    JButton btnCancel;
    JPanel buttonPanel;

    public ViewCardOptionsPage(String option){
        super();
        this.init(option);
    }

    public void init(String option){
        btnOption = new RoundedButton(option, 10);
        btnCancel = new RoundedButton("Cancel", 10);

        btnOption.setFont(new Font("Arial", Font.BOLD, 20));
        btnCancel.setFont(new Font("Arial", Font.BOLD, 20));

        buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(btnOption);
        buttonPanel.add(btnCancel);

        this.contentPanel.add(buttonPanel, BorderLayout.SOUTH);
    }
}
