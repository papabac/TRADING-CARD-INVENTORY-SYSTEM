package com.View;
import javax.swing.*;
import java.awt.*;

public class BackgroundGUI extends JFrame{
    private JPanel panelNorth;
    private JPanel panelSouth;
    private JLabel appTitle;
    private JLabel pageTitle;

    public BackgroundGUI(){
        super("Card Manager");

        setVisible(true);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void init(){
        setLayout(new BorderLayout());
        setSize(550, 625);

        this.getContentPane().setBackground(Color.decode("#FFFDD0"));

        //NORTH PANEL
        panelNorth = new JPanel();
        panelNorth.setLayout(new FlowLayout());
        panelNorth.setBackground(Color.decode("#001380"));
        panelNorth.setPreferredSize(new Dimension(0, 60));

        //Title
        appTitle = new JLabel("Card Manager");
        appTitle.setForeground(Color.WHITE);
        appTitle.setFont(new Font("Comic Sans MS", Font.BOLD, 30));
        panelNorth.add(appTitle);

        this.add(panelNorth, BorderLayout.NORTH);

        //SOUTH PANEL
        panelSouth = new JPanel();
        panelSouth.setLayout(new FlowLayout());
        panelSouth.setBackground(Color.decode("#a1aaff"));
        panelSouth.setPreferredSize(new Dimension(0, 60));

        this.add(panelSouth, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
    }

    public void setPageTitle(JPanel panel, String title){
        this.pageTitle = new JLabel(title);
        pageTitle.setAlignmentX(JComponent.CENTER_ALIGNMENT);
        pageTitle.setFont(new Font("Verdana", Font.BOLD, 15));

        panel.add(Box.createVerticalStrut(10));
        panel.add(pageTitle);
    }
}

