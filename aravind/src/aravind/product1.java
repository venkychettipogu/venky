package aravind;

import java.util.Scanner;

class Product {
    String name;
    int price;

    Product(String name, int price) {
        this.name = name;
        this.price = price;
    }

    void display() {
        System.out.println(name + " - ₹" + price);
    }
}

public class product1{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Product p1 = new Product("Laptop", 50000);
        Product p2 = new Product("Mobile", 20000);
        Product p3 = new Product("Headphones", 3000);

        System.out.println("Welcome to Flipkart!");
        System.out.println("Available Products:");

        p1.display();
        p2.display();
        p3.display();

        System.out.print("Enter product name to buy: ");
        String choice = sc.nextLine();

        if (choice.equalsIgnoreCase(p1.name)) {
            System.out.println("You bought " + p1.name);
        } else if (choice.equalsIgnoreCase(p2.name)) {
            System.out.println("You bought " + p2.name);
        } else if (choice.equalsIgnoreCase(p3.name)) {
            System.out.println("You bought " + p3.name);
        } else {
            System.out.println("Product not available!");
        }

        sc.close();
    }
}