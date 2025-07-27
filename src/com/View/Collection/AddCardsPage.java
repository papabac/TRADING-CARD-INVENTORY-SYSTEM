package com.View.Collection;

import com.View.AbstractPage;

import javax.swing.*;
import java.awt.*;

public class AddCardsPage extends AbstractPage {

    private JPanel inputCardPanel, rarityPanel, variantPanel, pricePanel;
    private JTextField inputCardName;
    private JTextField inputPriceValue;

    private JLabel inputCardNameLabel;
    private JLabel inputPriceLabel;

    private JLabel enterRarity;
    private JLabel enterVariant;

    private ButtonGroup rarityButtonGroup;
    private ButtonGroup variantButtonGroup;

    public AddCardsPage(){
        this.init();
    }

    public void init(){
        inputCardName = new JTextField(10);
        inputPriceValue = new JTextField(10);
        inputCardNameLabel = new JLabel("Enter Card Name");
        inputPriceLabel = new JLabel("Enter Price");
        enterRarity = new JLabel("Select Rarity");
        enterVariant = new JLabel("Select Variant");
        rarityButtonGroup = new ButtonGroup();
        variantButtonGroup = new ButtonGroup();

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setPageTitle("Add Card");
        inputCardPanel = new JPanel();
        inputCardPanel.setLayout(new BoxLayout(inputCardPanel, BoxLayout.Y_AXIS));
        inputCardPanel.setAlignmentX(CENTER_ALIGNMENT);
        this.contentPanel.add(inputCardPanel);
        createInputCardName();
        createRarityOptions();
        createVariantOptions();
        createInputPrice();
        createEnterButton();
    }

    public void createInputCardName(){
        inputCardName.setMaximumSize(new Dimension(200, 25));
        inputCardNameLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        inputCardNameLabel.setAlignmentX(CENTER_ALIGNMENT);
        inputCardPanel.add(inputCardNameLabel);
        inputCardPanel.add(inputCardName);
        inputCardPanel.add(Box.createVerticalStrut(10));

    }

    public void createInputPrice(){
        pricePanel = new JPanel();
        pricePanel.setLayout(new BoxLayout(pricePanel, BoxLayout.X_AXIS));
        pricePanel.setAlignmentX(CENTER_ALIGNMENT);

        inputPriceValue.setMaximumSize(new Dimension(200, 25));
        inputPriceLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        inputPriceLabel.setAlignmentX(CENTER_ALIGNMENT);
        inputCardPanel.add(inputPriceLabel);
        inputCardPanel.add(inputPriceValue);
        inputCardPanel.add(Box.createVerticalStrut(20));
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

        rarityButtonGroup.add(common);
        rarityButtonGroup.add(uncommon);
        rarityButtonGroup.add(rare);
        rarityButtonGroup.add(legendary);

        rarityPanel.add(common);
        rarityPanel.add(uncommon);
        rarityPanel.add(rare);
        rarityPanel.add(legendary);

        enterRarity.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        enterRarity.setAlignmentX(CENTER_ALIGNMENT);

        inputCardPanel.add(enterRarity);
        inputCardPanel.add(rarityPanel);
        inputCardPanel.add(Box.createVerticalStrut(10));

    }

    public void createVariantOptions(){
        variantPanel = new JPanel();
        variantPanel.setLayout(new BoxLayout(variantPanel, BoxLayout.X_AXIS));
        variantPanel.setAlignmentX(CENTER_ALIGNMENT);

        JRadioButton normal = new JRadioButton("Normal");
        JRadioButton extendedArt = new JRadioButton("Extended-Art");
        JRadioButton fullArt = new JRadioButton("Full-Art");
        JRadioButton altArt = new JRadioButton("Alt-Art");

        Font radioFont = new Font("Comic Sans MS", Font.PLAIN, 14);
        normal.setFont(radioFont);
        extendedArt.setFont(radioFont);
        fullArt.setFont(radioFont);
        altArt.setFont(radioFont);

        variantButtonGroup.add(normal);
        variantButtonGroup.add(extendedArt);
        variantButtonGroup.add(fullArt);
        variantButtonGroup.add(altArt);

        variantPanel.add(normal);
        variantPanel.add(extendedArt);
        variantPanel.add(fullArt);
        variantPanel.add(altArt);

        enterVariant.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        enterVariant.setAlignmentX(CENTER_ALIGNMENT);

        inputCardPanel.add(enterVariant);
        inputCardPanel.add(variantPanel);
        inputCardPanel.add(Box.createVerticalStrut(10));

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