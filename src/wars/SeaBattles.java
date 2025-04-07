package wars;

import java.io.*;
import java.util.*;
/**
 * This class implements the behaviour expected from the BATHS
 system as required for 5COM2007 Cwk1B BATHS - Feb 2025
 * 
 * @author A.A.Marczyk 
 * @version 16/02/25
 */

public class SeaBattles implements BATHS 
{
    // may have one HashMap and select on stat
    private HashMap<String, Ship> squadron = new LinkedHashMap<>();
    private HashMap<String, Ship> ships = new LinkedHashMap<>();
    private HashMap<Integer, Encounter> encounters = new HashMap<>();
    private HashMap<String, Ship> reserveFleet = new HashMap<>();
    private String admiral;
    private double warChest;


//**************** BATHS ************************** 
    /** Constructor requires the name of the admiral
     * @param adm the name of the admiral
     */  
    public SeaBattles(String adm) //new game
    {
        this.admiral = adm;
        this.warChest = 1000;
        setupShips();
        try {
            readEncounters("encountersAM.txt");
        } catch (FileNotFoundException e) {
            System.out.println("Debug: Encounters file not found");
        }
        // setupEncounters();
    }
    
    /** Constructor requires the name of the admiral and the
     * name of the file storing encounters
     * @param admir the name of the admiral
     * @param filename name of file storing encounters
     */  
    public SeaBattles(String admir, String filename)  //Task 3 resume game
    {
        this.admiral = admir;
        this.warChest = 1000;
        setupShips();
        setupEncounters();
        // uncomment for testing Task 
        // readEncounters(filename);
    }
    
    
    /**Returns a String representation of the state of the game,including the name of the 
     * admiral, state of the warChest,whether defeated or not, and the ships currently in 
     * the squadron,(or, "No ships" if squadron is empty), ships in the reserve fleet
     * @return a String representation of the state of the game,including the name of the 
     * admiral, state of the warChest,whether defeated or not, and the ships currently in 
     * the squadron,(or, "No ships" if squadron is empty), ships in the reserve fleet
     **/
    public String toString()
    {
        return "Admiral: " + admiral + "\n" +
                "War Chest: " + warChest + "\n" +
                "Defeated: " + (isDefeated() ? "is Defeated" : "Is OK") + "\n" +
                "Squadron: " + getSquadron() + "\n" +
                "Reserve Fleet: " + getReserveFleet() + "\n" +
                "Sunk Ships: " + getSunkShips() + "\n" +
                "All Ships: " + getAllShips() + "\n";
    }
    
    
    /** returns true if War Chest <=0 and the admiral's squadron has no ships which 
     * can be retired. 
     * @returns true if War Chest <=0 and the admiral's fleet has no ships 
     * which can be retired. 
     */
    public boolean isDefeated()
    {
        return warChest <= 0 && getSquadron().equals("No ships commissioned");
    }
    
    /** returns the amount of money in the War Chest
     * @returns the amount of money in the War Chest
     */
    public double getWarChest()
    {
        return warChest;
    }
    
    
    /**Returns a String representation of all ships in the reserve fleet
     * @return a String representation of all ships in the reserve fleet
     **/
    public String getReserveFleet()
    {   //assumes reserves is a Hashmap
        StringBuilder allReserveFleet = new StringBuilder();
        for (Ship ship : reserveFleet.values()) {
            allReserveFleet.append(ship.toString()).append("\n");
        }
        return allReserveFleet.toString();
    }
    
    /**Returns a String representation of the ships in the admiral's squadron
     * or the message "No ships commissioned"
     * @return a String representation of the ships in the admiral's fleet
     **/
    public String getSquadron()
    {
        //assumes squadron is a Hashmap
        if (squadron.isEmpty()) {
            return "No ships commissioned";
        } else {
            return squadron.values().toString();
        }
    }
    
    /**Returns a String representation of the ships sunk (or "no ships sunk yet")
     * @return a String representation of the ships sunk
     **/
    public String getSunkShips()
    {
       // outputs string of all ships with sunk enum
        StringBuilder sunkShips = new StringBuilder();
        for (Ship ship : ships.values()) {
            if (ship.getShipState() == ShipState.SUNK) {
                sunkShips.append(ship.toString()).append("\n");
            }
        }
        return sunkShips.length() > 0 ? sunkShips.toString() : "No ships sunk yet";
    }
    
