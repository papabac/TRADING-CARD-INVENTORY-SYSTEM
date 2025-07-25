package com.View;

import javax.swing.*;

public class AddCardsPage extends BasicPage{
    JPanel panelCenter;

    public AddCardsPage(){
        super();
        this.init();
    }

    public void init(){
        super.init();
        panelCenter = new JPanel();
        panelCenter.setLayout(new BoxLayout(panelCenter, BoxLayout.Y_AXIS));

        //PAGE TITLE
        this.setPageTitle(panelCenter, "Add Cards");

        this.add(panelCenter);
    }
}