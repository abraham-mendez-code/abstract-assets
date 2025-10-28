package com.pluralsight;

import java.time.LocalDateTime;

public class Vehicle extends Asset {

    // protected attributes
    protected String makeModel;
    protected int year;
    protected int odometer;

    // constructor
    public Vehicle(String description, String dateAcquired, double originalCost, String makeModel, int year, int odometer) {

        super(description, dateAcquired, originalCost);

        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }

    // getter methods
    public String getMakeModel() {
        return makeModel;
    }

    public int getYear() {
        return year;
    }

    public int getOdometer() {
        return odometer;
    }

    // setter methods
    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }

    // derived getter
    @Override
    public double getValue() {

        /*
            A car's value is determined as
            0-3 years old - 3% reduced value of cost per year
            4-6 years old - 6% reduced value of cost per year
            7-10 years old - 8% reduced value of cost per year
            over 10 years old - $1000.00
            MINUS reduce final value by 25% if over 100,000 miles
            unless makeModel contains word Honda or Toyota
         */

        double value = 0;

        // the age is the current year minus car year
        int age = LocalDateTime.now().getYear() - year;

        switch (age) {
            case 0,1,2,3:
                value = originalCost - ((.03 * age) * originalCost);
                break;
            case 4,5,6:
                value = originalCost - ((.06 * age) * originalCost);
                break;
            case 7,8,9,10:
                value = originalCost - ((.08 * age) * originalCost);
                break;
            default:
                value = originalCost - 1000;
        }

        if ( !makeModel.toLowerCase().contains("honda") || !makeModel.toLowerCase().contains("toyota") ) {
            if ( odometer > 100000) {
                value -= value * .25;
            }
        }

        return value;
    }
}
