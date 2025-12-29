package com.example.finalapp.model;

import java.util.Random;

public class DiceRoll {

    private int numberOfDice;
    private final Random random;

    public DiceRoll() {
        this.numberOfDice = 1; // Default to one die
        this.random = new Random();
    }

    /**
     * Sets the number of dice to roll (1 or 2)
     *
     * @param count Number of dice (should be 1 or 2)
     */
    public void setNumberOfDice(int count) {
        if (count == 1 || count == 2) {
            this.numberOfDice = count;
        } else {
            throw new IllegalArgumentException("Only 1 or 2 dice are supported.");
        }
    }

    /**
     * Rolls the dice and returns the result
     *
     * @return Sum of dice rolls (1–6 for one die, 2–12 for two dice)
     */
    public int rollDice() {
        int result = random.nextInt(6) + 1; // First die
        if (numberOfDice == 2) {
            result += random.nextInt(6) + 1; // Second die
        }
        return result;
    }

    /**
     * Gets the current number of dice set
     *
     * @return 1 or 2
     */
    public int getNumberOfDice() {
        return numberOfDice;
    }
}