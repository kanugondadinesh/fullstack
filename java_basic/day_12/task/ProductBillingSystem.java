class Product {

    int productId;

    String name;

    double price;

    int quantity;

    Product(int id, String n, double p, int qty) {

        productId = id;

        name = n;

        price = p;

        quantity = qty;

    }

    void generateBill() {

        double total = price * quantity;

        double discount = 0;

        if (quantity >= 10) {

            discount = total * 0.20;

        } else if (quantity >= 5) {

            discount = total * 0.10;

        }

        double finalAmount = total - discount;

        System.out.println("ID: " + productId + " Name: " + name + " Price: " + price + " Qty: " + quantity + " Total: " + total + " Discount: " + discount + " Final Bill: " + finalAmount);

    }

}

public class ProductBillingSystem {

    public static void main(String[] args) {

        Product p1 = new Product(101, "Mouse", 500, 12);

        Product p2 = new Product(102, "Keyboard", 1000, 6);

        Product p3 = new Product(103, "USB Cable", 200, 2);

        p1.generateBill();

        p2.generateBill();

        p3.generateBill();

    }

}

