import java.util.ArrayList;

public class ShoppingCart {

    private ArrayList<Product> cartItems;
    private double totalPrice;

    public ShoppingCart() {
        cartItems = new ArrayList<>();
        totalPrice = 0;
    }

    public void addProduct(Product product) {
        cartItems.add(product);
        totalPrice += product.getPrice();
        System.out.println("Added to cart: " + product.getDetails());
    }

    public void removeProduct(Product product) {
        cartItems.remove(product);
        totalPrice -= product.getPrice();
        System.out.println("Removed from cart: " + product.getDetails());
    }

    public void calculateTotalPrice() {
        System.out.println("Total Price: Rs." + totalPrice);
    }

    public void viewCartItems() {
        System.out.println("Cart Items:");
        for (Product p : cartItems) {
            System.out.println(p.getDetails());
        }
    }
}
