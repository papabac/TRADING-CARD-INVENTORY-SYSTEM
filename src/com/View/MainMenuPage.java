package com.View;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class MainMenuPage extends BasicPage {
    private JPanel panelCenter;
    private ArrayList<RoundedButton> buttons;

    public MainMenuPage(ArrayList<String> options){
        super();
        this.init(options);
    }

    public void init(ArrayList<String> options){
        super.init();

        panelCenter = new JPanel();
        panelCenter.setLayout(new BoxLayout(panelCenter, BoxLayout.Y_AXIS));

        //PAGE TITLE
        this.setPageTitle(panelCenter, "Main Menu");

        //BUTTONS
        this.setButtons(options);

        this.add(panelCenter);
    }

    public void setButtons(ArrayList<String> options){
        if(hasButtons(panelCenter)){
            for (Component c : panelCenter.getComponents())
                if (c instanceof JButton || c instanceof Box.Filler)
                    panelCenter.remove(c);
        }

        buttons = new ArrayList<>();
        for(String s: options){
            this.buttons.add(new RoundedButton(s, 20));
        }

        Dimension buttonSize = new Dimension(200, 75);
        this.panelCenter.add(Box.createVerticalStrut(35));
        //center align and add
        for(RoundedButton button: buttons){
            button.setFont(new Font("Arial", Font.PLAIN, 20));
            button.setMaximumSize(buttonSize);
            button.setAlignmentX(JComponent.CENTER_ALIGNMENT);
            button.setBackground(Color.decode("#e9a07c"));
            this.panelCenter.add(button);
            this.panelCenter.add(Box.createVerticalStrut(30));
        }
    }

    public void setActionListener(ActionListener listener){
        for(JButton button: buttons){
            button.addActionListener(listener);
        }
    }

    public boolean hasButtons(JPanel panel){
        for(Component c: panel.getComponents())
            if(c instanceof JButton)
                return true;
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