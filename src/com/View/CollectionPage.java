package com.View;

import javax.swing.*;

public class CollectionPage extends BasicPage{
    JPanel panelCenter;

    public CollectionPage(){
        super();
        this.init();
    }

    public void init(){
        super.init();
        panelCenter = new JPanel();
        panelCenter.setLayout(new BoxLayout(panelCenter, BoxLayout.Y_AXIS));

        //PAGE TITLE
        this.setPageTitle(panelCenter, "Manage Cards");
    }
}
