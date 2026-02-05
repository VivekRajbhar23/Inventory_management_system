import java.util.*;

public class InventoryManagementSystem {

    static Map<Integer, Product> inventoryList = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("Inventory Management System");
            System.out.println("1 =  Add Product");
            System.out.println("2 =  Update Product Quantity");
            System.out.println("3 = Remove Product");
            System.out.println("4 =  View All Products");
            System.out.print("Choose an option: ");

           
            int option = sc.nextInt();

            switch (option) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    updateProductQuantity();
                    break;
                case 3:
                    removeProduct();
                    break;
                case 4:
                    viewProducts();
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    
    static void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (inventoryList.containsKey(id)) {
            System.out.println("Product already exists");
            return;
        }

        sc.nextLine();
        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        inventoryList.put(id, new Product(id, name, price, quantity));
        System.out.println("Product added");
    }

    static void updateProductQuantity() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        Product product = inventoryList.get(id);
        if (product == null) {
            System.out.println("Product not found");
            return;
        }

        System.out.print("Enter new quantity: ");
        product.quantity = sc.nextInt();
        System.out.println("Quantity updated successfully");
    }

    static void removeProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (inventoryList.remove(id) != null) {
            System.out.println("Product removed");
        } else {
            System.out.println("Product not found");
        }
    }

    static void viewProducts() {
        if (inventoryList.isEmpty()) {
            System.out.println("InventoryList is empty.");
            return;
        }

        for (Product p : inventoryList.values()) {
            System.out.println("Id: "+p.id + " Name: " + p.name + " Quantity: " + p.quantity + " Price:" + p.price);
        }
    }
}
