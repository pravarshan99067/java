
class Customer {

    String name;
    int cartCount = 0;

    static int totalProducts = 0;

    Customer(String name) {
        this.name = name;
    }

    void addProducts(int products) {
        cartCount += products;
        totalProducts += products;
    }

    void displayCart() {
        System.out.println("Customer Name: " + name);
        System.out.println("Cart Products: " + cartCount);
        System.out.println();
    }

    static void displayTotalProducts() {
        System.out.println("Overall Products: " + totalProducts);
    }
}

public class ShoppingCart {
    public static void main(String[] args) {

        Customer c1 = new Customer("Arun");
        Customer c2 = new Customer("Bala");
        Customer c3 = new Customer("Charan");

        c1.addProducts(3);
        c2.addProducts(5);
        c3.addProducts(2);

        c1.displayCart();
        c2.displayCart();
        c3.displayCart();

        Customer.displayTotalProducts();
    }
}
