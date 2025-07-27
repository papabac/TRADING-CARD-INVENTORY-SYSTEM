package com.View.Binder;

import com.View.AbstractPage;

import javax.swing.*;
import java.awt.*;

public class CreateBinderPage extends AbstractPage {
    private JPanel inputNamePanel,
                   sellablePanel,
                   typePanel;
    private JTextField inputNameField;
    private JLabel inputNameLabel;
    private JLabel enterSellable;
    private JLabel enterType;
    private ButtonGroup sellableButtonGroup;
    private ButtonGroup typeButtonGroup ;

    public CreateBinderPage(){
        inputNameField = new JTextField(10);
        inputNameLabel = new JLabel("Enter Binder Name");
        enterSellable = new JLabel("Sellable");
        enterType = new JLabel("Binder Type");

        sellableButtonGroup = new ButtonGroup();
        typeButtonGroup = new ButtonGroup();
        this.init();
    }

    public void init(){
        this.setPageTitle("Create Binder");
        inputNamePanel = new JPanel();
        inputNamePanel.setLayout(new BoxLayout(inputNamePanel, BoxLayout.Y_AXIS));
        inputNamePanel.setAlignmentX(CENTER_ALIGNMENT);
        this.contentPanel.add(inputNamePanel);
        createInputName();
        createSellableOptions();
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

    public void createSellableOptions(){
        sellablePanel = new JPanel();
        sellablePanel.setLayout(new BoxLayout(sellablePanel, BoxLayout.X_AXIS));
        sellablePanel.setAlignmentX(CENTER_ALIGNMENT);

        JRadioButton btnYes = new JRadioButton("Yes");
        JRadioButton btnNo = new JRadioButton("No");

        Font radioFont = new Font("Comic Sans MS", Font.PLAIN, 14);
        btnYes.setFont(radioFont);
        btnNo.setFont(radioFont);

        sellableButtonGroup.add(btnYes);
        sellableButtonGroup.add(btnNo);

        sellablePanel.add(btnYes);
        sellablePanel.add(btnNo);

        enterSellable.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        enterSellable.setAlignmentX(CENTER_ALIGNMENT);

        inputNamePanel.add(enterSellable);
        inputNamePanel.add(sellablePanel);
        inputNamePanel.add(Box.createVerticalStrut(10));

    }

    public void createTypeOptions(){
        typePanel = new JPanel();
        typePanel.setLayout(new BoxLayout(typePanel, BoxLayout.X_AXIS));
        typePanel.setAlignmentX(CENTER_ALIGNMENT);

        JRadioButton btnNonCurated = new JRadioButton("Non-Curated");
        JRadioButton btnCollector = new JRadioButton("Collector");
        JRadioButton btnPauper = new JRadioButton("Pauper");
        JRadioButton btnRares = new JRadioButton("Rares");
        JRadioButton btnLuxury = new JRadioButton("Luxury");

        Font radioFont = new Font("Comic Sans MS", Font.PLAIN, 14);
        btnNonCurated.setFont(radioFont);
        btnCollector.setFont(radioFont);
        btnPauper.setFont(radioFont);
        btnRares.setFont(radioFont);
        btnLuxury.setFont(radioFont);

        typeButtonGroup.add(btnNonCurated);
        typeButtonGroup.add(btnCollector);
        typeButtonGroup.add(btnPauper);
        typeButtonGroup.add(btnRares);
        typeButtonGroup.add(btnLuxury);

        typePanel.add(btnNonCurated);
        typePanel.add(btnCollector);
        typePanel.add(btnPauper);
        typePanel.add(btnRares);
        typePanel.add(btnLuxury);

        enterType.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        enterType.setAlignmentX(CENTER_ALIGNMENT);

        inputNamePanel.add(enterType);
        inputNamePanel.add(typePanel);
        inputNamePanel.add(Box.createVerticalStrut(10));

    }

    public void createEnterButton(){
        Dimension buttonSize = new Dimension(100, 50);
        JButton enterButton = new JButton("Done");
        enterButton.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        enterButton.setMaximumSize(buttonSize);
        enterButton.setAlignmentX(JComponent.CENTER_ALIGNMENT);
        enterButton.setBackground(Color.decode("#e9a07c"));

        this.add(enterButton, BorderLayout.SOUTH);
    }
}
