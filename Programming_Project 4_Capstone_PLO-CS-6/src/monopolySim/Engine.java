package monopolySim;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Team: Team 2
 * Team Members: Lia Day, Rowan Bailey
 * Course: CS 2430 - 501
 * Project: Programming Project 4 - Fall 2026
 *
 * Controls the Monopoly movement simulation.
 *
 * Handles dice rolls, player movement, board spaces,
 * Chance and Community Chest cards, doubles, and jail rules.
 */
public class Engine {

    private static final int MAX_DOUBLES = 3;

    // Each Engine has its own simulation state.
    private Player player;
    private Board board;
    private CardDeck chanceDeck;
    private CardDeck communityChestDeck;
    private Results results;
    private JailStrategy strategy;
    private Dice dice;
    private Random random;

    /**
     * Creates a simulation using the selected jail strategy.
     */
    public Engine(JailStrategy strategy) {
        this(strategy, System.nanoTime());
    }

    /**
     * Creates a simulation using a specified random seed.
     */
    public Engine(JailStrategy strategy, long seed) {

        if (strategy == null) {
            throw new IllegalArgumentException(
                "Jail strategy cannot be null."
            );
        }

        this.strategy = strategy;

        // One seeded random generator for the entire simulation.
        this.random = new Random(seed);

        this.player = new Player();
        this.board = new Board();
        this.results = new Results();
        this.dice = new Dice(random);

        createDecks();
    }

    // --------------------------------------------------
    // CARD DECK INITIALIZATION
    // --------------------------------------------------

    /**
     * Creates and initializes both Monopoly card decks.
     */
    private void createDecks() {
        chanceDeck = new CardDeck(createChanceCards(), random);
        communityChestDeck =
            new CardDeck(createCommunityChestCards(), random);
    }

    /**
     * Creates the 16 standard Chance cards.
     */
    private List<Card> createChanceCards() {

        List<Card> cards = new ArrayList<>();

        cards.add(new Card("Advance to GO",
            CardType.MOVE_TO_SPACE, 0, 0));

        cards.add(new Card("Advance to Illinois Avenue",
            CardType.MOVE_TO_SPACE, 24, 0));

        cards.add(new Card("Advance to St. Charles Place",
            CardType.MOVE_TO_SPACE, 11, 0));

        cards.add(new Card("Advance to the nearest Utility",
            CardType.MOVE_TO_NEXT_UTILITY, -1, 0));

        cards.add(new Card("Advance to the nearest Railroad",
            CardType.MOVE_TO_NEXT_RAILROAD, -1, 0));

        cards.add(new Card("Advance to the nearest Railroad",
            CardType.MOVE_TO_NEXT_RAILROAD, -1, 0));

        cards.add(new Card("Bank pays you a dividend",
            CardType.NO_MOVEMENT, -1, 0));

        cards.add(new Card("Get Out of Jail Free",
            CardType.GET_OUT_OF_JAIL_FREE, -1, 0));

        cards.add(new Card("Go back three spaces",
            CardType.MOVE_BACKWARD, -1, 3));

        cards.add(new Card("Go directly to Jail",
            CardType.GO_TO_JAIL, 10, 0));

        cards.add(new Card("Make general repairs",
            CardType.NO_MOVEMENT, -1, 0));

        cards.add(new Card("Speeding fine",
            CardType.NO_MOVEMENT, -1, 0));

        cards.add(new Card("Advance to Reading Railroad",
            CardType.MOVE_TO_SPACE, 5, 0));

        cards.add(new Card("Advance to Boardwalk",
            CardType.MOVE_TO_SPACE, 39, 0));

        cards.add(new Card("Elected Chairman of the Board",
            CardType.NO_MOVEMENT, -1, 0));

        cards.add(new Card("Building loan matures",
            CardType.NO_MOVEMENT, -1, 0));

        return cards;
    }

    /**
     * Creates the 16 standard Community Chest cards.
     */
    private List<Card> createCommunityChestCards() {

        List<Card> cards = new ArrayList<>();

        cards.add(new Card("Advance to GO",
            CardType.MOVE_TO_SPACE, 0, 0));

        cards.add(new Card("Bank error in your favor",
            CardType.NO_MOVEMENT, -1, 0));

        cards.add(new Card("Doctor's fee",
            CardType.NO_MOVEMENT, -1, 0));

        cards.add(new Card("From sale of stock",
            CardType.NO_MOVEMENT, -1, 0));

        cards.add(new Card("Get Out of Jail Free",
            CardType.GET_OUT_OF_JAIL_FREE, -1, 0));

        cards.add(new Card("Go directly to Jail",
            CardType.GO_TO_JAIL, 10, 0));

        cards.add(new Card("Holiday fund matures",
            CardType.NO_MOVEMENT, -1, 0));

        cards.add(new Card("Income tax refund",
            CardType.NO_MOVEMENT, -1, 0));

        cards.add(new Card("It is your birthday",
            CardType.NO_MOVEMENT, -1, 0));

        cards.add(new Card("Life insurance matures",
            CardType.NO_MOVEMENT, -1, 0));

        cards.add(new Card("Hospital fees",
            CardType.NO_MOVEMENT, -1, 0));

        cards.add(new Card("School fees",
            CardType.NO_MOVEMENT, -1, 0));

        cards.add(new Card("Receive consultancy fee",
            CardType.NO_MOVEMENT, -1, 0));

        cards.add(new Card("Street repairs",
            CardType.NO_MOVEMENT, -1, 0));

        cards.add(new Card("Beauty contest prize",
            CardType.NO_MOVEMENT, -1, 0));

        cards.add(new Card("You inherit money",
            CardType.NO_MOVEMENT, -1, 0));

        return cards;
    }

