package com.View;

import javax.swing.*;
import java.awt.*;

/**
 * The absract page that holds the
 * properties of all pages in the system.
 * @author JR Santiago
 * @author Adrian Bacolod
 */
public abstract class AbstractPage extends JPanel {
    protected JLabel pageTitle;
    protected JPanel contentPanel;

    /**
     * Creates the page
     */
    public AbstractPage(){
        initializeLayout();
    }

    /**
     * Initializes the page
     */
    private void initializeLayout() {
        // Use BoxLayout for vertical arrangement
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // Initialize content panel (for subclasses to add components)
        contentPanel = new JPanel();
        contentPanel.setAlignmentX(CENTER_ALIGNMENT);
    }

    /**
     * Sets the title of the page
     * @param title the title of the page
     */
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
        this.add(Box.createVerticalStrut(10)); // Extra space after title

        // Add content panel
        this.add(contentPanel);
    }
}
