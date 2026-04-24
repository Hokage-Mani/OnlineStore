package org.example;

import java.util.List;
import java.util.ArrayList;

public class ProductManager {
    public static void main(String[] args) {
        List<Product> productList = FileReader.getProducts();

        for(Product e : productList){
            System.out.printf("SKU: %s Name: %s Price: %f Department %s %n",
                    e.getSku(), e.getName(), e.getPrice(), e.getDepartment());
        }

        List<Product> products = new ArrayList<>();

        // Add the products to the list
        products.add(new Product("AV1051", "JBL Bluetooth Speaker", 89.95, "Audio Video"));
        products.add(new Product("AV1312", "Mini 1000 Lumens Projector", 149.95, "Audio Video"));
        products.add(new Product("AV1412", "XLR Podcast Cardiod Mic", 44.99, "Audio Video"));
        products.add(new Product("CP2012", "Desktop PC Computer Intel Core i5", 139.00, "Computers"));
        products.add(new Product("CP2123", "Wired Backlit Keyboard", 21.99, "Computers"));
        products.add(new Product("CP2154", "RGB Wireless Gaming Mouse", 67.45, "Computers"));
        products.add(new Product("GM1032", "Telestrations Board Game", 17.99, "Games"));
        products.add(new Product("GM1075", "Battleship Board Game", 12.99, "Games"));
        products.add(new Product("GM1148", "Retro Handheld Arcade", 24.45, "Games"));
        products.add(new Product("PW1255", "USB C to A Cable", 13.95, "Electronics"));
        products.add(new Product("PW1341", "Solar Powered Battery Charger", 19.99, "Electronics"));
        products.add(new Product("PW1431", "Wireless Charger iPhone", 12.99, "Electronics"));

    }
}


