package com.View.Deck;

import com.View.AbstractPage;
import com.View.RoundedButton;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * View for creating a deck.
 * @author JR Santiago
 * @author Adrian Bacolod
 */
public class CreateDeckPage extends AbstractPage {
    private JPanel inputNamePanel,
                    typePanel;
    private JTextField inputNameField;
    private JLabel inputNameLabel;
    private JLabel enterTypeLabel;
    private ButtonGroup typeButtonGroup;
    private JButton enterButton;

    /**
     * Creates the page, labels, and button groups
     */
    public CreateDeckPage(){
        inputNameField = new JTextField(10);
        inputNameLabel = new JLabel("Enter Deck Name");
        enterTypeLabel = new JLabel("Deck Type");
        typeButtonGroup = new ButtonGroup();
        this.init();
    }

    /**
     * Initializes the layout of the page
     */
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

    /**
     * Creates the text field for name input.
     */
    public void createInputName(){
        inputNameField.setMaximumSize(new Dimension(200, 25));
        inputNameLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        inputNameLabel.setAlignmentX(CENTER_ALIGNMENT);
        inputNamePanel.add(inputNameLabel);
        inputNamePanel.add(inputNameField);
        inputNamePanel.add(Box.createVerticalStrut(10));
    }

    /**
     * Creates the button group for the deck type.
     */
    public void createTypeOptions(){
        typePanel = new JPanel();
        typePanel.setLayout(new BoxLayout(typePanel, BoxLayout.Y_AXIS));
        typePanel.setAlignmentX(CENTER_ALIGNMENT);

        //Assign integer representations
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

    /**
     * Creates the enter button the user clicks when done.
     */
    public void createEnterButton(){
        Dimension buttonSize = new Dimension(100, 50);
        enterButton = new RoundedButton("Enter", 10);
        enterButton.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        enterButton.setMaximumSize(buttonSize);
        enterButton.setAlignmentX(JComponent.CENTER_ALIGNMENT);

        this.add(enterButton, BorderLayout.SOUTH);
    }

    /**
     * Sets the <code>ActionListener</code> of the enter button.
     * @param listener the action listener
     */
    public void setActionListener(ActionListener listener){
        this.enterButton.addActionListener(listener);
    }

    /**
     * Gets the text in the deck name text field.
     * @return The text in the deck name text field
     */
    public String getDeckName(){
        return inputNameField.getText();
    }

    /**
     * Gets the option selected for type.
     * @return Integer representation of type
     */
    public int getDeckType(){
        if(typeButtonGroup.getSelection() != null){
            return Integer.parseInt(typeButtonGroup.getSelection().getActionCommand());
        } else return -1;
    }
}
