package com.mycompany.itproductmanagersystem;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Student: Adivhaho Muleya
 * Student No: 25008553
 */
class Product {
    private String code, name, category, warranty, supplier;
    private double price;
    private int stock;

    public Product(String code, String name, String category, String warranty,
                   double price, int stock, String supplier) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.warranty = warranty;
        this.price = price;
        this.stock = stock;
        this.supplier = supplier;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getWarranty() { return warranty; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public String getSupplier() { return supplier; }

    public void setWarranty(String warranty) { this.warranty = warranty; }
    public void setPrice(double price) { this.price = price; }
    public void setStock(int stock) { this.stock = stock; }

    public void display() {
        System.out.println("PRODUCT CODE: " + code);
        System.out.println("PRODUCT NAME: " + name);
        System.out.println("PRODUCT CATEGORY: " + category);
        System.out.println("PRODUCT WARRANTY: " + warranty);
        System.out.println("PRODUCT PRICE: R " + price);
        System.out.println("PRODUCT STOCK LEVELS: " + stock);
        System.out.println("PRODUCT SUPPLIER: " + supplier);
    }
}

class ReportData {
    private int totalCount;
    private double totalValue;
    private double averageValue;

    public ReportData(int totalCount, double totalValue, double averageValue) {
        this.totalCount = totalCount;
        this.totalValue = totalValue;
        this.averageValue = averageValue;
    }

    public int getTotalCount() { return totalCount; }
    public double getTotalValue() { return totalValue; }
    public double getAverageValue() { return averageValue; }
}

class ProductService {
    private ArrayList<Product> products = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void saveProduct() {
        System.out.println("\nCAPTURE A NEW PRODUCT");
        System.out.print("Enter the product code: ");
        String code = sc.nextLine();
        System.out.print("Enter the product name: ");
        String name = sc.nextLine();

        String category = "";
        boolean valid = false;
        while (!valid) {
            System.out.println("\nSelect the product category:");
            System.out.println("Desktop Computer - 1");
            System.out.println("Laptop - 2");
            System.out.println("Tablet - 3");
            System.out.println("Printer - 4");
            System.out.println("Gaming Console - 5");
            System.out.print("Product Category >> ");
            String choice = sc.nextLine();
            switch (choice) {
                case "1": category = "Desktop Computer"; valid = true; break;
                case "2": category = "Laptop"; valid = true; break;
                case "3": category = "Tablet"; valid = true; break;
                case "4": category = "Printer"; valid = true; break;
                case "5": category = "Gaming Console"; valid = true; break;
                default: System.out.println("Invalid category. Try again.");
            }
        }

        System.out.print("Indicate warranty (1 for 6 months, any other key for 2 years): ");
        String warrantyInput = sc.nextLine();
        String warranty = warrantyInput.equals("1") ? "6 months" : "2 years";

        System.out.print("Enter the price for " + name + " >> ");
        double price = Double.parseDouble(sc.nextLine());
        System.out.print("Enter the stock level for " + name + " >> ");
        int stock = Integer.parseInt(sc.nextLine());
        System.out.print("Enter the supplier for " + name + " >> ");
        String supplier = sc.nextLine();

        products.add(new Product(code, name, category, warranty, price, stock, supplier));
        System.out.println("Product details has been saved successfully!!!");
    }

    public void searchProduct() {
        System.out.print("\nPlease enter the product code to search: ");
        String code = sc.nextLine();
        boolean found = false;
        for (Product p : products) {
            if (p.getCode().equalsIgnoreCase(code)) {
                System.out.println("\nPRODUCT SEARCH RESULTS");
                p.display();
                found = true;
                break;
            }
        }
        if (!found) System.out.println("The product cannot be located. Invalid Product");
    }

    public void deleteProduct() {
        System.out.print("\nPlease enter the product code to delete: ");
        String code = sc.nextLine();
        int index = -1;
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getCode().equalsIgnoreCase(code)) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            System.out.println("Product not found.");
            return;
        }
        System.out.print("Confirm delete? (y/n): ");
        if (sc.nextLine().equalsIgnoreCase("y")) {
            products.remove(index);
            System.out.println("Product deleted successfully.");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    public void updateProduct() {
        System.out.print("\nPlease enter the product code to update: ");
        String code = sc.nextLine();
        Product target = null;
        for (Product p : products) {
            if (p.getCode().equalsIgnoreCase(code)) {
                target = p;
                break;
            }
        }
        if (target == null) {
            System.out.println("Product not found.");
            return;
        }

        System.out.print("Update warranty? (y/n): ");
        if (sc.nextLine().equalsIgnoreCase("y")) {
            System.out.print("New warranty (1 for 6 months, any other for 2 years): ");
            String w = sc.nextLine();
            target.setWarranty(w.equals("1") ? "6 months" : "2 years");
        }

        System.out.print("Update price? (y/n): ");
        if (sc.nextLine().equalsIgnoreCase("y")) {
            System.out.print("New price >> ");
            target.setPrice(Double.parseDouble(sc.nextLine()));
        }

        System.out.print("Update stock level? (y/n): ");
        if (sc.nextLine().equalsIgnoreCase("y")) {
            System.out.print("New stock level >> ");
            target.setStock(Integer.parseInt(sc.nextLine()));
        }

        System.out.println("Product details has been updated successfully!!!");
    }

    public void printReport() {
        System.out.println("\nPRODUCT REPORT");
        double total = 0;
        int count = products.size();
        for (int i = 0; i < count; i++) {
            Product p = products.get(i);
            System.out.println("PRODUCT " + (i+1));
            System.out.println("PRODUCT CODE > " + p.getCode());
            System.out.println("PRODUCT NAME > " + p.getName());
            System.out.println("PRODUCT CATEGORY > " + p.getCategory());
            System.out.println("PRODUCT WARRANTY > " + p.getWarranty());
            System.out.println("PRODUCT PRICE > " + p.getPrice());
            System.out.println("PRODUCT LEVEL > " + p.getStock());
            System.out.println("PRODUCT SUPPLIER > " + p.getSupplier());
            total += p.getPrice();
        }
        double avg = (count == 0) ? 0 : total / count;
        ReportData report = new ReportData(count, total, avg);
        System.out.println("TOTAL PRODUCT COUNT: " + report.getTotalCount());
        System.out.println("TOTAL PRODUCT VALUE: R " + report.getTotalValue());
        System.out.println("AVERAGE PRODUCT VALUE: R " + report.getAverageValue());
    }
}

public class ITProductManagerSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductService service = new ProductService();
        boolean exit = false;

        System.out.println("BRIGHT FUTURE TECHNOLOGIES APPLICATION");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        if (!sc.nextLine().equals("1")) {
            System.out.println("Exiting application...");
            System.exit(0);
        }

        while (!exit) {
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new product.");
            System.out.println("(2) Search for a product.");
            System.out.println("(3) Update a product.");
            System.out.println("(4) Delete a product.");
            System.out.println("(5) Print report.");
            System.out.println("(6) Exit Application.");
            System.out.print("Your choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1": service.saveProduct(); break;
                case "2": service.searchProduct(); break;
                case "3": service.updateProduct(); break;
                case "4": service.deleteProduct(); break;
                case "5": service.printReport(); break;
                case "6": System.out.println("Exiting..."); exit = true; break;
                default: System.out.println("Invalid option.");
            }

            if (!exit) {
                System.out.print("\nEnter (1) to launch menu or any other key to exit: ");
                if (!sc.nextLine().equals("1")) {
                    System.out.println("Exiting application...");
                    exit = true;
                }
            }
        }
        sc.close();
    }
}