package com.View;

import javax.swing.*;
import java.awt.*;

/**
 * A type of <code>JButton</code> with rounded corners.
 * @author JR Santiago
 */
public class RoundedButton extends JButton{
    private int radius;

    /**
     * Creates a Rounded Button.
     * @param label The text inside the button
     * @param radius The radius of the rounded corners
     */
    public RoundedButton(String label, int radius) {
        super(label);
        this.radius = radius;
        setOpaque(false); // Needed for transparency
        setFocusPainted(false);
        setContentAreaFilled(false); // Prevent default filling
        setBackground(Color.decode("#e9a07c"));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    /**
     * Changes the look of the button
     * @param g the <code>Graphics</code> object to protect
     */
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        // Anti-aliasing for smooth corners
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Background
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

        super.paintComponent(g);
        g2.dispose();
    }

    /**
     * Rounds the corners of the button
     * @param g the <code>Graphics</code> context in which to paint
     */
    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(Color.GRAY);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
        g2.dispose();
    }
}