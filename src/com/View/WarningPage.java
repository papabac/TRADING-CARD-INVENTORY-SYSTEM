package com.View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class WarningPage extends ErrorPage {
    JButton btn2;

    public WarningPage(String message){
        super(message);
        this.init();
    }

    public void init(){
        this.pageTitle.setText("Warning!");

        btn.setText("Yes");
        btn2 = new RoundedButton("No", 10);
        btn2.setFont(new Font("Arial", Font.BOLD, 20));

        buttonPanel.add(btn2);
    }

    @Override
    public void setActionListener(ActionListener listener){
        super.setActionListener(listener);
        btn2.addActionListener(listener);
    }
}
