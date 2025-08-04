package com.View.Binder;

import com.View.AbstractPage;
import com.View.RoundedButton;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * View for creating a binder.
 * @author JR Santiago
 * @author Adrian Bacolod
 */
public class CreateBinderPage extends AbstractPage {
    private JPanel inputNamePanel,
                   typePanel;
    private JTextField inputNameField;
    private JLabel inputNameLabel;
    private JLabel enterType;
    private ButtonGroup typeButtonGroup ;
    private JButton enterButton;

    /**
     * Creates the page, labels, and button groups
     */
    public CreateBinderPage(){
        inputNameField = new JTextField(10);
        inputNameLabel = new JLabel("Enter Binder Name");
        enterType = new JLabel("Binder Type");

        typeButtonGroup = new ButtonGroup();
        this.init();
    }

    /**
     * Initializes the layout of the page
     */
    public void init(){
        this.setPageTitle("Create Binder");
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
     * Creates the button group for the binder type
     */
    public void createTypeOptions(){
        typePanel = new JPanel();
        typePanel.setLayout(new BoxLayout(typePanel, BoxLayout.Y_AXIS));
        typePanel.setAlignmentX(CENTER_ALIGNMENT);

        //Assign integer representations
        JRadioButton btnNonCurated = new JRadioButton("Non-Curated (Non-Sellable)");
        btnNonCurated.setActionCommand("1");
        JRadioButton btnCollector = new JRadioButton("Collector (Non-Sellable)");
        btnCollector.setActionCommand("2");
        JRadioButton btnPauper = new JRadioButton("Pauper (Sellable)");
        btnPauper.setActionCommand("3");
        JRadioButton btnRares = new JRadioButton("Rares (Sellable)");
        btnRares.setActionCommand("4");
        JRadioButton btnLuxury = new JRadioButton("Luxury (Sellable)");
        btnLuxury.setActionCommand("5");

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
     * Gets the text in the binder name text field.
     * @return The text in the binder name text field
     */
    public String getBinderName(){
        return inputNameField.getText();
    }

    /**
     * Gets the option selected for type.
     * @return Integer representation of type
     */
    public int getBinderType(){
        if(typeButtonGroup.getSelection() != null){
            return Integer.parseInt(typeButtonGroup.getSelection().getActionCommand());
        } else return -1;
    }
}
