package org.example;
import java.util.*;
public class Product {
    Scanner sc = new Scanner(System.in);
    Map<String, Integer> product = new HashMap<>();
    Set<String> outOf = new HashSet<>();
    Map<String, Double> price = new HashMap<>();
    public void start() {
        System.out.println("1 - Add product");
        System.out.println("2 - Sell / remove quantity");
        System.out.println("3 - Show all products in stock");
        System.out.println("4 - Show out-of-stock products");
        System.out.println("5 - Total items count");
        System.out.println("6 - Most expensive product");
        System.out.println("7 - Exit");
        System.out.println("8 - Show warehouse statistics");

        while (true) {
            System.out.print("Enter the number: ");
            String choice = sc.nextLine();
            switch (choice) {
                case "1":
                    System.out.print("Product: ");
                    String pr = sc.nextLine();
                    System.out.print("Price: ");
                    Double p = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Count: ");
                    Integer col = sc.nextInt();
                    sc.nextLine();
                    product.merge(pr, col, Integer::sum);
                    outOf.remove(pr);
                    price.put(pr, p);
                    break;
                case "2":
                    System.out.print("Product: ");
                    String prod = sc.nextLine();
                    if (!product.containsKey(prod) || outOf.contains(prod)) {
                        System.out.println("Product not found or out of stock");
                        break;
                    }
                    System.out.print("Quantity to remove: ");
                    int k = sc.nextInt();
                    sc.nextLine();
                    int current = product.get(prod);
                    if (k > current) {
                        System.out.println("Error: not enough items in stock");
                    } else {
                        int remaining = current - k;
                        product.put(prod, remaining);
                        if (remaining == 0) {
                            outOf.add(prod);
                        }
                    }
                    break;
                case "3":
                    for (Map.Entry<String, Integer> entry : product.entrySet()) {
                        System.out.println(entry.getKey() + " : " + entry.getValue());
                    }
                    break;
                case "4":
                    if (outOf.isEmpty()) {
                        System.out.println("No out-of-stock products");
                    } else {
                        for (String el : outOf) {
                            System.out.println(el);
                        }
                    }
                    break;
                case "5":
                    int sum = 0;
                    for (int c : product.values()) {
                        sum += c;
                    }
                    System.out.println("Total items: " + sum);
                    break;
                case "6":
                    if (price.isEmpty()) {
                        System.out.println("No products available");
                        break;
                    }
                    String maxProduct = "";
                    double maxPrice = 0.0;
                    for (Map.Entry<String, Double> entry : price.entrySet()) {
                        if (entry.getValue() > maxPrice) {
                            maxPrice = entry.getValue();
                            maxProduct = entry.getKey();
                        }
                    }
                    System.out.println("Most expensive: " + maxProduct + " : " + maxPrice);
                    break;
                case "7":
                    return;
                case "8":
                    printStatistics();
                    break;
                default:
                    System.out.println("Invalid option, try again");
            }
        }
    }
    public void printStatistics() {
        if (product.isEmpty()) {
            System.out.println("Warehouse is empty, total inventory value: 0.00");
            return;
        }
        int totalPositions = product.size();
        int totalItems = 0;
        double totalCost = 0.0;
        for (Map.Entry<String, Integer> entry : product.entrySet()) {
            String name = entry.getKey();
            int qty = entry.getValue();
            double itemPrice = price.getOrDefault(name, 0.0);
            totalItems += qty;
            totalCost += qty * itemPrice;
        }
        System.out.println("Unique products: " + totalPositions);
        System.out.println("Total items in stock: " + totalItems);
        System.out.println("Out of stock count: " + outOf.size());
        System.out.printf("Total inventory value: %.2f%n", totalCost);
    }
}
