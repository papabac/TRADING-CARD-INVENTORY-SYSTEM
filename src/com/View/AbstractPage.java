package com.View;

import javax.swing.*;
import java.awt.*;

public abstract class AbstractPage extends JPanel {
    protected JLabel pageTitle;

    public void setPageTitle(String title){
        this.pageTitle = new JLabel(title);
        pageTitle.setAlignmentX(JComponent.CENTER_ALIGNMENT);
        pageTitle.setFont(new Font("Verdana", Font.BOLD, 27));

        this.add(Box.createVerticalStrut(10));
        this.add(pageTitle);
    }
}
