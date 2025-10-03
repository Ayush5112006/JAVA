import java.util.*;
interface Sellable {
    String getName();
    double getPrice();
    int getQuantity();
    void setQuantity(int qty);
}
class Electronics implements Sellable {
    private String name;
    private double price;
    private int quantity;

    Electronics(String name, double price, int quantity) {
        this.name = name; this.price = price; this.quantity = quantity;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int qty) { this.quantity = qty; }

    public String toString() {
        return "Electronics: " + name + " | Price: " + price + " | Qty: " + quantity;
    }
}
class Clothing implements Sellable {
    private String name;
    private double price;
    private int quantity;

    Clothing(String name, double price, int quantity) {
        this.name = name; this.price = price; this.quantity = quantity;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int qty) { this.quantity = qty; }

    public String toString() {
        return "Clothing: " + name + " | Price: " + price + " | Qty: " + quantity;
    }
}
class Groceries implements Sellable {
    private String name;
    private double price;
    private int quantity;

    Groceries(String name, double price, int quantity) {
        this.name = name; this.price = price; this.quantity = quantity;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int qty) { this.quantity = qty; }

    public String toString() {
        return "Groceries: " + name + " | Price: " + price + " | Qty: " + quantity;
    }
}
class InventoryItem<T extends Sellable> {
    private List<T> items = new ArrayList<>();
    public void addItem(T item) {
        items.add(item);
        System.out.println(item.getName() + " added successfully.");
    }
    public void updateItem(String name, int newQty) {
        for (T item : items) {
            if (item.getName().equalsIgnoreCase(name)) {
                item.setQuantity(newQty);
                System.out.println(name + " updated to qty: " + newQty);
                return;
            }
        }
        System.out.println(name + " not found!");
    }
    public void deleteItem(String name) {
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            T item = it.next();
            if (item.getName().equalsIgnoreCase(name)) {
                it.remove();
                System.out.println(name + " removed successfully.");
                return;
            }
        }
        System.out.println(name + " not found!");
    }

    public List<T> getItems() {
        return items;
    }

    public void displayItems() {
        if (items.isEmpty()) {
            System.out.println("No items found.");
        } else {
            for (T item : items) {
                System.out.println(item);
            }
        }
    }
}
class InventoryUtil {
    public static double calculateTotalValue(List<? extends Sellable> items) {
        double total = 0;
        for (Sellable item : items) {
            total += item.getPrice() * item.getQuantity();
        }
        return total;
    }
}

public class p74 {
    public static void main(String[] args) {
        InventoryItem<Electronics> electronicsInventory = new InventoryItem<>();
        InventoryItem<Clothing> clothingInventory = new InventoryItem<>();
        InventoryItem<Groceries> groceriesInventory = new InventoryItem<>();
        electronicsInventory.addItem(new Electronics("Laptop", 50000, 5));
        electronicsInventory.addItem(new Electronics("Mobile", 15000, 10));

        clothingInventory.addItem(new Clothing("Shirt", 800, 20));
        clothingInventory.addItem(new Clothing("Jeans", 1200, 15));

        groceriesInventory.addItem(new Groceries("Rice", 60, 50));
        groceriesInventory.addItem(new Groceries("Wheat", 40, 100));
        System.out.println("\n Electronics");
        electronicsInventory.displayItems();

        System.out.println("\n Clothing ");
        clothingInventory.displayItems();

        System.out.println("\n Groceries ");
        groceriesInventory.displayItems();

        electronicsInventory.updateItem("Laptop", 7);
        clothingInventory.deleteItem("Jeans");

        System.out.println("\nTotal Electronics Value: " +
            InventoryUtil.calculateTotalValue(electronicsInventory.getItems()));

        System.out.println("Total Clothing Value: " +
            InventoryUtil.calculateTotalValue(clothingInventory.getItems()));

        System.out.println("Total Groceries Value: " +
            InventoryUtil.calculateTotalValue(groceriesInventory.getItems()));
        System.out.println("\nNOTE: Cannot create generic arrays due to Type Erasure.");
        
        System.out.println("\n 24DCS139 Ayush Thummar");
    }
}
