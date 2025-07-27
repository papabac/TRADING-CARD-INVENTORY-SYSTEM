package com.View;

import javax.swing.*;
import java.awt.*;

public abstract class AbstractPage extends JPanel {
    protected JLabel pageTitle;
    protected JPanel contentPanel;

    public AbstractPage(){
        initializeLayout();
    }

    private void initializeLayout() {
        // Use BoxLayout for vertical arrangement
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // Initialize content panel (for subclasses to add components)
        contentPanel = new JPanel();
        contentPanel.setAlignmentX(CENTER_ALIGNMENT);
    }

    public void setPageTitle(String title) {
        if (pageTitle != null) {
            this.remove(pageTitle);
        }
        pageTitle = new JLabel(title);
        pageTitle.setAlignmentX(JComponent.CENTER_ALIGNMENT);
        pageTitle.setFont(new Font("Verdana", Font.BOLD, 27));

        // Add title at the top
        this.add(Box.createVerticalStrut(10));
        this.add(pageTitle);
        this.add(Box.createVerticalStrut(20)); // Extra space after title

        // Add content panel
        this.add(contentPanel);
    }

    public void changePageTitle(String title){
        pageTitle.setText(title);
    }
}
