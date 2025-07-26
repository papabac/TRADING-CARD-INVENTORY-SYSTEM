package com.View;

import javax.swing.*;
import java.awt.*;

public class AddCardsPage extends AbstractPage {

    private JPanel inputCardPanel = new JPanel(new BorderLayout());
    private JTextField inputCardName = new JTextField();

    public AddCardsPage(){
        this.init();
    }

    public void init(){
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setPageTitle("Add Card");
        //createInputCardName();

    }

    public void createInputCardName(){
    }


}