    // --------------------------------------------------
    // TURN ENGINE
    // --------------------------------------------------

    /**
     * Simulates one complete player turn.
     */
    public void simulateTurn() {

        if (player.isInJail()) {
            handleJail();
        } else {
            handleNormalTurn();
        }

        results.recordLanding(player.getPosition());
        results.incrementTotalTurns();
    }

    /**
     * Handles a normal turn outside of Jail.
     */
    private void handleNormalTurn() {

        int consecutiveDoubles = 0;

        while (true) {

            dice.roll();

            boolean isDouble = dice.isDoubles();

            if (isDouble) {
                consecutiveDoubles++;
            }

            // Three consecutive doubles sends the player to Jail.
            if (consecutiveDoubles == MAX_DOUBLES) {
                player.sendToJail();
                break;
            }

            player.move(dice.getTotal());

            resolveSpace();

            if (player.isInJail()) {
                break;
            }

            // A player rolls again after doubles.
            if (!isDouble) {
                break;
            }
        }
    }

    // --------------------------------------------------
    // JAIL HANDLING
    // --------------------------------------------------

    /**
     * Handles the player's turn while in Jail.
     *
     * IMMEDIATE_EXIT exits immediately.
     * The other strategy attempts doubles for three turns,
     * then exits on the fourth turn.
     */
    private void handleJail() {

        if (player.hasGetOutOfJailCard()) {
            useGetOutOfJailCard();
            player.leaveJail();
            handleNormalTurn();
            return;
        }

        if (strategy == JailStrategy.IMMEDIATE_EXIT) {
            player.leaveJail();
            handleNormalTurn();
            return;
        }

        if (player.getJailTurns() >= 3) {
            player.leaveJail();
            handleNormalTurn();
            return;
        }

        dice.roll();

        if (dice.isDoubles()) {
            player.leaveJail();
            player.move(dice.getTotal());
            resolveSpace();
        } else {
            player.incrementJailTurns();
        }
    }

    /**
     * Returns the Get Out of Jail Free card to its original deck.
     */
    private void useGetOutOfJailCard() {

        Card card = player.useChanceGetOutOfJail();

        if (card != null) {
            chanceDeck.returnGetOutOfJailCard(card);
            return;
        }

        card = player.useCommunityChestGetOutOfJail();

        if (card != null) {
            communityChestDeck.returnGetOutOfJailCard(card);
        }
    }

    // --------------------------------------------------
    // BOARD SPACE RESOLUTION
    // --------------------------------------------------

    /**
     * Resolves the current board space.
     */
    private void resolveSpace() {

        int resolutionCount = 0;

        while (resolutionCount < 10) {

            resolutionCount++;

            int previousPosition = player.getPosition();

            Space space = board.getSpaces().get(previousPosition);

            switch (space.getType()) {

                case CHANCE:
                    drawAndResolveCard(chanceDeck, true);
                    break;

                case COMMUNITY_CHEST:
                    drawAndResolveCard(communityChestDeck, false);
                    break;

                case GO_TO_JAIL:
                    player.sendToJail();
                    return;

                default:
                    return;
            }

            if (player.isInJail()) {
                return;
            }

            if (player.getPosition() == previousPosition) {
                return;
            }
        }
    }

    /**
     * Draws and resolves a card from the selected deck.
     */
    private void drawAndResolveCard(CardDeck deck, boolean isChance) {

        Card card = deck.drawCard();

        if (card == null) {
            return;
        }

        if (card.getType() == CardType.GET_OUT_OF_JAIL_FREE) {

            if (isChance) {
                player.giveChanceGetOutOfJail(card);
            } else {
                player.giveCommunityChestGetOutOfJail(card);
            }

            return;
        }

        resolveCard(card);
        deck.discardCard(card);
    }

    /**
     * Executes the action written on a card.
     */
    private void resolveCard(Card card) {

        switch (card.getType()) {

            case MOVE_TO_SPACE:
                player.setPosition(card.getDestination());
                break;

            case MOVE_FORWARD:
                player.move(card.getMovement());
                break;

            case MOVE_BACKWARD:
                player.move(-card.getMovement());
                break;

            case MOVE_TO_NEXT_RAILROAD:
                player.setPosition(findNextRailroad());
                break;

            case MOVE_TO_NEXT_UTILITY:
                player.setPosition(findNextUtility());
                break;

            case GO_TO_JAIL:
                player.sendToJail();
                break;

            case GET_OUT_OF_JAIL_FREE:
            case NO_MOVEMENT:
                break;
        }
    }

    // --------------------------------------------------
    // CARD MOVEMENT HELPERS
    // --------------------------------------------------

    private int findNextRailroad() {

        int[] railroads = {5, 15, 25, 35};

        for (int railroad : railroads) {
            if (railroad > player.getPosition()) {
                return railroad;
            }
        }

        return railroads[0];
    }

    private int findNextUtility() {

        int[] utilities = {12, 28};

        for (int utility : utilities) {
            if (utility > player.getPosition()) {
                return utility;
            }
        }

        return utilities[0];
    }

    // --------------------------------------------------
    // SIMULATION EXECUTION
    // --------------------------------------------------

    /**
     * Runs the simulation for the requested number of turns.
     */
    public Results runSimulation(int turns) {

        if (turns < 0) {
            throw new IllegalArgumentException(
                "Turns cannot be negative."
            );
        }

        for (int i = 0; i < turns; i++) {
            simulateTurn();
        }

        return results;
    }

    // --------------------------------------------------
    // GETTERS
    // --------------------------------------------------

    public Player getPlayer() {
        return player;
    }

    public Board getBoard() {
        return board;
    }

    public Results getResults() {
        return results;
    }

    public JailStrategy getStrategy() {
        return strategy;
    }
}
