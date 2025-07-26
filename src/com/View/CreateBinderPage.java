package com.View;

import javax.swing.*;

public class CreateBinderPage extends AbstractPage{
    public CreateBinderPage(){
        this.init();
    }

    public void init(){
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setPageTitle("Create Binder");
    }
}
