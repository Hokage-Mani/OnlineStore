package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while(true){
            System.out.println("\n=== INVENTORY HOME ===");
            System.out.println("\n--- What do you want to do? ---");
            System.out.println("1. List all products ");
            System.out.println("2. Lookup a product by its id");
            System.out.println("3. Find all products within a price range");
            System.out.println("4. Add a new product");
            System.out.println("5. Quit the application");
            System.out.println("Enter Command");
        }
    }
}