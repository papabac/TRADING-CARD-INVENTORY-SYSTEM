package com.View;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MainMenuPage extends BackgroundGUI{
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
            //button.setBorder(BorderFactory.);
            this.panelCenter.add(button);
            this.panelCenter.add(Box.createVerticalStrut(30));
        }
    }

    public boolean hasButtons(JPanel panel){
        for(Component c: panel.getComponents())
            if(c instanceof JButton)
                return true;
        return false;
    }
}