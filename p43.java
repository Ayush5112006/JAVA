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

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void reduceQuantity(int amount) {
        this.quantity -= amount;
    }
}

class Inventory {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product p) {
        products.add(p);
    }

    public void purchaseProduct(int productId, int quantityToPurchase) throws ProductNotFoundException {
        Product found = null;
        for (Product p : products) {
            if (p.getId() == productId) {
                found = p;
                break;
            }
        }
        if (found == null) {
            throw new ProductNotFoundException("Product with ID " + productId + " not found!");
        }
        if (quantityToPurchase > found.getQuantity()) {
            throw new InsufficientStockException("Not enough stock! Available: " 
                                                 + found.getQuantity() 
                                                 + ", Requested: " + quantityToPurchase);
        }
        found.reduceQuantity(quantityToPurchase);
        System.out.println("Purchased " + quantityToPurchase + " of " + found.getName() 
                           + ". Remaining stock: " + found.getQuantity());
    }
}

public class p43 {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        inventory.addProduct(new Product(1, "Laptop", 5));
        inventory.addProduct(new Product(2, "Phone", 10));
        inventory.addProduct(new Product(3, "Headphones", 15));

        try {
            inventory.purchaseProduct(2, 3);
            inventory.purchaseProduct(99, 1);
        } catch (ProductNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            inventory.purchaseProduct(1, 10);
        } catch (ProductNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InsufficientStockException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Program finished safely.");
    }
}
