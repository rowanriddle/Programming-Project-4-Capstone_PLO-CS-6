package monopolySim;

/**
 * Team: Team 2
 * Team Members: Lia Day, Rowan Bailey
 * Course: CS 2430 - 501
 * Project: Programming Project 4 – Fall 2026
 * Author: Rowan Bailey
 *
 * Defines the two jail-exit strategies used in the simulation.
 */
public enum JailStrategy {

    // Uses a Get Out of Jail Free card or pays immediately.
    IMMEDIATE_EXIT,

    // Attempts to roll doubles before paying to leave Jail.
    TRY_FOR_DOUBLES
}
