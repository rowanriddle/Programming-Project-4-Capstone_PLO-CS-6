package tests;

import monopolySim.Engine;
import monopolySim.JailStrategy;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import monopolySim.Board;
import monopolySim.Player;
import monopolySim.Results;

/**
 * Team: Team 2 Team Members: Lia Day, Rowan Bailey Course: CS 2430 - 501
 * Project: Programming Project 4 - Fall 2026
 *
 */
public class monopolySimTest {

	private Player player;
	private Board board;
	private Results results;

	@BeforeEach
	public void setUp() {
		player = new Player();
		board = new Board();
		results = new Results();
	}

	// ==============================
	// PLAYER TESTS
	// ==============================
	@Test
	public void testPlayerMovementDirectly() {
		monopolySim.Player player = new monopolySim.Player();

		player.setPosition(0);

		assertEquals(0, player.getPosition());

		player.move(5);

		assertEquals(5, player.getPosition());
	}

	@Test
	public void testPlayerStartsAtGo() {
		Player player = new Player();
		assertEquals(0, player.getPosition());
	}

	@Test
	public void testPlayerMovesForward() {
		Player player = new Player();

		player.move(5);

		assertEquals(5, player.getPosition());
	}

	@Test
	public void testPlayerMovesMultipleTimes() {
		Player player = new Player();

		player.move(4);
		player.move(6);

		assertEquals(10, player.getPosition());
	}

	@Test
	public void testPlayerWrapsAroundBoard() {
		Player player = new Player();

		player.setPosition(38);
		player.move(5);

		assertEquals(3, player.getPosition());
	}

	@Test
	public void testPlayerCompletesFullLap() {
		Player player = new Player();

		player.move(40);

		assertEquals(0, player.getPosition());
	}

	@Test
	public void testPlayerGoesToJail() {
		Player player = new Player();

		player.sendToJail();

		assertTrue(player.isInJail());
		assertEquals(10, player.getPosition());
	}

	@Test
	public void testPlayerLeavesJail() {
		Player player = new Player();

		player.sendToJail();
		player.leaveJail();

		assertFalse(player.isInJail());
	}

	// ==============================
	// BOARD TESTS
	// ==============================

	@Test
	public void testBoardHasFortySpaces() {
		assertEquals(40, board.getSpaces().size());
	}

	// ==============================
	// RESULTS TESTS
	// ==============================

	@Test
	public void testResultsStartAtZero() {
		for (int i = 0; i < 40; i++) {
			assertEquals(0, results.getLandingCount(i));
		}
	}

	@Test
	public void testRecordLanding() {
		results.recordLanding(5);

		assertEquals(1, results.getLandingCount(5));
	}

	@Test
	public void testMultipleLandings() {
		results.recordLanding(5);
		results.recordLanding(5);
		results.recordLanding(5);

		assertEquals(3, results.getLandingCount(5));
	}

	@Test
	public void testDifferentSpaceLandings() {
		results.recordLanding(5);
		results.recordLanding(10);

		assertEquals(1, results.getLandingCount(5));
		assertEquals(1, results.getLandingCount(10));
	}

	@Test
	public void testLandingPercentage() {
		results.recordLanding(5);
		results.recordLanding(5);
		results.recordLanding(10);
		results.recordLanding(15);

		assertEquals(50.0, results.getPercentage(5), 0.01);
	}

	@Test
	public void testIncrementTotalTurns() {
		results.incrementTotalTurns();
		results.incrementTotalTurns();

		assertEquals(2, results.getTotalTurns());
	}

	@Test
	public void testResetResults() {
		results.recordLanding(5);
		results.incrementTotalTurns();

		results.reset();

		assertEquals(0, results.getLandingCount(5));
		assertEquals(0, results.getTotalTurns());
	}

	// ==============================
	// ENGINE TESTS
	// ==============================

	@Test
	public void testEngineInitialization() {
		Engine engine = new Engine(JailStrategy.values()[0]);

		assertNotNull(engine);
		assertNotNull(engine.getPlayer());
		assertNotNull(engine.getBoard());
		assertNotNull(engine.getResults());
	}

	@Test
	public void testEngineWithSeed() {
		Engine engine = new Engine(JailStrategy.values()[0], 12345L);

		assertNotNull(engine);
	}

	@Test
	public void testEngineHasCorrectStrategy() {
		JailStrategy strategy = JailStrategy.values()[0];
		Engine engine = new Engine(strategy);

		assertEquals(strategy, engine.getStrategy());
	}

	@Test
	public void testRunSimulation() {

		Engine engine = new Engine(JailStrategy.values()[0]);

		Results simulationResults = engine.runSimulation(100);

		assertNotNull(simulationResults);
		assertTrue(simulationResults.getTotalTurns() > 0);
	}

	@Test
	public void testSimulationProducesLandings() {

		Engine engine = new Engine(JailStrategy.values()[0], 12345L);

		Results simulationResults = engine.runSimulation(100);

		int totalLandings = 0;

		for (int i = 0; i < 40; i++) {
			totalLandings += simulationResults.getLandingCount(i);
		}

		assertTrue(totalLandings > 0);
	}

	@Test
	public void testSimulationIsRepeatableWithSameSeed() {
		Engine engine1 = new Engine(JailStrategy.values()[0], 12345L);
		Engine engine2 = new Engine(JailStrategy.values()[0], 12345L);

		Results results1 = engine1.runSimulation(100);
		Results results2 = engine2.runSimulation(100);

		for (int i = 0; i < 40; i++) {
			assertEquals(results1.getLandingCount(i), results2.getLandingCount(i),
					"Landing counts should match at space " + i);
		}
	}

	@Test
	public void testSimulationWithDifferentStrategies() {
		assertTrue(JailStrategy.values().length >= 2);

		Engine engine1 = new Engine(JailStrategy.values()[0], 12345L);
		Engine engine2 = new Engine(JailStrategy.values()[1], 12345L);

		Results results1 = engine1.runSimulation(100);
		Results results2 = engine2.runSimulation(100);

		assertNotNull(results1);
		assertNotNull(results2);

		assertEquals(100, results1.getTotalTurns());
		assertEquals(100, results2.getTotalTurns());
	}
}