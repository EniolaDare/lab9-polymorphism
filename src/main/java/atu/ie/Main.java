package atu.ie;

public class Main {
    public static void main(String[] args) {
        Product product = new Product("Notebook", 10.00);

        System.out.println(product);
        System.out.println(product.calculatePrice());

    }
}