package com.View.Deck;

import com.View.AbstractPage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class CreateDeckPage extends AbstractPage {
    private JPanel inputNamePanel,
                    typePanel;
    private JTextField inputNameField;
    private JLabel inputNameLabel;
    private JLabel enterTypeLabel;
    private ButtonGroup typeButtonGroup;
    private JButton enterButton;

    public CreateDeckPage(){
        inputNameField = new JTextField(10);
        inputNameLabel = new JLabel("Enter Deck Name");
        enterTypeLabel = new JLabel("Type");
        typeButtonGroup = new ButtonGroup();
        this.init();
    }

    public void init(){
        this.setPageTitle("Create Deck");
        inputNamePanel = new JPanel();
        inputNamePanel.setLayout(new BoxLayout(inputNamePanel, BoxLayout.Y_AXIS));
        inputNamePanel.setAlignmentX(CENTER_ALIGNMENT);
        this.contentPanel.add(inputNamePanel);
        createInputName();
        createTypeOptions();
        createEnterButton();
    }

    public void createInputName(){
        inputNameField.setMaximumSize(new Dimension(200, 25));
        inputNameLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        inputNameLabel.setAlignmentX(CENTER_ALIGNMENT);
        inputNamePanel.add(inputNameLabel);
        inputNamePanel.add(inputNameField);
        inputNamePanel.add(Box.createVerticalStrut(10));
    }

    public void createTypeOptions(){
        typePanel = new JPanel();
        typePanel.setLayout(new BoxLayout(typePanel, BoxLayout.X_AXIS));
        typePanel.setAlignmentX(CENTER_ALIGNMENT);

        JRadioButton btnNormal = new JRadioButton("Normal");
        btnNormal.setActionCommand("0");
        JRadioButton btnSellable = new JRadioButton("Sellable");
        btnSellable.setActionCommand("1");

        Font radioFont = new Font("Comic Sans MS", Font.PLAIN, 14);
        btnNormal.setFont(radioFont);
        btnSellable.setFont(radioFont);

        typeButtonGroup.add(btnNormal);
        typeButtonGroup.add(btnSellable);

        typePanel.add(btnNormal);
        typePanel.add(btnSellable);

        enterTypeLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        enterTypeLabel.setAlignmentX(CENTER_ALIGNMENT);

        inputNamePanel.add(enterTypeLabel);
        inputNamePanel.add(typePanel);
        inputNamePanel.add(Box.createVerticalStrut(10));
    }

    public void createEnterButton(){
        Dimension buttonSize = new Dimension(100, 50);
        enterButton = new JButton("Enter");
        enterButton.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        enterButton.setMaximumSize(buttonSize);
        enterButton.setAlignmentX(JComponent.CENTER_ALIGNMENT);
        enterButton.setBackground(Color.decode("#e9a07c"));

        this.add(enterButton, BorderLayout.SOUTH);
    }

    public void setActionListener(ActionListener listener){
        this.enterButton.addActionListener(listener);
    }

    public String getDeckName(){
        return inputNameField.getText();
    }

    public int getDeckType(){
        if(typeButtonGroup.getSelection() != null){
            return Integer.parseInt(typeButtonGroup.getSelection().getActionCommand());
        } else return -1;
    }
}
