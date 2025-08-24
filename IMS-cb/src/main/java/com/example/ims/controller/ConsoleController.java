package com.example.ims.controller;

import com.example.ims.model.Product;
import com.example.ims.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class ConsoleController {

    @Autowired
    private ProductService productService;

    public void start() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Inventory Management Menu ---");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product");
            System.out.println("3. Adjust Stock");
            System.out.println("4. Search Product");
            System.out.println("5. View All Products");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addProduct(sc);
                case 2 -> updateProduct(sc);
                case 3 -> adjustStock(sc);
                case 4 -> searchProduct(sc);
                case 5 -> viewAll();
                case 0 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid option!");
            }
        }
    }

    private void addProduct(Scanner sc) {
        Product p = new Product();
        System.out.print("Name: ");
        p.setName(sc.nextLine());
        System.out.print("Description: ");
        p.setDescription(sc.nextLine());
        System.out.print("Price: ");
        p.setPrice(sc.nextDouble());
        System.out.print("Stock: ");
        p.setStock(sc.nextInt());
        productService.addProduct(p);
        System.out.println("Product added.");
    }

    private void updateProduct(Scanner sc) {
        System.out.print("Product ID to update: ");
        Long id = sc.nextLong();
        sc.nextLine();
        Product p = new Product();
        System.out.print("New Name: ");
        p.setName(sc.nextLine());
        System.out.print("New Description: ");
        p.setDescription(sc.nextLine());
        System.out.print("New Price: ");
        p.setPrice(sc.nextDouble());
        productService.updateProduct(id, p);
        System.out.println("Product updated.");
    }

    private void adjustStock(Scanner sc) {
        System.out.print("Product ID: ");
        Long id = sc.nextLong();
        System.out.print("New Stock: ");
        int stock = sc.nextInt();
        productService.adjustStock(id, stock);
        System.out.println("Stock updated.");
    }

    private void searchProduct(Scanner sc) {
        System.out.print("Enter product name to search: ");
        String name = sc.nextLine();
        List<Product> results = productService.searchByName(name);
        results.forEach(p -> System.out.println(p.getId() + ": " + p.getName() + " | Stock: " + p.getStock()));
    }

    private void viewAll() {
        List<Product> all = productService.getAllProducts();
        all.forEach(p -> System.out.println(p.getId() + ": " + p.getName() + " - $" + p.getPrice()));
    }
}
