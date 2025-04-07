package warTesting;

import wars.*;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import java.io.File;

/**
 * Custom test suite containing all additional tests created
 * @author aam
 */
public class CustomTests {
    BATHS game;
    private static final String TEST_SAVE_FILE = "test_save.ser";
    
    public CustomTests() {
    }
    
    @BeforeClass
    public static void setUpClass() {
        // Clean up any existing test files
        File testFile = new File(TEST_SAVE_FILE);
        if (testFile.exists()) {
            testFile.delete();
        }
    }
    
    @AfterClass
    public static void tearDownClass() {
        // Clean up test files
        File testFile = new File(TEST_SAVE_FILE);
        if (testFile.exists()) {
            testFile.delete();
        }
    }
    
    @Before
    public void setUp() {
        game = new SeaBattles("Ola");
    }
    
    @After
    public void tearDown() {
    }

    // Helper method to check String contents
    private boolean containsText(String text, String[] str) {
        boolean result = true;
        for (String temp : str) {
            result = result && (text.toLowerCase()).contains(temp.toLowerCase());
        }
        return result;
    }

    // ===== Initialization Tests =====
    @Test
    public void constructorWithFilename() {
        BATHS gameWithFile = new SeaBattles("Ola", "test_save.ser");
        assertNotNull(gameWithFile);
    }

    @Test
    public void initialReserveFleetNotEmpty() {
        String reserve = game.getReserveFleet();
        assertNotNull(reserve);
        assertFalse(reserve.isEmpty());
    }

    @Test
    public void initialEncountersAvailable() {
        String encounters = game.getAllEncounters();
        assertNotNull(encounters);
        assertFalse(encounters.isEmpty());
    }

    @Test
    public void admiralNameStoredCorrectly() {
        String result = game.toString();
        assertTrue(result.contains("Ola"));
    }

    // ===== Encounter Tests =====
    @Test
    public void getSpecificEncounter() {
        String encounter = game.getEncounter(1);
        assertNotNull(encounter);
        assertFalse(encounter.isEmpty());
    }

    @Test
    public void checkEncounterExistence() {
        assertTrue(game.isEncounter(1));
        assertFalse(game.isEncounter(999));
    }

    @Test
    public void fightEncounterWithNoShips() {
        String result = game.fightEncounter(1);
        assertTrue(result.contains("no ship"));
    }

    @Test
    public void fightEncounterWithShip() {
        game.commissionShip("Victory");
        String result = game.fightEncounter(1);
        assertTrue(result.contains("won"));
    }

    @Test
    public void fightInvalidEncounter() {
        String result = game.fightEncounter(999);
        assertTrue(result.contains("No such"));
    }

    @Test
    public void encounterAffectsWarChest() {
        double initialWarChest = game.getWarChest();
        game.commissionShip("Victory");
        game.fightEncounter(1);
        assertNotEquals(initialWarChest, game.getWarChest(), 0.01);
    }

    @Test
    public void encounterTypesComplete() {
        String encounters = game.getAllEncounters();
        assertTrue(containsText(encounters, new String[]{"Battle", "Skirmish", "Blockade"}));
    }

    // ===== Ship Commissioning Tests =====
    @Test
    public void commissionShipWithInsufficientFunds() {
        game.commissionShip("Victory");
        game.commissionShip("Sophie");
        game.commissionShip("Endeavour");
        double remainingFunds = game.getWarChest();
        String result = game.commissionShip("Athena");
        assertFalse(result.contains("Ship commissioned"));
        assertEquals(remainingFunds, game.getWarChest(), 0.01);
    }

    @Test
    public void commissionShipAfterResting() {
        String shipName = "Victory";
        String result = game.commissionShip(shipName);
        assertTrue(result.contains("Ship commissioned"));
        game.fightEncounter(1);
        result = game.commissionShip(shipName);
        assertFalse(result.contains("Ship commissioned"));
        String details = game.getShipDetails(shipName);
        assertTrue(containsText(details, new String[]{"Resting"}));
    }