    /**Returns a String representation of the all ships in the game
     * including their status
     * @return a String representation of the ships in the game
     **/
    public String getAllShips()
    {
        StringBuilder allShips = new StringBuilder();
        for (Ship ship : reserveFleet.values()) {
            allShips.append(ship.toString()).append("\n");
        }
        for (Ship ship : squadron.values()) {
            allShips.append(ship.toString()).append("\n");
        }
        return allShips.toString();
    }
    
    
    /** Returns details of any ship with the given name
     * @return details of any ship with the given name
     **/
    public String getShipDetails(String nme)
    {
        Ship ship = reserveFleet.get(nme);
        if (ship != null) {
            return ship.toString();
        } else {
            return "Ship not found";
        }
    }     
 
    // ***************** Fleet Ships ************************   
    /** Allows a ship to be commissioned to the admiral's squadron, if there 
     * is enough money in the War Chest for the commission fee.The ship's 
     * state is set to "active"
     * @param nme represents the name of the ship
     * @return "Ship commissioned" if ship is commissioned, "Not found" if 
     * ship not found, "Not available" if ship is not in the reserve fleet, "Not 
     * enough money" if not enough money in the warChest
     **/        
    public String commissionShip(String nme)
    {
        //check if the ship exists at all
        if (!ships.containsKey(nme)) {
            return "Not found";
        }
        
        // check if it's in the reserve fleet
        Ship ship = reserveFleet.get(nme);
        if (ship == null) {
            return "Not available";
        }
        
        // check if we can afford it
        double newWarChest = warChest;
        if (newWarChest >= ship.getCommissionFee()) {
            newWarChest = newWarChest - ship.getCommissionFee();
            warChest = newWarChest;
            squadron.put(nme, ship);
            reserveFleet.remove(nme);
            ship.setShipState(ShipState.ACTIVE);
            return "Ship commissioned";
        } else {
            return "Not enough money";
        }
    }
        
    /** Returns true if the ship with the name is in the admiral's squadron, false otherwise.
     * @param nme is the name of the ship
     * @return returns true if the ship with the name is in the admiral's squadron, false otherwise.
     **/
    public boolean isInSquadron(String nme)
    {
        return squadron.containsKey(nme);
    }
    
    /** Decommissions a ship from the squadron to the reserve fleet (if they are in the squadron)
     * pre-condition: isInSquadron(nme)
     * @param nme is the name of the ship
     * @return true if ship decommissioned, else false
     **/
    public boolean decommissionShip(String nme)
    {
        Ship ship = ships.get(nme);
        // if ship is sunk
        if (ship == null) {
            return false;
        } else if (ship.getShipState() == ShipState.SUNK) {
            return false;
        } else if (isInSquadron(nme) == true)
        {
            warChest += (ship.getCommissionFee() / 2);
            reserveFleet.put(nme, ship);
            squadron.remove(nme, ship);
            return true;
        }
        else
        {
            return false;
            }
    }
    
  
    /**Restores a ship to the squadron by setting their state to ACTIVE 
     * @param ref the name of the ship to be restored
     */
    public void restoreShip(String ref)
    {
        Ship ship = ships.get(ref);
        // if ship is sunk ignore
        if (ship == null) {
            return;
        } else if (ship.getShipState() == ShipState.RESTING) {
            // restore ship to active
            ship.setShipState(ShipState.ACTIVE);
            // add ship to squadron
            squadron.put(ref, ship);
            // remove ship from reserve fleet
            reserveFleet.remove(ref);
        }
    }
    
//**********************Encounters************************* 
    /** returns true if the number represents a encounter
     * @param num is the reference number of the encounter
     * @returns true if the reference number represents a encounter, else false
     **/
     public boolean isEncounter(int num)
     {
         return encounters.containsKey(num);
     }
     
     
/** Retrieves the encounter represented by the encounter 
      * number.Finds a ship from the fleet which can fight the 
      * encounter.The results of fighting an encounter will be 
      * one of the following: 
      * 0-Encounter won by...(ship reference and name)-add prize money to War v
      * Chest and set ship's state to RESTING,  
      * 1-Encounter lost as no ship available - deduct prize from the War Chest,v
      * 2-Encounter lost on battle skill and (ship name) sunk" - deduct prize 
      * from War Chest and set ship state to SUNK.
      * If an encounter is lost and admiral is completely defeated because there 
      * are no ships to decommission,add "You have been defeated " to message, 
      * -1 No such encounter
      * Ensure that the state of the war chest is also included in the return message. **do this later**
      * @param encNo is the number of the encounter
      * @return a String showing the result of fighting the encounter 
      */ 
    public String fightEncounter(int encNo)
    {
        Encounter encounter = encounters.get(encNo);
        if (encounter == null) {
            return "No such encounter";
        }
        int ebattleskill = encounter.getBattleSkill();
        for (Ship ship : squadron.values()) { // iterate through squadron
            if (ship.canFightEncounter(encounter.getEncounterType())) { // if ship can fight encounter
                if (ship.getBattleSkill() >= ebattleskill) { // if ship battle skill is greater than or equal to encounter battle skill
                    return handleEncounter(ship, encounter, 0);
                }
            }         
        }
        // pick first ship in squadron to fight encounter
        if (wouldBeDefeated(encNo)) {
            return handleEncounter(null, encounter, 3);
        }
        for (Ship ship : squadron.values()) {
            if (ship.canFightEncounter(encounter.getEncounterType())) {
                return handleEncounter(ship, encounter, 2);
            }
        }
        return handleEncounter(null, encounter, 1);
    }

