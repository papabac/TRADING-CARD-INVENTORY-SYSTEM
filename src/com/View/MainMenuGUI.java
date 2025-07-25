package com.View;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MainMenuGUI extends BackgroundGUI{
    private JPanel panelCenter;
    private ArrayList<JButton> buttons;

    public MainMenuGUI(ArrayList<String> options){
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
        for(Component c: panelCenter.getComponents()){
            if(c instanceof JButton || c instanceof Box.Filler){
                panelCenter.remove(c);
            }
        }

        buttons = new ArrayList<>();
        for(String s: options){
            this.buttons.add(new JButton(s));
        }

        this.panelCenter.add(Box.createVerticalStrut(30));
        //center align and add
        for(JButton button: buttons){
            button.setAlignmentX(JComponent.CENTER_ALIGNMENT);
            this.panelCenter.add(button);
            this.panelCenter.add(Box.createVerticalStrut(15));
        }
    }


}

