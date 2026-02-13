package org.example;

import java.util.ArrayList;
import java.util.List;

public class ThingsStock {
    private ArrayList<String> stock;

    public ThingsStock(String... strings ){
        this.stock = new ArrayList<String>(List.of(strings));
    }

    public String getStockThingByIndex(int i) {
        try {
            return this.stock.get(i);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("Error: ArrayIndexOutOfBoundsException caught!");
            System.err.println("Caused by: " + e.getMessage());
            return "";
        }
    }
}
