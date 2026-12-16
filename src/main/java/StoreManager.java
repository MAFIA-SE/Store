import java.util.ArrayList;

public class StoreManager {

    // 1. Add new Product
    public static ArrayList<Product> addProduct(ArrayList<Product> products, Product newProduct) {
        if (newProduct == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }
        ArrayList<Product> base = (products == null) ? new ArrayList<>() : products;
        ArrayList<Product> updated = new ArrayList<>(base);
        updated.add(newProduct);
        return updated;
    }

    // 2. Get all Products
    public static void printAllProducts(ArrayList<Product> products) {
        if (products == null || products.isEmpty()) {
            System.out.println("No products found.");
            return;
        }
        for (Product product : products) {
            if (product != null) {
                System.out.println(product);
            }
        }
    }

    // 3. Get all Book
    public static void printAllBooks(ArrayList<Product> products) {
        if (products == null || products.isEmpty()) {
            System.out.println("No books found.");
            return;
        }
        boolean found = false;
        for (Product product : products) {
            if (product instanceof Book) {
                System.out.println(product);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found.");
        }
    }

    // 4. Get all Device
    public static void printAllDevices(ArrayList<Product> products) {
        if (products == null || products.isEmpty()) {
            System.out.println("No devices found.");
            return;
        }
        boolean found = false;
        for (Product product : products) {
            if (product instanceof Device) {
                System.out.println(product);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No devices found.");
        }
    }

    // 5. Delete product by ID
    public static ArrayList<Product> deleteProductById(ArrayList<Product> products, int targetId) {
        if (products == null || products.isEmpty()) {
            return new ArrayList<>();
        }

        boolean found = false;
        ArrayList<Product> updated = new ArrayList<>();

        for (Product product : products) {
            if (product == null) {
                continue;
            }
            if (product.getId() == targetId){
                found = true;
            }else {
                updated.add(product);
            }

        }
        if (!found) {
            throw new IllegalArgumentException("Product with ID " + targetId + " not found.");
        }
        return updated;
    }

    // 6. Delete products by IDs
    public static ArrayList<Product> deleteProductsByIds(ArrayList<Product> products, int[] targetIds) {
        if (products == null || products.isEmpty()) {
            return new ArrayList<>();
        }
        if (targetIds == null || targetIds.length == 0) {
            return new ArrayList<>(products);
        }

        ArrayList<Product> updated = new ArrayList<>();

        for (Product product : products) {
            if (product != null && !containsId(targetIds, product.getId())) {
                updated.add(product);
            }
        }
        return updated;
    }

    private static boolean containsId(int[] ids, int id) {
        for (int targetId : ids) {
            if (targetId == id) {
                return true;
            }
        }
        return false;
    }
}