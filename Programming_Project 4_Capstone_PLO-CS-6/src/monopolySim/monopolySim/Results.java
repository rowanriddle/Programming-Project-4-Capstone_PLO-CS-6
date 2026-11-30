package monopolySim;

/**
 * Team: Team 2
 * Team Members: Lia Day, Rowan Bailey
 * Course: CS 2430 - 501
 * Project: Programming Project 4 – Fall 2026
 *
 * Stores landing counts and calculates landing percentages
 * for all 40 Monopoly board spaces.
 */
public class Results {

    // Stores the number of landings on each board space.
    private int[] landingCounts;

    // Total number of turns completed.
    private int totalTurns;

    /**
     * Creates an empty result set.
     * @param <JailStrategy>
     * @param seed 
     * @param strategy 
     */
    public <JailStrategy> Results(JailStrategy strategy, long seed) {
        landingCounts = new int[40];
        totalTurns = 0;
    }

    /**
     * Records a landing on the specified board position.
     */
    public void recordLanding(int position) {
        if (position >= 0 && position < 40) {
            landingCounts[position]++;
        }
    }

    /**
     * Returns the number of landings on a specific space.
     */
    public int getLandingCount(int position) {
        if (position < 0 || position >= 40) {
            throw new IllegalArgumentException("Invalid board position.");
        }

        return landingCounts[position];
    }

    /**
     * Calculates the landing percentage for a specific space.
     */
    public double getPercentage(int position) {
        if (totalTurns == 0) {
            return 0.0;
        }

        return (double) landingCounts[position] / totalTurns * 100.0;
    }

    // Sets the total number of turns completed.
    public void setTotalTurns(int totalTurns) {
        this.totalTurns = totalTurns;
    }

    // Returns the total number of turns completed.
    public int getTotalTurns() {
        return totalTurns;
    }

    // Returns a copy of the landing counts array.
    public int[] getLandingCounts() {
        return landingCounts.clone();
    }

    /**
     * Resets all landing counts and the total turn count.
     */
    public void reset() {
        landingCounts = new int[40];
        totalTurns = 0;
    }
    
    public void incrementTotalTurns() {
        totalTurns++;
    }
    
    public Results() {
        landingCounts = new int[40];
        totalTurns = 0;
    }
}

