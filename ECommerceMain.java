public class ECommerceMain {

    public static void main(String[] args) {

        Customer c1 = new Customer(1, "Bulbul", "bulbul@gmail.com", "1234");
        c1.register();
        c1.login();

        Product p1 = new Product(101, "Laptop", 75000, 5);
        Product p2 = new Product(102, "Mouse", 1500, 10);

        ShoppingCart cart = new ShoppingCart();

        c1.addToCart(p1, cart);
        c1.addToCart(p2, cart);

        cart.viewCartItems();
        cart.calculateTotalPrice();

        c1.checkout();
    }
}
