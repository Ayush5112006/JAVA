import java.util.*;

class ProductNotFoundException extends Exception {
    public ProductNotFoundException(String message) {
        super(message);
    }
}

class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String message) {
        super(message);
    }
}

class Product {
    private int id;
    private String name;
    private int quantity;

    public Product(int id, String name, int quantity) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }

    public void reduceQuantity(int qty) {
        this.quantity -= qty;
    }

    public void display() {
        System.out.println("ID: " + id + " | Name: " + name + " | Qty: " + quantity);
    }
}

class Inventory {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product p) {
        products.add(p);
    }

    public void listProducts() {
        for (Product p : products) {
            p.display();
        }
    }

    public void purchaseProduct(int productId, int qty) throws ProductNotFoundException {
        for (Product p : products) {
            if (p.getId() == productId) {
                if (qty > p.getQuantity()) {
                    throw new InsufficientStockException("Not enough stock for " + p.getName());
                }
                p.reduceQuantity(qty);
                System.out.println("Purchased " + qty + " of " + p.getName());
                return;
            }
        }
        throw new ProductNotFoundException("Product with ID " + productId + " not found.");
    }
}

public class p333 {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        inventory.addProduct(new Product(101, "Laptop", 5));
        inventory.addProduct(new Product(102, "Mouse", 10));
        inventory.addProduct(new Product(103, "Keyboard", 7));

        System.out.println("Available Products:");
        inventory.listProducts();
        try {
            inventory.purchaseProduct(102, 3);   
            inventory.purchaseProduct(105, 1);   
        } catch (ProductNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InsufficientStockException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            inventory.purchaseProduct(101, 10); 
        } catch (ProductNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InsufficientStockException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\nUpdated Inventory:");
        inventory.listProducts();

        System.out.println("24DCS139 Ayush Thummar");
    }
}