    /**
     * Handles the outcome of an encounter.
     * @param ship The ship involved in the encounter
     * @param encounter The encounter details
     * @param result The result code of the encounter
     * @return A string describing the outcome of the encounter
     */
    public String handleEncounter(Ship ship, Encounter encounter, int result) {
        switch (result) {
            case 0:
                warChest += encounter.getPrize();
                ship.setShipState(ShipState.RESTING);
                // remove ship from squadron
                squadron.remove(ship.getName());
                // add ship to reserve fleet
                return "Encounter won by " + ship.getName() + " (" + ship.getName() + "). War Chest: " + warChest;
            case 1:
                warChest -= encounter.getPrize();
                return "Encounter lost as no ship available. War Chest: " + warChest;
            case 2:
                warChest -= encounter.getPrize();
                ship.setShipState(ShipState.SUNK);
                squadron.remove(ship.getName());
                if (isDefeated()) {
                    return "You have been defeated - no ship available. War Chest: " + warChest;
                }
                return "Encounter lost on battle skill and " + ship.getName() + " (" + ship.getName() + ") sunk. War Chest: " + warChest;
            case 3:
                warChest -= encounter.getPrize();
                return "You have been defeated - no ship available. War Chest: " + warChest;
            default:
                return "Invalid result code";
        }   
    }

    /** Provides a String representation of an encounter given by 
     * the encounter number
     * @param num the number of the encounter
     * @return returns a String representation of a encounter given by 
     * the encounter number
     **/
    public String getEncounter(int num)
    {
        return encounters.get(num).toString();
    }
    
    /** Provides a String representation of all encounters 
     * @return returns a String representation of all encounters
     **/
    public String getAllEncounters()
    {
        return encounters.values().toString();
    }
    
    /**
     * Checks if the admiral would be defeated after an encounter.
     * @param encNo The number of the encounter, which is needed for the prize calculation.
     * @return true if the admiral would be defeated, false otherwise
     */
    public boolean wouldBeDefeated(int encNo) {
        double newWarChest = warChest - encounters.get(encNo).getPrize();
        return newWarChest <= 0 && getSquadron().equals("No ships commissioned");
    }
    

    //****************** private methods for Task 4 functionality*******************
    //*******************************************************************************
     private void setupShips()
     {
        // (Key(name), boat type, name, captain, battle skill
        // Frigate(cannons, hasPinnace)
        // ManOwar(cannonDecks, marines)
        // Sloop(commission fee, hasDoctor)
       ships.put("Victory", new ManOWar("Victory", "Alan Aikin", 3, 3, 30));
       ships.put("Sophie", new Frigate("Sophie", "Ben Baggins", 8, 16, true));
       ships.put("Endeavour", new ManOWar("Endeavour", "Col Cannon", 4, 2, 20));
       ships.put("Arrow", new Sloop("Arrow", "Dan Dare", 5, 150, true));
       ships.put("Belerophon", new ManOWar("Belerophon", "Ed Evans", 5, 3, 50));
       ships.put("Surprise", new Frigate("Surprise", "Fred Fox", 6, 10, false));
       ships.put("Jupiter", new Frigate("Jupiter", "Gil Gamage", 7, 20, false));
       ships.put("Paris", new Sloop("Paris", "Hal Henry", 5, 200, true));
       ships.put("Beast", new Sloop("Beast", "Ian Idle", 5, 400, false));
       ships.put("Athena", new Sloop("Athena", "John Jones", 5, 100, true));

       addToReserveFleet();
     }

    /**
     * Adds ships to the reserve fleet.
     */
    private void addToReserveFleet() {
       for (String shipName : ships.keySet()) {
           Ship ship = ships.get(shipName);
           if (ship.getShipState() == ShipState.RESERVE) {
               reserveFleet.put(shipName, ship);
           }
       }
    }
    
