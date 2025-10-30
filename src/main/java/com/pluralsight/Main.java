package com.pluralsight;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // create an arraylist of assets
        ArrayList<Asset> assets = new ArrayList<>();

        // add two homes
        assets.add(new House("My house", "2025", 400000, "123 Money St", 1, 10000, 1000));
        assets.add(new House("My other house", "2025", 300000, "456 Way Ave", 4, 10000, 1000));

        // add two vehicles
        assets.add(new Vehicle("My car", "2025", 24000, "Honda Civic", 2020, 101000));
        assets.add(new Vehicle("Tom's Truck", "2025", 100000, "Mack Anthem", 2019, 101000));

        // add Cash asset
        assets.add(new Cash("Mattress stash", "2025", 100));

        // print the description for each asset in the ArrayList
        for (Asset asset: assets) {
            String message = String.format("|%s|%s|%s|%s|", center(asset.getDescription(), 15), center(asset.getDateAcquired(), 15), center(asset.getOriginalCost(), 15), center(asset.getValue(), 15));

            if (asset instanceof House h)
                message +=  center(h.getAddress(), 15) + "|";
            if (asset instanceof Vehicle v) {
                message +=  center(v.getYear(), 15) + "|";
                message += center(v.getMakeModel(), 15) + "|";
            }
            System.out.println(message);
        }
    }

    // this method returns a centered input string
    private static String center(String text, int width) {
        if (text == null || width <= text.length()) {
            return text;
        }
        int padding = width - text.length();
        int padStart = padding / 2;
        int padEnd = padding - padStart;
        return " ".repeat(padStart) + text + " ".repeat(padEnd);
    }

    private static String center(int input, int width) {
        String text = String.valueOf(input);
        if (text == null || width <= text.length()) {
            return text;
        }
        int padding = width - text.length();
        int padStart = padding / 2;
        int padEnd = padding - padStart;
        return " ".repeat(padStart) + text + " ".repeat(padEnd);
    }

    private static String center(double input, int width) {

        String text = String.valueOf(input);

        if (text == null || width <= text.length()) {
            return text;
        }
        int padding = width - text.length();
        int padStart = padding / 2;
        int padEnd = padding - padStart;
        return " ".repeat(padStart) + text + " ".repeat(padEnd);
    }

}
