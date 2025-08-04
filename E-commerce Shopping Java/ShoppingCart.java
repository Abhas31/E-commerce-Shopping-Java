
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {

    private List<CartItem> items = new ArrayList<>();

    public void addProduct(Product product, int quantity) {
        for (CartItem item : items) {
            if (item.getProduct().getId() == product.getId()) {
                System.out.println("Product already in cart.");
                return;
            }
        }
        items.add(new CartItem(product, quantity));
        System.out.println("Added to cart!");
    }

    public void viewCart() {
        if (items.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }
        double total = 0;
        for (CartItem item : items) {
            item.display();
            total += item.getTotalPrice();
        }
        System.out.println("Total: Rs" + total);
    }

    public void checkout() {
        if (items.isEmpty()) {
            System.out.println("Cart is empty. Nothing to checkout.");
            return;
        }
        viewCart();
        System.out.println("Checkout successful! Thank you for shopping.");
        items.clear();
    }
}
