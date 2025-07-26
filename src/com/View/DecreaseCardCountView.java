package com.View;

import javax.swing.*;
import java.awt.*;

public class DecreaseCardCountView extends AbstractPage{
    private JPanel viewCardPanel;

    public DecreaseCardCountView(){
        this.init();
    }

    public void init() {
        // Set layout for content panel
        this.contentPanel.setLayout(new BorderLayout());
        this.setPageTitle("Decrease Card Count");

        // Create the panel that will hold cards
        viewCardPanel = new JPanel();
        viewCardPanel.setLayout(new BoxLayout(viewCardPanel, BoxLayout.Y_AXIS));
        contentPanel.add(viewCardPanel);
        viewCardPanel.setAlignmentX(CENTER_ALIGNMENT);

    }
}
