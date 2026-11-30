package atu.ie;

public class Main {
    public static void main(String[] args) {
        Book book = new Book("Java Programming", 45.00, "John Smith");
        Product product = new Book("Java Programming", 45.00, "John Smith");

        System.out.println(book.toString());
        System.out.println(product.toString());
        System.out.println(book.getAuthor());

        Product item = new Book("Java Programming", 45.00, "John Smith");
        System.out.println(item);

        item = new Software("Video Editor", 80.00, "Annual");
        System.out.println(item);
    }
}