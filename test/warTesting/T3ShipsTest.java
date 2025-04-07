package warTesting;

import wars.*;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Tests for ship-related functionality in the BATHS game
 * @author aam
 */
public class T3ShipsTest {
    BATHS game;
    
    public T3ShipsTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
        game = new SeaBattles("Ola");
    }
    
    @After
    public void tearDown() {
    }

    //a local method to check a String for contents - not a test as no @test
    private boolean containsText(String text, String[] str) {
        boolean result = true;
        for (String temp : str) {
            result = result && (text.toLowerCase()).contains(temp.toLowerCase());
        }
        return result;
    }
    
    @Test
    public void isShipTest()
    {
        boolean actual = game.isInSquadron("Victory");
        assertFalse(actual);
    }
    
    @Test
    public void getShipDetailsSophieTest(){
        String details = game.getShipDetails("Sophie");
        String[] xx = {"Sophie","Ben Baggins","8","160"};
        boolean actual = containsText(details,xx );
        assertTrue(actual);
    }
    
    @Test
    public void shipInReserveEndeavourDisplayed() {
        String result = game.getReserveFleet();
        String[] xx = {"Endeavour","Col Cannon", "4", "500", "2","20" };
        boolean actual = containsText(result,xx );
        assertTrue(actual);
    }
    
    @Test
    public void ShipInReserveArrowDisplayed() {
        String result = game.getReserveFleet();
        String[] xx = {"Arrow", "Dan Dare", "5", "150"};
        boolean actual = containsText(result,xx );
        assertTrue(actual);
    }
    
    @Test
    public void ShipInReserveSurpriseDisplayed() {
        String result = game.getReserveFleet();
        String[] xx = {"Surprise", "Fred Fox", "6","100", "10","Frigate"};
        boolean actual = containsText(result,xx );
        assertTrue(actual);
    }    
    
    @Test
    public void ShipInReserveJupiterDisplayed() {
        String result = game.getReserveFleet();
        String[] xx = {"Jupiter", "Gil Gamage", "7","200", "false", "Frigate"};
        boolean actual = containsText(result,xx );
        assertTrue(actual);
    }
    
    @Test
    public void ShipInReserveParisDisplayed() {
        String result = game.getReserveFleet();
        String[] xx = {"Paris", "Hal Henry","5", "200","true","Sloop"};
        boolean actual = containsText(result,xx );
        assertTrue(actual);
    }
    
    @Test
    public void ShipInReserveBelerophonDisplayed() {
        String result = game.getReserveFleet();
        String[] xx = {"Belerophon","Ed Evans", "8", "500", "50","ManOWar"};
        boolean actual = containsText(result,xx );
        assertTrue(actual);
    }
 
    @Test
    public void ShipInReserveBeastDisplayed() {
        String result = game.getReserveFleet();
        String[] xx = {"Beast", "false"};
        boolean actual = containsText(result,xx );
        assertTrue(actual);
    }
    
    //Why were those chosen? You can add more but is it worth it ?

    // New tests below
    @Test
    public void commissionValidShip() {
        String result = game.commissionShip("Victory");
        assertTrue(result.contains("commissioned"));
        assertTrue(game.isInSquadron("Victory"));
    }

    @Test
    public void commissionInvalidShip() {
        String result = game.commissionShip("NonExistentShip");
        assertTrue(result.contains("Not found"));
        assertFalse(game.isInSquadron("NonExistentShip"));
    }

    @Test
    public void decommissionShip() {
        game.commissionShip("Victory");
        boolean result = game.decommissionShip("Victory");
        assertTrue(result);
        
    }

    @Test
    public void decommissionNonExistentShip() {
        boolean result = game.decommissionShip("NonExistentShip");
        assertFalse(result);
    }

    @Test
    public void restoreRestingShip() {
        game.commissionShip("Victory");
        game.fightEncounter(1); // Ship should be resting after fight
        game.restoreShip("Victory");
        String details = game.getShipDetails("Victory");
        assertTrue(details.contains("Active"));
    }

    @Test
    public void shipStateAfterBattle() {
        game.commissionShip("Victory");
        game.fightEncounter(1);
        String details = game.getShipDetails("Victory");
        assertTrue(details.contains("Resting"));
    }

    @Test
    public void shipStateAfterMultipleBattles() {
        game.commissionShip("Victory");
        game.fightEncounter(1);
        game.restoreShip("Victory");
        game.fightEncounter(2); // Shouldn't work, as cannot fight.
        String details = game.getShipDetails("Victory");
        assertTrue(details.contains("Active"));
    }

    @Test
    public void commissionMultipleShips() {
        String[] ships = {"Victory", "Sophie", "Endeavour"};
        for (String ship : ships) {
            String result = game.commissionShip(ship);
            assertTrue(result.contains("commissioned"));
            assertTrue(game.isInSquadron(ship));
        }
    }
}
