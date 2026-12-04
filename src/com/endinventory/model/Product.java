package com.endinventory.model;

import com.endinventory.exception.InvalidProductException;
import com.endinventory.exception.OutOfStockException;
import com.endinventory.interfaces.Discountable;
import com.endinventory.interfaces.Taxable;


 
public abstract class Product implements Taxable, Discountable {
    private String id;
    private String name;
    private double basePrice;
    private int stockQuantity;

    public Product(String id, String name, double basePrice, int stockQuantity) {
        if (basePrice < 0 || stockQuantity < 0) {
            throw new InvalidProductException("Fiyat veya stok miktarı negatif olamaz!");
        }
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
        this.stockQuantity = stockQuantity;
    }

    // Alt sınıfların (Electronic, Book vb.) kendi kategorisine göre ezmesi (Override) gereken soyut metot
    public abstract String getCategoryDetails();

    public void reduceStock(int amount) throws OutOfStockException {
        if (amount <= 0) {
            throw new InvalidProductException("Düşülecek stok miktarı 0'dan büyük olmalıdır.");
        }
        if (amount > this.stockQuantity) {
            throw new OutOfStockException(this.name + " ürünü için yetersiz stok! Mevcut: " + this.stockQuantity);
        }
        this.stockQuantity -= amount;
    }

    public void addStock(int amount) {
        if (amount <= 0) {
            throw new InvalidProductException("Eklenecek stok miktarı 0'dan büyük olmalıdır.");
        }
        this.stockQuantity += amount;
    }

    @Override
    public void applyDiscount(double percentage) {
        if (percentage < 0 || percentage > 100) {
            throw new InvalidProductException("İndirim oranı 0 ile 100 arasında olmalıdır.");
        }
        this.basePrice -= this.basePrice * (percentage / 100.0);
    }

    @Override
    public double getPriceWithTax() {
        return this.basePrice + calculateTax();
    }

    // Getter & Setter Metotları (Encapsulation)
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }
    public int getStockQuantity() { return stockQuantity; }

    @Override
    public String toString() {
        return String.format("[%s] %s | Taban Fiyat: %.2f TL | KDV Dahil: %.2f TL | Stok: %d | %s",
                id, name, basePrice, getPriceWithTax(), stockQuantity, getCategoryDetails());
    }
}

