package com.View;

import javax.swing.*;
import java.awt.*;

public class CollectionPage extends AbstractPage {
    private JLabel pageTitle;

    public CollectionPage(){
        this.init();
    }

    public void init(){
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setPageTitle("Manage Cards");
    }
}