    /**
     * Sets up the encounters for the game.
     */
    private void setupEncounters()
    {
        // (encounterNo, encounterType, location, battleSkill, prize)
        encounters.put(1, new Encounter(1, EncounterType.BATTLE, "Trafalgar", 3, 300));        
        encounters.put(2, new Encounter(2, EncounterType.SKIRMISH, "Belle Isle", 3, 120));        
        encounters.put(3, new Encounter(3, EncounterType.BLOCKADE, "Brest", 3, 150));        
        encounters.put(4, new Encounter(4, EncounterType.BATTLE, "St Malo", 9, 200));        
        encounters.put(5, new Encounter(5, EncounterType.BLOCKADE, "Dieppe", 7, 90));        
        encounters.put(6, new Encounter(6, EncounterType.SKIRMISH, "Jersey", 8, 45));        
        encounters.put(7, new Encounter(7, EncounterType.BLOCKADE, "Nantes", 6, 130));        
        encounters.put(8, new Encounter(8, EncounterType.BATTLE, "Finisterre", 4, 100));        
        encounters.put(9, new Encounter(9, EncounterType.SKIRMISH, "Biscay", 5, 200));        
        encounters.put(10, new Encounter(10, EncounterType.BATTLE, "Cadiz", 1, 250));

    }
    
        
    // Useful private methods to "get" objects from collections/maps

    /** returns the ship with the given name from the reserve fleet
     * @param nme is the name of the ship
     * @return the ship with the given name from the reserve fleet
     **/
    public Ship getShipFromReserveFleet(String nme)
    {
        return reserveFleet.get(nme);
    }

    /**
     * returns the ship with the given name from the squadron
     * @param nme is the name of the ship
     * @return the ship with the given name from the squadron
     */
    public Ship getShipFromSquadron(String nme)
    {
        return squadron.get(nme);
    }

    /**
     * Returns the cheapest ship in the reserve fleet.
     * @return The cheapest ship in the reserve fleet
     */
    public int getCheapestReserveShip() {
        int cheapestShip = Integer.MAX_VALUE;
        for (Ship ship : reserveFleet.values()) {
            if (ship.getCommissionFee() < cheapestShip) {
                cheapestShip = ship.getCommissionFee();
            }
        }   
        return cheapestShip;
    }

    /**
     * Returns the ship with the highest battle skill from the squadron.
     * @return The ship with the highest battle skill from the squadron
     */
    public Ship getHighestBattleSkillShip() {
        Ship highestBattleSkillShip = null;
        int maxBattleSkill = -1;
        for (Ship ship : squadron.values()) {
            if (ship.getBattleSkill() > maxBattleSkill) {
                maxBattleSkill = ship.getBattleSkill();
                highestBattleSkillShip = ship;
            }
        }
        return highestBattleSkillShip;
    }
    //*******************************************************************************
    //*******************************************************************************
  
    /************************ Task 3 ************************************************/

    
    //******************************** Task 3.5 **********************************
    /** reads data about encounters from a text file and stores in collection of 
     * encounters.Data in the file is editable
     * @param filename name of the file to be read
     * @throws FileNotFoundException if the file cannot be found
     */
    public void readEncounters(String filename) throws FileNotFoundException
    { 
        File file = new File(filename);
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");
                EncounterType encounterType = textToEncounterType(parts[0]); 
                String loc = formatLocationName(parts[1]);
                int battleSkill = Integer.parseInt(parts[2]);
                int prize = Integer.parseInt(parts[3]);
                encounters.put(encounters.size() + 1, new Encounter(encounters.size() + 1, encounterType, loc, battleSkill, prize));
            }
        }
    }   
 
    /**
     * Converts a string to an encounter type.
     * @param text The string to convert
     * @return The encounter type
     */
    public EncounterType textToEncounterType(String text) {
        switch (text) {
            case "Battle":
                return EncounterType.BATTLE;
            case "Skirmish":
                return EncounterType.SKIRMISH;
            case "Blockade":
                return EncounterType.BLOCKADE;
            default:
                return null;
        }
    }

    /**
     * Formats a location name by adding spaces before capital letters.
     * @param text The location name to format
     * @return The formatted location name
     */
    public String formatLocationName(String text) {
        return text.replaceAll("([A-Z])", " $1").trim();
    }

    
    // ***************   file write/read  *********************
    /** Writes whole game to the specified file
     * @param fname name of file storing requests
     */
    public void saveGame(String fname)
    {   // uses object serialisation 
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fname))) {
            oos.writeObject(this);
        } catch (IOException e) {
            System.out.println("Error saving game: " + e.getMessage());
        }
    }
    
    /** reads all information about the game from the specified file 
     * and returns 
     * @param fname name of file storing the game
     * @return the game (as an SeaBattles object)
     */
    public SeaBattles loadGame(String fname)
    {   // uses object serialisation 
        SeaBattles game;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fname))) {
            game = (SeaBattles) ois.readObject();
        } catch (IOException | ClassNotFoundException e) { // if file not found or class not found
            System.out.println("Debug: Error loading game: " + e.getMessage());
            return null; 
        }
        return game;
    } 
    
 
}

