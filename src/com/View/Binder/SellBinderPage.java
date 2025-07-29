package com.View.Binder;

import com.Model.Binder;
import com.View.AbstractPage;
import com.View.RoundedButton;

import javax.swing.*;
import java.awt.*;

public class SellBinderPage extends ViewBinderCardsPage {
    JButton btnCancel;


    public SellBinderPage(Binder binder, String binderName){
        super(binder);
        this.init();
    }

    public void init(){
        this.removeUnneededBtn();
        btnOption.setText("Sell");
        btnCancel = new RoundedButton("Cancel", 10);
        btnCancel.setFont(new Font("Arial", Font.BOLD, 15));

        btnOptionPanel.add(btnCancel);
    }

    public void removeUnneededBtn(){
        for(Component c: viewPanel.getComponents()){
            if(c instanceof JPanel){
                for(Component d: ((JPanel) c).getComponents()){
                    if(d instanceof JPanel){
                        for(Component e: ((JPanel) d).getComponents()){
                            if(e instanceof JButton){
                                if(((JButton) e).getText().equals("Remove")){
                                    ((JPanel) d).remove(e);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