    @Test
    public void commissionShipAfterMultipleBattles() {
        String shipName = "Victory";
        String result = game.commissionShip(shipName);
        assertTrue(result.contains("Ship commissioned"));
        for (int i = 1; i <= 3; i++) {
            game.fightEncounter(i);
            game.restoreShip("Victory");
        }
        boolean decommissioned = game.decommissionShip(shipName);
        assertTrue(decommissioned);
        String result2 = game.commissionShip(shipName);
        assertTrue(result2.contains("Ship commissioned"));
        String details = game.getShipDetails(shipName);
        assertTrue(containsText(details, new String[]{"Active"}));
    }

    @Test
    public void commissionShipAfterDefeat() {
        String shipName = "Victory";
        String result = game.commissionShip(shipName);
        assertTrue(result.contains("Ship commissioned"));
        while (!game.isDefeated()) {
            game.fightEncounter(4);
        }
        assertFalse(game.decommissionShip(shipName));
        String result2 = game.commissionShip(shipName);
        assertFalse(result2.contains("Ship commissioned"));
        String details = game.getShipDetails(shipName);
        assertFalse(containsText(details, new String[]{"Active"}));
    }

    // ===== Game State Tests =====
    @Test
    public void saveGameState() {
        game.commissionShip("Victory");
        game.saveGame(TEST_SAVE_FILE);
        File testFile = new File(TEST_SAVE_FILE);
        assertTrue(testFile.exists());
    }

    @Test
    public void loadGameStateAndDoOperations() {
        game.commissionShip("Victory");
        game.fightEncounter(1);
        
        game.saveGame(TEST_SAVE_FILE);
        BATHS loadedGame = game.loadGame(TEST_SAVE_FILE);
        
        System.out.println(loadedGame.isInSquadron("Victory"));
        assertNotNull(loadedGame);
        assertFalse(loadedGame.isInSquadron("Victory"));
        loadedGame.restoreShip("Victory");
        assertTrue(loadedGame.isInSquadron("Victory"));
    }

    @Test
    public void loadNonExistentGame() {
        BATHS loadedGame = game.loadGame("non_existent.ser");
        assertNull(loadedGame);
    }

    @Test
    public void gameStateAfterMultipleOperations() {
        game.commissionShip("Victory");
        game.fightEncounter(1);
        game.commissionShip("Sophie");
        game.fightEncounter(2);
        
        game.saveGame(TEST_SAVE_FILE);
        BATHS loadedGame = game.loadGame(TEST_SAVE_FILE);
        
        assertNotNull(loadedGame);
        assertFalse(loadedGame.isInSquadron("Victory"));
        assertFalse(loadedGame.isInSquadron("Sophie"));
        String details = loadedGame.getShipDetails("Victory");
        assertTrue(details.contains("Resting"));
        String details2 = loadedGame.getShipDetails("Sophie");
        assertTrue(details2.contains("Resting"));
    }

    @Test
    public void gameStateAfterDefeat() {
        game.commissionShip("Victory");
        while (!game.isDefeated()) {
            game.fightEncounter(1);
        }
        
        game.saveGame(TEST_SAVE_FILE);
        BATHS loadedGame = game.loadGame(TEST_SAVE_FILE);
        
        assertNotNull(loadedGame);
        assertTrue(loadedGame.isDefeated());
    }

    @Test
    public void gameStateWithMultipleShips() {
        game.commissionShip("Victory");
        game.commissionShip("Sophie");
        game.fightEncounter(1);
        game.decommissionShip("Sophie");
        
        game.saveGame(TEST_SAVE_FILE);
        BATHS loadedGame = game.loadGame(TEST_SAVE_FILE);
        
        assertNotNull(loadedGame);
        String victoryDetails = loadedGame.getShipDetails("Victory");
        assertTrue(victoryDetails.contains("Resting"));
        assertFalse(loadedGame.isInSquadron("Sophie"));
    }
} 