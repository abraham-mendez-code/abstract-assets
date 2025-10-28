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
            System.out.println(asset.getDescription());
            System.out.println(asset.getDateAcquired());
            System.out.println(asset.getOriginalCost());
            System.out.println(asset.getValue());

            if (asset instanceof House)
                System.out.println(((House) asset).getAddress());
            if (asset instanceof Vehicle) {
                System.out.println(((Vehicle) asset).getYear());
                System.out.println(((Vehicle) asset).getMakeModel());
            }
            System.out.println();
        }
    }

}
