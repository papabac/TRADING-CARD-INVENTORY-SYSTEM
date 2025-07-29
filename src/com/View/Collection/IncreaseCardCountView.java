package com.View.Collection;

import com.View.AbstractPage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class IncreaseCardCountView extends AbstractPage {
    protected JPanel viewCardPanel;
    protected JPanel increasePanel;
    protected JTextField inputCount;
    protected JLabel inputCountLabel;
    protected JButton enterButton;

    public IncreaseCardCountView(){
        this.init();
        createInputCount();
        createEnterButton();
    }

    public void init() {
        // Set layout for content panel
        this.contentPanel.setLayout(new BorderLayout());
        this.setPageTitle("Increase Card Count");

        // Create the panel that will hold cards
        viewCardPanel = new JPanel();
        viewCardPanel.setLayout(new BoxLayout(viewCardPanel, BoxLayout.Y_AXIS));
        viewCardPanel.setAlignmentX(CENTER_ALIGNMENT);
        contentPanel.add(viewCardPanel);

    }

    public void createInputCount(){
        increasePanel = new JPanel();
        inputCount = new JTextField(5);
        inputCountLabel = new JLabel("Enter Count");
        increasePanel.setLayout(new BoxLayout(increasePanel, BoxLayout.X_AXIS));
        increasePanel.setAlignmentX(CENTER_ALIGNMENT);

        inputCount.setMaximumSize(new Dimension(100, 25));
        inputCountLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        inputCountLabel.setAlignmentX(CENTER_ALIGNMENT);
        viewCardPanel.add(inputCountLabel);
        viewCardPanel.add(inputCount);
        viewCardPanel.add(Box.createVerticalStrut(20));
    }

    public void createEnterButton(){
        Dimension buttonSize = new Dimension(100, 50);
        enterButton = new JButton("Done");
        enterButton.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        enterButton.setMaximumSize(buttonSize);
        enterButton.setAlignmentX(JComponent.CENTER_ALIGNMENT);
        enterButton.setBackground(Color.decode("#e9a07c"));

        this.add(enterButton, BorderLayout.SOUTH);


    }

    public int getCount(){
        int count = -1;
        if (!inputCount.getText().isEmpty()) {
            try {
                count = Integer.parseInt(inputCount.getText());
            }catch (Exception _){}
        }
        return count;
    }

    public void setActionListener(ActionListener listener){
        this.enterButton.addActionListener(listener);
    }
}
