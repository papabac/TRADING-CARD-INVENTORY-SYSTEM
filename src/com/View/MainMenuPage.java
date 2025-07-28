package com.View;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 * The main menu page of the card system.
 * @author JR Santiago
 * @author Adrian Bacolod
 */
public class MainMenuPage extends AbstractPage{
    private ArrayList<RoundedButton> buttons;

    /**
     * Creates the main menu page.
     * @param options The set of main menu options
     */
    public MainMenuPage(ArrayList<String> options){
        this.init(options);
    }

    public void init(ArrayList<String> options){
        this.contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        this.setPageTitle("Main Menu");
        this.setButtons(options);
    }

    /**
     * Creates the buttons in the main menu.
     * @param options The options in the main menu
     */
    public void setButtons(ArrayList<String> options){
        if(hasButtons()){ //removes current buttons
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

    /**
     * Sets the action listeners of the buttons.
     * @param listener The action listener to be set
     */
    public void setActionListener(ActionListener listener){
        for(JButton button: buttons){
            button.addActionListener(listener);
        }
    }

    /**
     * Checks if the page has buttons.
     * @return true if the page has buttons, false if not
     */
    public boolean hasButtons(){
        for(Component c: this.contentPanel.getComponents())
            if(c instanceof JButton){
                return true;
            }
        return false;
    }

    /**
     * Changes the "Create Binder" option to
     * "Manage Binders" and vice versa.
     */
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

    /**
     * Changes the "Create Deck" option to
     * "Manage Decks" and vice versa.
     */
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

    /**
     * Gets a button in the main menu.
     * @param name The text inside the button
     * @return A button in the main menu
     */
    public JButton getButton(String name){
        for(JButton button: buttons){
            if(button.getText().equals(name))
                return button;
        }
        return null;
    }
}