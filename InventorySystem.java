package internship;

import java.io.*;
import java.util.*;

public class InventorySystem {

    private static HashMap<Integer, Product> inventory = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);
    private static final String FILE_NAME = "inventory.dat";

    public static void main(String[] args) {

        loadFromFile();

        while (true) {
            System.out.println("\n===== Inventory Menu =====");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product");
            System.out.println("3. Delete Product");
            System.out.println("4. View Products");
            System.out.println("5. Inventory Summary");
            System.out.println("6. Exit");

            try {
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1 -> addProduct();
                    case 2 -> updateProduct();
                    case 3 -> deleteProduct();
                    case 4 -> viewProducts();
                    case 5 -> inventorySummary();
                    case 6 -> {
                        saveToFile();
                        System.out.println("Data saved. Exiting...");
                        return;
                    }
                    default -> System.out.println("Invalid choice!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter valid input!");
                sc.nextLine();
            }
        }
    }

   
    private static void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (inventory.containsKey(id)) {
            System.out.println("Product ID already exists!");
            return;
        }

        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        inventory.put(id, new Product(id, name, qty, price));
        System.out.println("Product added successfully!");
    }

   
    private static void updateProduct() {
        System.out.print("Enter Product ID to update: ");
        int id = sc.nextInt();

        Product p = inventory.get(id);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        sc.nextLine();
        System.out.print("Enter New Name: ");
        p.setName(sc.nextLine());

        System.out.print("Enter New Quantity: ");
        p.setQuantity(sc.nextInt());

        System.out.print("Enter New Price: ");
        p.setPrice(sc.nextDouble());

        System.out.println("Product updated!");
    }

   
    private static void deleteProduct() {
        System.out.print("Enter Product ID to delete: ");
        int id = sc.nextInt();

        if (inventory.remove(id) != null) {
            System.out.println("Product deleted!");
        } else {
            System.out.println("Product not found!");
        }
    }

    
    private static void viewProducts() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty!");
            return;
        }

        System.out.println("\nID | Name | Quantity | Price");
        for (Product p : inventory.values()) {
            p.display();
        }
    }

    
    private static void inventorySummary() {
        int totalQty = 0;
        double totalValue = 0;

        for (Product p : inventory.values()) {
            totalQty += p.getQuantity();
            totalValue += p.getQuantity() * p.getPrice();
        }

        System.out.println("Total Products: " + inventory.size());
        System.out.println("Total Quantity: " + totalQty);
        System.out.println("Total Inventory Value: " + totalValue);
    }

    
    private static void saveToFile() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            oos.writeObject(inventory);

        } catch (IOException e) {
            System.out.println("Error saving file!");
        }
    }

   
    private static void loadFromFile() {
        File file = new File(FILE_NAME);

        if (!file.exists()) return;

        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            inventory = (HashMap<Integer, Product>) ois.readObject();

        } catch (Exception e) {
            System.out.println("Error loading file!");
        }
    }
}
