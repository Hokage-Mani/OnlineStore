package org.example;

import java.util.ArrayList;
import java.util.Scanner;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Product[] productArray = new Product[]{
                new Product("AV1051", "JBL Bluetooth Speaker", 89.95, "Audio Video"),
                new Product("AV1312", "Mini 1000 Lumens Projector", 149.95, "Audio Video"),
                new Product("AV1412", "XLR Podcast Cardiod Mic", 44.99, "Audio Video"),
                new Product("CP2012", "Desktop PC Computer Intel Core i5", 139.00, "Computers"),
                new Product("CP2123", "Wired Backlit Keyboard", 21.99, "Computers"),
                new Product("CP2154", "RGB Wireless Gaming Mouse", 67.45, "Computers"),
                new Product("GM1032", "Telestrations Board Game", 17.99, "Games"),
                new Product("GM1075", "Battleship Board Game", 12.99, "Games"),
                new Product("GM1148", "Retro Handheld Arcade", 24.45, "Games"),
                new Product("PW1255", "USB C to A Cable", 13.95, "Electronics"),
                new Product("PW1341", "Solar Powered Battery Charger", 19.99, "Electronics"),
                new Product("PW1431", "Wireless Charger iPhone", 12.99, "Electronics"),
        };
        ShoppingCart myCart = new ShoppingCart();


        System.out.println("""
                ██╗    ██╗███████╗██╗      ██████╗ ██████╗ ███╗   ███╗███████╗
                ██║    ██║██╔════╝██║     ██╔════╝██╔═══██╗████╗ ████║██╔════╝
                ██║ █╗ ██║█████╗  ██║     ██║     ██║   ██║██╔████╔██║█████╗  
                ██║███╗██║██╔══╝  ██║     ██║     ██║   ██║██║╚██╔╝██║██╔══╝  
                ╚███╔███╔╝███████╗███████╗╚██████╗╚██████╔╝██║ ╚═╝ ██║███████╗
                 ╚══╝╚══╝ ╚══════╝╚══════╝ ╚═════╝ ╚═════╝ ╚═╝     ╚═╝╚══════╝
                """);

        while (true) {
            System.out.println("""
                    ╔══════════════════════════════╗
                    ║          STORE HOME          ║
                    ╚══════════════════════════════╝
                    """);
            System.out.println("\n--- What do you want to do? ---");
            System.out.println("1. Display products ");


            System.out.println("2. Go to your cart ");


            System.out.println("3. Exit the store");
            //thanks for shopping!
            System.out.println("Enter Command");

            int userInput = scanner.nextInt();
            scanner.nextLine();

            int cartInput = 0;
            boolean inCart;
            if (userInput == 1) {
                System.out.println("\n=== All Products ===");
                for (int i = 0; i < productArray.length; i++) {
                    System.out.println("SKU: " + productArray[i].getSku() + " | " + productArray[i].getName() + " | Price: $" +
                            productArray[i].getPrice() + " | Department: " + productArray[i].getDepartment());
                }


                System.out.println("\nFilter by department (or press Enter to skip):");
                String department = scanner.nextLine();

                if (!department.trim().isEmpty()) {
                    for (int x = 0; x < productArray.length; x++) {
                        if (productArray[x].getDepartment().equalsIgnoreCase(department)) {
                            System.out.println("Showing products in " + department + ": " + productArray[x].getName() + " | $" +
                                    productArray[x].getPrice());
                        }
                    }
                }

                System.out.println("\nFilter by price? (y/n)");
                String filterChoice = scanner.nextLine();

                if (filterChoice.equalsIgnoreCase("y")) {
                    System.out.print("\nEnter minimum price: ");
                    double minPrice = scanner.nextDouble();

                    System.out.print("Enter maximum price: ");
                    double maxPrice = scanner.nextDouble();

                    scanner.nextLine();

                    System.out.println("\n--- Products between $" + minPrice + " and $" + maxPrice + " ---");
                    boolean foundInRange = false;

                    for (int a = 0; a < productArray.length; a++) {
                        if (productArray[a].getPrice() >= minPrice && productArray[a].getPrice() <= maxPrice) {
                            System.out.println("SKU: " + productArray[a].getSku() + " | Name: " + productArray[a].getName() + " | $" +
                                    productArray[a].getPrice());
                            foundInRange = true;
                        }
                    }
                    if (!foundInRange) {
                        System.out.println("No products found in that price range.");
                    }
                }

                System.out.println("\nEnter items SKU to add to cart (or press Enter to go back):");
                String sku = scanner.nextLine();

                if (!sku.trim().isEmpty()) {
                    boolean foundSku = false;
                    for (int b = 0; b < productArray.length; b++) {
                        if (productArray[b].getSku().equalsIgnoreCase(sku)) {
                            System.out.println(productArray[b].getName() + " found! (Add to cart logic goes here)");
                            foundSku = true;
                            break;
                        }
                    }
                    if (!foundSku) {
                        System.out.println("SKU not found.");
                    }
                }

            } else if (userInput == 2) {
                System.out.println("Go to cart? Y/N");
                String filterChoice = scanner.nextLine();

                if (filterChoice.equalsIgnoreCase("y")) {
                    inCart = true;


                    while (inCart) {
                        System.out.println("\n╔══════════════════════════════╗");
                        System.out.println("║          YOUR CART           ║");
                        System.out.println("╚══════════════════════════════╝");

                        // Display items and total
                        myCart.displayCart();
                        System.out.println("\nCart Total: $" + String.format("%.2f", myCart.getCartTotal()));

                        // Cart sub-menu
                        System.out.println("\n--- Cart Menu ---");
                        System.out.println("1. Check Out");
                        System.out.println("2. Remove Product from the cart");
                        System.out.println("3. Back to the home screen");
                        System.out.println("Enter Command:");

                        cartInput = scanner.nextInt();
                        scanner.nextLine();

                        if (cartInput == 1) {
                            // CHECKOUT
                            if (myCart.cart.isEmpty()) {
                                System.out.println("Your cart is empty! Nothing to check out.");
                            } else {
                                System.out.println("\nProcessing payment of $" + String.format("%.2f", myCart.getCartTotal()) + "...");
                                System.out.println("Success! Thank you for your purchase.");
                                myCart.cart.clear(); // Empty the cart after they buy it
                                inCart = false; // Send them back to the main menu
                            }

                        } else if (cartInput == 2) {
                            if (myCart.cart.isEmpty()) {
                                System.out.println("Cart is already empty.");
                            } else {
                                System.out.println("\nEnter the SKU of the product to remove:");
                                String skuToRemove = scanner.nextLine();

                                Product productToRemove = null;

                                // Search the cart for the matching SKU
                                for (Product p : myCart.cart) {
                                    if (p.getSku().equalsIgnoreCase(skuToRemove)) {
                                        productToRemove = p;
                                        break;
                                    }
                                }

                                if (productToRemove != null) {
                                    myCart.removeFromCart(productToRemove);
                                    System.out.println("\n" + productToRemove.getName() + " was removed from your cart.");
                                } else {
                                    System.out.println("\nSKU not found in your cart.");
                                }
                            }
                        } else if (cartInput == 3) {
                            // GO BACK
                            System.out.println("Returning to Home Screen...");
                            inCart = false;
                        } else {
                            System.out.println("Invalid option. Please try again.");
                        }
                    }
                } else {
                    System.out.println("Returning to Home Screen...");
                }

            } else if (userInput == 3) {
                System.out.println("Thank you for shopping! Excelsior!");
                System.exit(0);

            } else {
                System.out.println("Invalid option. Please try again.");
            }

        }
    }
}