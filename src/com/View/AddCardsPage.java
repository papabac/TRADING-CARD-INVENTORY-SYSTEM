package com.View;

import javax.swing.*;
import java.awt.*;

public class AddCardsPage extends AbstractPage {

    private JPanel inputCardPanel, rarityPanel;
    private JTextField inputCardName = new JTextField(10);
    private JLabel inputCardNameLabel= new JLabel("Enter Card Name");
    private ButtonGroup buttonGroup = new ButtonGroup();

    public AddCardsPage(){
        this.init();
    }

    public void init(){
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setPageTitle("Add Card");
        inputCardPanel = new JPanel();
        inputCardPanel.setLayout(new BoxLayout(inputCardPanel, BoxLayout.Y_AXIS));
        inputCardPanel.setAlignmentX(CENTER_ALIGNMENT);
        this.contentPanel.add(inputCardPanel);
        createInputCardName();
        createRarityOptions();
    }

    public void createInputCardName(){
        inputCardNameLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        inputCardNameLabel.setAlignmentX(CENTER_ALIGNMENT);
        inputCardPanel.add(inputCardName);
        inputCardPanel.add(inputCardNameLabel);
        inputCardPanel.add(Box.createVerticalStrut(10));

    }

    public void createRarityOptions(){
        rarityPanel = new JPanel();
        rarityPanel.setLayout(new BoxLayout(rarityPanel, BoxLayout.X_AXIS));
        rarityPanel.setAlignmentX(CENTER_ALIGNMENT);

        JRadioButton common = new JRadioButton("Common");
        JRadioButton uncommon = new JRadioButton("Uncommon");
        JRadioButton rare = new JRadioButton("Rare");
        JRadioButton legendary = new JRadioButton("Legendary");

        Font radioFont = new Font("Comic Sans MS", Font.PLAIN, 14);
        common.setFont(radioFont);
        uncommon.setFont(radioFont);
        rare.setFont(radioFont);
        legendary.setFont(radioFont);

        buttonGroup.add(common);
        buttonGroup.add(uncommon);
        buttonGroup.add(rare);
        buttonGroup.add(legendary);

        rarityPanel.add(common);
        rarityPanel.add(uncommon);
        rarityPanel.add(rare);
        rarityPanel.add(legendary);

        inputCardPanel.add(rarityPanel);

    }

    public void createEnterButton(){
        JButton enterButton = new JButton("Done");
        enterButton.setFont(new Font("Arial", Font.PLAIN, 20));
        enterButton.setMaximumSize(buttonSize);
        enterButton.setAlignmentX(JComponent.CENTER_ALIGNMENT);
        enterButton.setBackground(Color.decode("#e9a07c"));

    }


}