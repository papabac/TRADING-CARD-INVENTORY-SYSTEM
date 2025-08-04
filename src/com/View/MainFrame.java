package com.View;
import com.Model.Seller;

import javax.swing.*;
import javax.swing.plaf.BorderUIResource;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * The main frame that holds the main background of the entire system.
 * @author JR Santiago
 * @author Adrian Bacolod
 */
public class MainFrame extends JFrame{
    private JPanel panelNorth;
    private JPanel panelSouth;
    private JPanel buttonPanel;
    private JLabel appTitle;
    private JLabel moneyTitle;
    private JButton backButton;

    /**
     * Creates the main frame.
     */
    public MainFrame(){
        super("CardStack");

        init();
        initTotalMoney();

        setVisible(true);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * Initializes the frame.
     */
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
        appTitle = new JLabel("CardStack");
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

    /**
     * Changes the current page.
     * @param panel the page to be set
     */
    public void setPage(JPanel panel) {
        for(Component c: this.getContentPane().getComponents()){
            if(c != panelNorth && c != panelSouth)
                this.getContentPane().remove(c);
        }
        this.getContentPane().add(panel);
        this.revalidate();
        this.repaint();
    }

    /**
     * Initializes the total money of the user at
     * the bottom right of the screen.
     */
    public void initTotalMoney(){
        moneyTitle = new JLabel("Total Money Amount: $ " + Seller.getTotalMoney());
        moneyTitle.setForeground(Color.WHITE);
        moneyTitle.setFont(new Font("Comic Sans MS", Font.BOLD, 15));

        JPanel moneyPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        moneyPanel.setBackground(Color.decode("#6ba6b3"));
        moneyPanel.add(moneyTitle);

        panelSouth.add(moneyPanel,BorderLayout.EAST);
    }

    /**
     * Updates the displayed amount of money.
     */
    public void updateMoney(){
        moneyTitle.setText("Total Money Amount: $ " + String.format("%.2f", Seller.getTotalMoney()));
    }

    /**
     * Places a back button on the bottom left of the screen.
     */
    public void addBackButton(){
        buttonPanel.add(backButton);
        this.revalidate();
        this.repaint();
    }

    /**
     * Removes the back button.
     */
    public void removeBackButton(){
        buttonPanel.remove(backButton);
        this.revalidate();
        this.repaint();
    }

    /**
     * Sets the <code>ActionListener</code> of the back button.
     * @param listener the listener of the button
     */
    public void setBackButtonActionListener(ActionListener listener){
        for(ActionListener a: backButton.getActionListeners()){
            backButton.removeActionListener(a);
        }
        backButton.addActionListener(listener);
    }
}