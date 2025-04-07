package wars;

import java.util.*;
/**
 * Task 2 - provide command line interface
 * 
 * @author A.A.Marczyk
 * @version 16/02/25
 */
public class GameUI
{
    private BATHS myBattles ;
    private Scanner myIn = new Scanner(System.in);
    /** This class provides a command-line interface for the Sea Battles game.
     * It allows players to interact with the game by entering commands through
     * the console to perform various actions such as:
     * <ul>
     *   <li>Viewing the reserve fleet of ships</li>
     *   <li>Viewing the active squadron</li>
     *   <li>Getting details about specific ships</li>
     *   <li>Commissioning ships into active service</li>
     *   <li>Engaging in encounters/battles</li>
     *   <li>Restoring damaged ships</li>
     * </ul>
     * The UI maintains a reference to the core game logic through a SeaBattles instance
     * and handles all user input/output through a Scanner.
     */
    public void doMain()
    {
        int choice;
        System.out.println("Enter admiral's name");
        String name = myIn.nextLine();
        myBattles = new SeaBattles(name, "encountersAM.txt"); // create
        
        choice = 100;
        while (choice != 0 )
        {
            choice = getMenuItem();
            if (choice == 1)
            {
                System.out.println(myBattles.getReserveFleet());
            }
            else if (choice == 2)
            {
                System.out.println(myBattles.getSquadron());
            }
            else if (choice == 3)
            {
                System.out.println("Enter Ship name");
                myIn.nextLine();
                String ref = (myIn.nextLine());
                System.out.println(myBattles.getShipDetails(ref));
            } 
            else if (choice == 4)
            {
                System.out.println("Enter Ship name");
                myIn.nextLine();
                String ref = (myIn.nextLine());
                System.out.println(myBattles.commissionShip(ref));

            }
            else if (choice == 5)
            {
                System.out.println("Available Encounters:");
                System.out.println(myBattles.getAllEncounters());
                System.out.println("Enter encounter number to fight:");
                int encNo = myIn.nextInt();
                myIn.nextLine(); // consume newline
                System.out.println(myBattles.fightEncounter(encNo));
            }
            else if (choice ==6)
            {
                System.out.println("Enter ship name to restore:");
                myIn.nextLine(); // consume newline
                String shipName = myIn.nextLine();
                String shipDetails = myBattles.getShipDetails(shipName);
                myBattles.restoreShip(shipName);
                if (shipDetails.contains("RESTING") && myBattles.isInSquadron(shipName)) {
                    System.out.println("Ship " + shipName + " has been restored to active state");
                }
                else {
                    System.out.println("Ship " + shipName + " is not in the squadron or is not resting");
                }
            }
            else if (choice == 7)

            { // decommission ship
                //write your code here
                System.out.println("Enter Ship name");
                myIn.nextLine();
                String ref = (myIn.nextLine()).trim();
                System.out.println(myBattles.decommissionShip(ref));



            }
            else if (choice==8)
            {
                System.out.println(myBattles.toString());
            }
            else if (choice == 9) // Task 7 only
            {
                System.out.println("Write to file");
                myBattles.saveGame("olenka.dat");
            }
            else if (choice == 10) // Task 7 only
            {
                System.out.println("Recommission from file");
                SeaBattles myBattles2=null;
                myBattles2 = myBattles.loadGame("olenka.dat");
                System.out.println(myBattles2.toString());               
            }  
        }
        System.out.println("Thank-you");
    }
    
    private int getMenuItem()
    {   int choice = 100;  
        System.out.println("Main Menu");
        System.out.println("0. Quit");
        System.out.println("1. List ships in the reserve fleet");
        System.out.println("2. List ships in admirals squadron"); 
        System.out.println("3. View a ship");
        System.out.println("4. Commission a ship into admiral's squadron");
        System.out.println("5. Fight an encounter");
        System.out.println("6. Restore a ship");
        System.out.println("7. Decommission a ship");
        System.out.println("8. View admiral's state");
        System.out.println("9. Save this game");
        System.out.println("10. Restore a game");
       
        
        while (choice < 0 || choice  > 10)
        {
            System.out.println("Enter the number of your choice");
            choice =  myIn.nextInt();
        }
        return choice;        
    } 
    
    public static void main(String[] args)
    {
        GameUI xxx = new GameUI();
        xxx.doMain();
    }
}