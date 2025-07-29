package com.View.Binder;

import com.Model.*;
import com.View.AbstractPage;
import com.View.RoundedButton;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ViewBinderCardsPage extends AbstractPage {
    private JScrollPane scrollPanel;
    protected JPanel viewPanel;
    private JPanel infoPanel;
    private JPanel labelPanel;
    protected JPanel btnOptionPanel;
    protected JButton btnOption;
    protected JButton btnOption2;
    private JLabel priceLabel;
    private ArrayList<JLabel> cardNames;
    private ActionListener viewActionListener;
    private ActionListener tradeActionListener;
    private ActionListener removeActionListener;

    public ViewBinderCardsPage(Binder binder) {
        String binderType;
        if (binder instanceof PauperBinder) {
            binderType = "Pauper";
        } else if (binder instanceof RaresBinder) {
            binderType = "Rares";
        } else if (binder instanceof LuxuryBinder) {
            binderType = "Luxury";
        } else if (binder instanceof CollectorBinder) {
            binderType = "Collector";
        } else {
            binderType = "Non-Curated";
        }

        this.init(binder, binderType);
        displayCards(binder);
    }

    public void init(Binder binder, String binderType) {
        // Set layout for content panel
        this.contentPanel.setLayout(new BorderLayout());
        this.setPageTitle(binder.getName() + " Binder");

        // For Info
        infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBorder(BorderFactory.createEmptyBorder(5, 30, 5, 30));

        // For Type
        JLabel typeLabel = new JLabel("Type: " + binderType);
        typeLabel.setFont(new Font("Verdana", Font.BOLD, 15));
        JPanel typePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        typePanel.add(typeLabel);
        infoPanel.add(typeLabel, BorderLayout.WEST);

        //place if statement for price when non-sellable
        if (binder instanceof SellableBinder) {// For Price
            priceLabel = new JLabel("Price: $" + ((SellableBinder) binder).getPrice());
            priceLabel.setFont(new Font("Verdana", Font.BOLD, 15));
            JPanel pricePanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            pricePanel.add(priceLabel);
            infoPanel.add(pricePanel, BorderLayout.EAST);
        }

        contentPanel.add(infoPanel, BorderLayout.NORTH);

        // Create the panel that will hold cards
        viewPanel = new JPanel();
        viewPanel.setLayout(new BoxLayout(viewPanel, BoxLayout.Y_AXIS));
        viewPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        contentPanel.add(viewPanel);

        // Create scroll pane with viewPanel as its view
        scrollPanel = new JScrollPane(viewPanel);
        scrollPanel.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPanel.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        // Add scroll panel to content panel
        this.contentPanel.add(scrollPanel, BorderLayout.CENTER);

        btnOptionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        // Add Card Button
        btnOption = new RoundedButton("Add Card", 10);
        btnOption.setFont(new Font("Arial", Font.BOLD, 15));
        btnOptionPanel.add(btnOption);

        //Set Price Option
        if(binder instanceof LuxuryBinder && btnOption.getText().equals("Add Card")){
            btnOption2 = new RoundedButton("Set Price", 10);
            btnOption2.setFont(new Font("Arial", Font.BOLD, 15));
            btnOptionPanel.add(btnOption2);
        }

        this.contentPanel.add(btnOptionPanel, BorderLayout.SOUTH);
    }

    public void displayCards(Binder binder) {
        for (Component c : viewPanel.getComponents()) {
            if (c instanceof JPanel || c instanceof Box.Filler) {
                viewPanel.remove(c);
            }
        }

        if(binder instanceof SellableBinder){
            priceLabel.setText("Price: $" + ((SellableBinder) binder).getPrice());
        }
        viewPanel.add(Box.createVerticalStrut(20));
        cardNames = new ArrayList<>();

        for (int i = 0; i < binder.getNumTotalCards(); i++) {
            cardNames.add(new JLabel(binder.getCards()[i].getName()));
        }

        for (int j = 0; j < cardNames.size(); j++) {
            labelPanel = new JPanel(new BorderLayout());
            labelPanel.setPreferredSize(new Dimension(300, 50));
            labelPanel.setMaximumSize(new Dimension(500, 50));
            labelPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            cardNames.get(j).setFont(new Font("Comic Sans MS", Font.BOLD, 20));

            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            Card currentCard = binder.getCards()[j];

            // place if statement for trade button when binder is sellable
            JButton btnView = new RoundedButton("View", 10);
            btnView.addActionListener(e -> {
                if (viewActionListener != null) {
                    viewActionListener.actionPerformed(
                            new ActionEvent(currentCard, ActionEvent.ACTION_PERFORMED, "View")
                    );
                }
            });
            JButton btnTrade = new RoundedButton("Trade", 10);
            btnTrade.addActionListener(e -> {
                if (tradeActionListener != null) {
                    tradeActionListener.actionPerformed(
                            new ActionEvent(currentCard, ActionEvent.ACTION_PERFORMED, "Trade")
                    );
                }
            });
            JButton btnRemove = new RoundedButton("Remove", 10);
            btnRemove.addActionListener(e -> {
                if (removeActionListener != null) {
                    removeActionListener.actionPerformed(
                            new ActionEvent(currentCard, ActionEvent.ACTION_PERFORMED, "Remove")
                    );
                }
            });

            buttonPanel.add(btnView);
            if (!(binder instanceof SellableBinder)) {
                buttonPanel.add(btnTrade);
            }
            buttonPanel.add(btnRemove);
            buttonPanel.setBackground(Color.decode("#d1d1d1"));

            labelPanel.add(cardNames.get(j), BorderLayout.WEST);
            labelPanel.add(buttonPanel, BorderLayout.EAST);
            labelPanel.setBackground(Color.decode("#d1d1d1"));

            viewPanel.add(labelPanel);
            viewPanel.add(Box.createVerticalStrut(15));
        }
        viewPanel.revalidate();
        viewPanel.repaint();
    }

    public void setBtnOptionActionListener(ActionListener listener){
        this.btnOption.addActionListener(listener);
        if(btnOption2 != null){
            this.btnOption2.addActionListener(listener);
        }
    }

    public void setViewActionListener(ActionListener listener) {
        this.viewActionListener = listener;
    }

    public void setTradeActionListener(ActionListener listener) {
        this.tradeActionListener = listener;
    }

    public void setRemoveActionListener(ActionListener listener) {
        this.removeActionListener = listener;
    }
}
