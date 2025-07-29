package com.View.Binder;

import com.Model.Binder;
import com.View.AbstractPage;
import com.View.RoundedButton;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class SellBinderPage extends ViewBinderCardsPage {
    JButton btnCancel;
    private ActionListener listener;



    public SellBinderPage(Binder binder, String binderName){
        super(binder);
        this.init();
    }

    public void init(){
        this.removeUnneededBtn();
        btnOption.setText("Sell");
        btnCancel = new RoundedButton("Cancel", 10);
        btnCancel.setFont(new Font("Arial", Font.BOLD, 15));

        btnOption.setActionCommand("Sell");
        btnCancel.setActionCommand("Cancel");

        btnOption.addActionListener(listener);
        btnCancel.addActionListener(listener);

        btnOption.addActionListener(e -> {
            if (listener != null) {
                listener.actionPerformed(e);
            }
        });

        btnCancel.addActionListener(e -> {
            if (listener != null) {
                listener.actionPerformed(e);
            }
        });

        btnOptionPanel.add(btnCancel);
    }

    public void removeUnneededBtn(){
        for(Component c: viewPanel.getComponents()){
            if(c instanceof JPanel){
                for(Component d: ((JPanel) c).getComponents()){
                    if(d instanceof JPanel){
                        for(Component e: ((JPanel) d).getComponents()){
                            if(e instanceof JButton){
                                if(((JButton) e).getText().equals("Remove") ||
                                   ((JButton) e).getText().equals("View")){
                                    ((JPanel) d).remove(e);
                                }
                            }
                        }
                    }
                }
            }
        }
        for(Component c: this.btnOptionPanel.getComponents()){
            if(c instanceof JButton){
                if(((JButton) c).getText().equals("Set Price")){
                    btnOptionPanel.remove(c);
                }
            }
        }
    }

    public void setSellActionListener(ActionListener listener){
        this.listener = listener;
    }
}

