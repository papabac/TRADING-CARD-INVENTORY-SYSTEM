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

        // Add some padding around the edges
        this.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Initialize content panel (for subclasses to add components)
        contentPanel = new JPanel();
       //contentPanel.setLayout(new BorderLayout());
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

        // Add flexible space at bottom to push content up
        this.add(Box.createVerticalGlue());
    }
}
