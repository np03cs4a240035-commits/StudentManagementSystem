public class Product {

    private int productId;
    private String name;
    private double price;
    private int stockQuantity;

    public Product(int productId, String name, double price, int stockQuantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public String getDetails() {
        return "Product ID: " + productId +
               ", Name: " + name +
               ", Price: Rs." + price;
    }

    public boolean checkAvailability() {
        return stockQuantity > 0;
    }

    public double getPrice() {
        return price;
    }
}
