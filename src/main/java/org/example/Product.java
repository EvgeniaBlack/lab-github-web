package org.example;
import java.util.*;
public class Product {
    Scanner sc = new Scanner(System.in);
    Map<String, Integer> product = new HashMap<>();
    Set<String> outOf = new HashSet<>();
    Map<String, Double> price = new HashMap<>();
        public void start() {
            System.out.println("1");
            System.out.println("2");
            System.out.println("3");
            System.out.println("4");
            System.out.println("5");
            System.out.println("6");
            System.out.println("7");
            while (true) {
                System.out.println("Enter the number: ");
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
                            System.out.println("Empty");
                            break;
                        }
                        System.out.println("Col: ");
                        int k = sc.nextInt();
                        sc.nextLine();
                        int current = product.get(prod);
                        if (k > current) {
                            System.out.println("Error");
                        } else {
                            int newPrice = current - k;
                            product.put(prod, newPrice);
                            if (newPrice == 0) {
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
                            System.out.println("Empty");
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
                        System.out.println(sum);
                        break;
                    case "6":
                        if (price.isEmpty()) {
                            System.out.println("Empty");
                            break;
                        }
                        String nw = "";
                        double maxSum = 0.0;
                        for (Map.Entry<String, Double> entry : price.entrySet()) {
                            if (entry.getValue() > maxSum) {
                                maxSum = entry.getValue();
                                nw = entry.getKey();
                            }
                        }
                        System.out.println(nw + " : " + maxSum);
                        break;
                    case "7":
                        return;
                    default:
                        System.out.println("Error");
                }
            }
        }
}
