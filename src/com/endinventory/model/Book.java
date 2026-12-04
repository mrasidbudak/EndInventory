package com.endinventory.model;

public class Book extends Product {
    private String author;
    private String isbn;

    public Book(String id, String name, double basePrice, int stockQuantity, String author, String isbn) {
        super(id, name, basePrice, stockQuantity);
        this.author = author;
        this.isbn = isbn;
    }

    @Override
    public double calculateTax() {
        return 0.0;
    }

    @Override
    public String getCategoryDetails() {
        return String.format("Kategori: Kitap | Yazar: %s | ISBN: %s", author, isbn);
    }

    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
}