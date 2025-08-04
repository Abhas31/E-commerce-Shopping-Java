
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Product[] products = {
            new Product(1, "T-shirt", 499.00),
            new Product(2, "Jeans", 999.00),
            new Product(3, "Sneakers", 1999.00)
        };

        ShoppingCart cart = new ShoppingCart();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nWelcome to the Java E-Commerce Shop");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Available Products:");
                    for (Product p : products) {
                        p.display();
                    }
                    break;
                case 2:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    if (id >= 1 && id <= products.length) {
                        cart.addProduct(products[id - 1], qty);
                    } else {
                        System.out.println("Invalid Product ID.");
                    }
                    break;
                case 3:
                    cart.viewCart();
                    break;
                case 4:
                    cart.checkout();
                    break;
                case 5:
                    System.out.println("Thank you for visiting!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}
