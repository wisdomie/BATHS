package wars;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;

/**
 * Provide a GUI interface for the game
 * 
 * @author A.A.Marczyk
 * @version 20/02/12
 */
public class GameGUI 
{
    private BATHS gp = new SeaBattles("Fred");
    private JFrame myFrame = new JFrame("Game GUI");
    private Container contentPane = myFrame.getContentPane();
    private JTextArea listing = new JTextArea();
    private JLabel codeLabel = new JLabel ();
    private JButton fightBtn = new JButton("Fight Encounter");
    private JButton viewBtn = new JButton("View State");
    private JButton clearBtn = new JButton("Clear");
    private JButton quitBtn = new JButton("Quit");
    private JPanel eastPanel = new JPanel();
    private JButton View = new JButton("Quit");
    private JButton viewState = new JButton("View State");
    private JButton fight = new JButton("Fight");
    
    /**
     * Constructor for the GameGUI class.
     */
    public GameGUI()
    {
        for (String shipName: gp.getReserveFleet().split("\n")){
            if (!shipName.trim().isEmpty()){
                gp.commissionShip(shipName.trim());
            }
        }
        
        makeFrame();
        makeMenuBar(myFrame);
    }
    

    /**
     * Create the Swing frame and its content.
     */
    private void makeFrame()
    {    
        myFrame.setLayout(new BorderLayout());
        myFrame.add(listing,BorderLayout.CENTER);
        listing.setVisible(false);
        contentPane.add(eastPanel, BorderLayout.EAST);
        // set panel layout and add components
        eastPanel.setLayout(new GridLayout(4,1));

        
        clearBtn.addActionListener(new ClearHandler());
        eastPanel.add(quitBtn);
        eastPanel.add(clearBtn);
        eastPanel.add(viewState);
        eastPanel.add(fight);
        
        clearBtn.setVisible(true);
        quitBtn.setVisible(true);
        viewState.setVisible(true);
        fight.setVisible(true);
      
        //viewState
        viewState.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e)
            {
                listing.setText(gp.toString());
                listing.setVisible(true);
            }}
        );
        
        //fight
        fight.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e)
            {
                String input = JOptionPane.showInputDialog(myFrame, "Enter encounter number: ");
                if (input != null && !input.trim().isEmpty()){
                    try{
                        int encounterNumber = Integer.parseInt(input.trim());
                        String result = gp.fightEncounter(encounterNumber);
                        listing.setText(result);
                        listing.setVisible(true);
                        if (gp.isDefeated()){
                            JOptionPane.showMessageDialog(myFrame, "defeated");
                        }
                    }
                    catch(NumberFormatException ex)
                    {
                        JOptionPane.showMessageDialog(myFrame, "Enter valid encunter number");
                    }
            }
                else
                    JOptionPane.showMessageDialog(myFrame, "Encounter unavailable");
            }
        });
        
        // building is done - arrange the components and show       
        
        myFrame.pack();
        myFrame.setVisible(true);
        
        
    }
    
    /**
     * Create the main frame's menu bar.
     */
    private void makeMenuBar(JFrame frame)
    {
        JMenuBar menubar = new JMenuBar();
        frame.setJMenuBar(menubar);
        
        // create the File menu
        JMenu fileMenu = new JMenu("Ships");
        menubar.add(fileMenu);
        
        JMenuItem listShipItem = new JMenuItem("List reserve Ships");
        listShipItem.addActionListener(new ListFleetHandler());
        fileMenu.add(listShipItem);
        
        JMenuItem decommission = new JMenuItem("De-ommission Ship");
        decommission.addActionListener(new DecommissionHandler());
        fileMenu.add(decommission);
        
        JMenuItem commission = new JMenuItem("Commission Ship");
        commission.addActionListener(new CommissionHandler());
        fileMenu.add(commission);
        
        JMenuItem listSquadron = new JMenuItem("List Squadron");
        listSquadron.addActionListener(new ListSquadronHandler());
        fileMenu.add(listSquadron);
        
        JMenuItem viewShip = new JMenuItem("View Ship");
        viewShip.addActionListener(new ViewShipHandler());
        fileMenu.add(viewShip);
        
    }

    /**
     * Handles the view ship action.
     */
    private class ViewShipHandler implements ActionListener
    {
        public void actionPerformed(ActionEvent e) 
        {
            String result;
            String inputValue = JOptionPane.showInputDialog("Enter Ship name: ");
            
            result = gp.getShipDetails(inputValue);
            
            JOptionPane.showMessageDialog(myFrame, result);
        }
    }

    /**
     * Handles the commission ship action.
     */
    private class CommissionHandler implements ActionListener
    {
        public void actionPerformed(ActionEvent e) 
        { 
            /*
            String result = "";
            String inputValue = JOptionPane.showInputDialog("Enter Ship name: ");
            
            
            if(gp.isInSquadron(inputValue)) 
            {
                gp.commissionShip(inputValue);
                result = inputValue + " is commissioned";
            }
            else
            {
                result = inputValue + " not in fleet";
            }
            JOptionPane.showMessageDialog(myFrame,result);  
            */
            
            String inputValue = JOptionPane.showInputDialog("Enter ship name: ");
            String result;
            
            if (gp.isInSquadron(inputValue.trim())){
                result = inputValue + " is already commissioned";
            }
            else if (gp.getReserveFleet().contains(inputValue.trim())){
                gp.commissionShip(inputValue.trim());
                result = inputValue + " has been commissioned";
            }
            else {
                result = inputValue + " not found in reserve fleet";
            }
            JOptionPane.showMessageDialog(myFrame,result);
        }
    }

    /**
     * Handles the list fleet action.
     */
    private class ListFleetHandler implements ActionListener
    {
        public void actionPerformed(ActionEvent e) 
        { 
            listing.setVisible(true);
            String xx = gp.getReserveFleet();
            listing.setText(xx);
            
        }
    }

    /**
     * Handles the list squadron action.
     */
    private class ListSquadronHandler implements ActionListener
    {
        public void actionPerformed(ActionEvent e) 
        { 
            listing.setVisible(true);
            String xx = gp.getSquadron();
            listing.setText(xx);
            
        }
    }
    
    /**
     * Handles the clear button action.
     */
    private class ClearHandler implements ActionListener
    {
        public void actionPerformed(ActionEvent e) 
        { 
            listing.setText("");
            listing.setVisible(false);            
        }
    }


    /**
     * Handles the decommission ship action.
     */
    private class DecommissionHandler implements ActionListener
    {
        public void actionPerformed(ActionEvent e) 
        { 
            String result = "";
            String inputValue = JOptionPane.showInputDialog("Enter Ship name: ");
            
            if(gp.isInSquadron(inputValue)) 
            {
                gp.decommissionShip(inputValue);
                result = inputValue + " is decommissioned";
            }
            else
            {
                result = inputValue + " not in fleet";
            }
            JOptionPane.showMessageDialog(myFrame,result);    
        }
    }
    
    /**
     * Handles the clear button action.
     */
    private class ClearButtonHandler implements ActionListener
    {
        public void actionPerformed(ActionEvent e) 
        {            
            listing.setVisible(false);
            clearBtn.setVisible(false);
        }
    }
    public static void main(String[] args)
    {
        GameGUI xxx = new GameGUI();
        //xxx.makeFrame();
    }
}
   
