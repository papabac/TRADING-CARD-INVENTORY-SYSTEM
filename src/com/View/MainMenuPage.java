package com.View;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class MainMenuPage extends AbstractPage{
    private ArrayList<RoundedButton> buttons;

    public MainMenuPage(ArrayList<String> options){
        this.init(options);
    }

    public void init(ArrayList<String> options){
        this.contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        this.setPageTitle("Main Menu");
        this.setButtons(options);
    }

    public void setButtons(ArrayList<String> options){
        if(hasButtons()){
            for (Component c : this.contentPanel.getComponents())
                if (c instanceof JButton || c instanceof Box.Filler) {
                    this.contentPanel.remove(c);
                }
        }

        buttons = new ArrayList<>();
        for(String s: options){
            this.buttons.add(new RoundedButton(s, 20));
        }

        Dimension buttonSize = new Dimension(200, 75);
        this.contentPanel.add(Box.createVerticalStrut(10));
        //center align and add
        for(RoundedButton button: buttons){
            button.setFont(new Font("Arial", Font.PLAIN, 20));
            button.setMaximumSize(buttonSize);
            button.setAlignmentX(JComponent.CENTER_ALIGNMENT);
            button.setBackground(Color.decode("#e9a07c"));
            this.contentPanel.add(button);
            this.contentPanel.add(Box.createVerticalStrut(30));
        }
    }

    public void setActionListener(ActionListener listener){
        for(JButton button: buttons){
            button.addActionListener(listener);
        }
    }

    public boolean hasButtons(){
        for(Component c: this.contentPanel.getComponents())
            if(c instanceof JButton){
                return true;
            }
        return false;
    }

    public void changeBinderOption(){
        JButton button = getButton("Create Binder");
        if(button != null){
            button.setText("Manage Binders");
        }
        else{
            button = getButton("Manage Binders");
            if(button != null){
                button.setText("Create Binder");
            }
        }
    }

    public void changeDeckOption(){
        JButton button = getButton("Create Deck");
        if(button != null){
            button.setText("Manage Decks");
        }
        else{
            button = getButton("Manage Decks");
            if(button != null){
                button.setText("Create Deck");
            }
        }
    }

    public JButton getButton(String name){
        for(JButton button: buttons){
            if(button.getText().equals(name))
                return button;
        }
        return null;
    }
}