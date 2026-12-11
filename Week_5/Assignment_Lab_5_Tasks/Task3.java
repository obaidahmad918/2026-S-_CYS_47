class Product {

    private String name;
    private int price;
    private int quantity;

    private static int totalProduct = 0;

    public Product() {
        name = "Unknown";
        price = 0;
        quantity = 0;
        counter();
    }

    public Product(String name, int price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        counter();
    }

    public void getData() {
        System.out.println("Name: " + name + ", Price: " + price + ", Quantity: " + quantity);
    }

    public static void counter() {
        totalProduct++;
    }

    public static int countProduct() {
        return totalProduct;
    }
}

public class Task3 {
    public static void main(String[] args) {
        Product p1 = new Product("Pen", 20, 50);
        Product p2 = new Product("Notebook", 150, 30);
        Product p3 = new Product("Bag", 1800, 5);
        Product p4 = new Product("Marker", 60, 25);
        Product p5 = new Product();

        p1.getData();
        p2.getData();
        p3.getData();
        p4.getData();
        p5.getData();

        System.out.println("Total products created: " + Product.countProduct());
    }
}