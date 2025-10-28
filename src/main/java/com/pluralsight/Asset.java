package com.pluralsight;

public abstract class Asset {

    // protected attributes
    protected String description;
    protected String dateAcquired;
    protected double originalCost;

    // constructors
    public Asset(String description, String dateAcquired, double originalCost) {

        this.description = description;
        this.dateAcquired = dateAcquired;
        this.originalCost = originalCost;

    }

    // getter methods
    public String getDescription() {
        return description;
    }

    public double getOriginalCost() {
        return originalCost;
    }

    public String getDateAcquired() {
        return dateAcquired;
    }

    // setter methods
    public void setDescription(String description) {
        this.description = description;
    }

    public void setDateAcquired(String dateAcquired) {
        this.dateAcquired = dateAcquired;
    }

    public void setOriginalCost(double originalCost) {
        this.originalCost = originalCost;
    }

    // derived getter for child classes (default)
    public abstract double getValue();
}
