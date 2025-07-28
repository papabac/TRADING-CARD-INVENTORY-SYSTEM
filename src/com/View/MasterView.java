package com.View;

/**
 * The class that houses the main frame of the system.
 * @author JR Santiago
 */
public class MasterView {
    private MainFrame frame;

    /**
     * Creates the Master View.
     */
    public MasterView(){
        frame = new MainFrame();
    }

    /**
     * Gets the main frame.
     * @return The main frame
     */
    public MainFrame getFrame(){
        return frame;
    }
}
