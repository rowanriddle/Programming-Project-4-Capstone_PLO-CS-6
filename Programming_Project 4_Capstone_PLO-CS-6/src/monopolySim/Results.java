

package monopolySim;

/**
 * Team: Team 2
 * Team Members: Lia Day, Rowan Bailey
 * Course: CS 2430 - 501
 * Project: Programming Project 4 - Fall 2026
 *
 * Stores landing counts and calculates landing percentages
 * for all 40 Monopoly board spaces.
 */
public class Results {

    private int[] landingCounts;
    private int totalTurns;
    private int totalLandings;

    /**
     * Creates a Results object with all counts initialized to zero.
     */
    public Results() {
        landingCounts = new int[40];
        totalTurns = 0;
        totalLandings = 0;
    }

    /**
     * Compatibility constructor.
     * Initializes an empty Results object.
     */
    public Results(JailStrategy strategy, long seed) {
        this();
    }

    /**
     * Records a landing on the specified board position.
     */
    public void recordLanding(int position) {
        if (position >= 0 && position < 40) {
            landingCounts[position]++;
            totalLandings++;
        }
    }

    /**
     * Returns the number of times the player landed on a space.
     */
    public int getLandingCount(int position) {
        if (position < 0 || position >= 40) {
            throw new IllegalArgumentException("Invalid board position.");
        }

        return landingCounts[position];
    }

    /**
     * Calculates the percentage of all recorded landings
     * that occurred on the specified space.
     */
    public double getPercentage(int position) {
        if (position < 0 || position >= 40) {
            throw new IllegalArgumentException("Invalid board position.");
        }

        if (totalLandings == 0) {
            return 0.0;
        }

        return (landingCounts[position] * 100.0) / totalLandings;
    }

    public void setTotalTurns(int totalTurns) {
        this.totalTurns = totalTurns;
    }

    public int getTotalTurns() {
        return totalTurns;
    }

    public int getTotalLandings() {
        return totalLandings;
    }

    /**
     * Returns a copy of the landing counts array.
     */
    public int[] getLandingCounts() {
        return landingCounts.clone();
    }

    public void incrementTotalTurns() {
        totalTurns++;
    }

    /**
     * Resets all results for a new simulation.
     */
    public void reset() {
        landingCounts = new int[40];
        totalTurns = 0;
        totalLandings = 0;
    }
}
