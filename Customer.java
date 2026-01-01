public class Customer {

    private int customerId;
    private String name;
    private String email;
    private String password;

    public Customer(int customerId, String name, String email, String password) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public void register() {
        System.out.println("Customer registered: " + name);
    }

    public void login() {
        System.out.println("Customer logged in: " + email);
    }

    public void viewProducts() {
        System.out.println("Viewing available products...");
    }

    public void addToCart(Product product, ShoppingCart cart) {
        cart.addProduct(product);
    }

    public void checkout() {
        System.out.println("Checkout completed.");
    }
}
