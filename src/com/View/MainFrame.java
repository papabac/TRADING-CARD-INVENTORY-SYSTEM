package com.View;
import javax.swing.*;
import javax.swing.plaf.BorderUIResource;
import java.awt.*;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame{
    private JPanel panelNorth;
    private JPanel panelSouth;
    private JPanel buttonPanel;
    private JLabel appTitle;
    private JLabel moneyTitle;
    private JButton backButton;

    public MainFrame(){
        super("Card Manager");

        init();
        totalMoney();

        setVisible(true);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void init(){
        setLayout(new BorderLayout());
        setSize(550, 625);
        this.getContentPane().setBackground(Color.decode("#ffe3cb"));

        //NORTH PANEL
        panelNorth = new JPanel();
        panelNorth.setLayout(new FlowLayout());
        panelNorth.setBackground(Color.decode("#6ba6b3"));
        panelNorth.setPreferredSize(new Dimension(0, 60));

        //Title
        appTitle = new JLabel("Card Manager");
        appTitle.setForeground(Color.WHITE);
        appTitle.setFont(new Font("Comic Sans MS", Font.BOLD, 30));
        panelNorth.add(appTitle);

        this.add(panelNorth, BorderLayout.NORTH);

        //SOUTH PANEL
        panelSouth = new JPanel();
        panelSouth.setLayout(new BorderLayout());
        panelSouth.setBackground(Color.decode("#6ba6b3"));
        panelSouth.setPreferredSize(new Dimension(0, 60));

        this.add(panelSouth, BorderLayout.SOUTH);

        //BACK BUTTON PANEL
        buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setBackground(Color.decode("#6ba6b3"));
        panelSouth.add(buttonPanel);
        backButton = new RoundedButton("Back", 10);
        addBackButton();
    }

    public void setPage(JPanel panel) {
        for(Component c: this.getContentPane().getComponents()){
            if(c != panelNorth && c != panelSouth)
                this.getContentPane().remove(c);
        }
        this.getContentPane().add(panel);
        this.revalidate();
        this.repaint();
    }

    public void totalMoney(){
        moneyTitle = new JLabel("Total Money Amount: $ 0.00");
        moneyTitle.setForeground(Color.WHITE);
        moneyTitle.setFont(new Font("Comic Sans MS", Font.BOLD, 15));

        JPanel moneyPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        moneyPanel.setBackground(Color.decode("#6ba6b3"));
        moneyPanel.add(moneyTitle);

        panelSouth.add(moneyPanel,BorderLayout.EAST);
    }

    public void updateMoney(double money){
        moneyTitle.setText("Total Money Amount: $ " + String.format("%.2f", money));
    }

    public void addBackButton(){
        buttonPanel.add(backButton);
        this.revalidate();
        this.repaint();
    }

    public void removeBackButton(){
        buttonPanel.remove(backButton);
        this.revalidate();
        this.repaint();
    }

    public void setBackButtonActionListener(ActionListener listener){
        backButton.addActionListener(listener);
    }
}