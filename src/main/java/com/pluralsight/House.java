package com.pluralsight;

public class House extends Asset {

    // protected attributes
    protected String address;
    protected int condition;
    protected int squareFoot;
    protected int lotSize;

    // constructor
    public House(String description, String dateAcquired, double originalCost, String address, int condition, int squareFoot, int lotSize) {

        super(description, dateAcquired, originalCost);

        this.address = address;
        this.condition = condition;
        this.squareFoot = squareFoot;
        this.lotSize = lotSize;
    }

    // getter methods
    public String getAddress() {
        return address;
    }

    public int getCondition() {
        return condition;
    }

    public int getSquareFoot() {
        return squareFoot;
    }

    public int getLotSize() {
        return lotSize;
    }

    // setter methods
    public void setAddress(String address) {
        this.address = address;
    }

    public void setCondition(int condition) {
        this.condition = condition;
    }

    public void setSquareFoot(int squareFoot) {
        this.squareFoot = squareFoot;
    }

    public void setLotSize(int lotSize) {
        this.lotSize = lotSize;
    }

    // derived getter
    @Override
    public double getValue() {

        /*
            A house's value is determined as
            $180.00 per square foot (excellent)
            $130.00 per square foot (good)
            $90.00 per square foot (fair)
            $80.00 per square foot (poor)
            PLUS 25 cents per square foot of lot size
        */

        double value = 0;

        switch (condition) {

            case 1:
                value = (180 * squareFoot) + (.25 * squareFoot);
                break;
            case 2:
                value = (130 * squareFoot) + (.25 * squareFoot);
                break;
            case 3:
                value = (90 * squareFoot) + (.25 * squareFoot);
                break;
            case 4:
                value = (80 * squareFoot) + (.25 * squareFoot);
                break;
        }

        return value;
    }

}
