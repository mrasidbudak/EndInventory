package com.endinventory.model;

public class Electronic extends Product {
    private String brand;
    private int warrantyMonths;

    public Electronic(String id, String name, double basePrice, int stockQuantity, String brand, int warrantyMonths) {
        super(id, name, basePrice, stockQuantity);
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public double calculateTax() {
        return getBasePrice() * 0.20;
    }

    @Override
    public String getCategoryDetails() {
        return String.format("Kategori: Elektronik | Marka: %s | Garanti: %d Ay", brand, warrantyMonths);
    }

    public String getBrand() { return brand; }
    public int getWarrantyMonths() { return warrantyMonths; }
}
