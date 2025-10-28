package com.pluralsight;

public class Cash extends Asset {

    // constructors
    public Cash(String description, String dateAcquired, double originalCost) {

        super(description, dateAcquired, originalCost);

    }

    public boolean withdraw (double amount) {

        if (originalCost - amount >= 0) {
            originalCost -= amount;
            return true;
        }

        return false;
    }

    public boolean deposit (double amount) {

        if (amount >= 0) {
            originalCost += amount;
            return true;
        }

        return false;
    }

    public double getValue() {

        return originalCost;
    }
}
