package com.View.Binder;

import com.View.AbstractPage;

import javax.swing.*;
import java.awt.*;

public class TradeCardPage extends AbstractPage {
    protected JPanel viewTradePanel;
    protected JPanel enterPanel;
    protected JTextField inputCard;
    protected JLabel inputCardLabel;
    protected JButton enterButton;

    public TradeCardPage(){
        this.init();
        createIncomingCard();
        createOutgoingCard();
        createEnterButton();
    }

    public void init() {
        // Set layout for content panel
        this.contentPanel.setLayout(new BorderLayout());
        this.setPageTitle("Trade Card");

        // Create the panel that will hold cards
        viewTradePanel = new JPanel();
        viewTradePanel.setLayout(new BoxLayout(viewTradePanel, BoxLayout.Y_AXIS));
        viewTradePanel.setAlignmentX(CENTER_ALIGNMENT);
        contentPanel.add(viewTradePanel);

    }

    public void createIncomingCard(){
        enterPanel = new JPanel();
        inputCard = new JTextField(5);
        inputCardLabel = new JLabel("Enter Incoming Card");
        enterPanel.setLayout(new BoxLayout(enterPanel, BoxLayout.X_AXIS));
        enterPanel.setAlignmentX(CENTER_ALIGNMENT);

        inputCard.setMaximumSize(new Dimension(200, 25));
        inputCardLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        inputCardLabel.setAlignmentX(CENTER_ALIGNMENT);
        viewTradePanel.add(inputCardLabel);
        viewTradePanel.add(inputCard);
        viewTradePanel.add(Box.createVerticalStrut(20));
    }
    public void createOutgoingCard(){
        enterPanel = new JPanel();
        inputCard = new JTextField(5);
        inputCardLabel = new JLabel("Enter Outgoing Card");
        enterPanel.setLayout(new BoxLayout(enterPanel, BoxLayout.X_AXIS));
        enterPanel.setAlignmentX(CENTER_ALIGNMENT);

        inputCard.setMaximumSize(new Dimension(200, 25));
        inputCardLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        inputCardLabel.setAlignmentX(CENTER_ALIGNMENT);
        viewTradePanel.add(inputCardLabel);
        viewTradePanel.add(inputCard);
        viewTradePanel.add(Box.createVerticalStrut(20));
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

}
