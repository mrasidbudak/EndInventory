package com.endinventory.service;

import com.endinventory.exception.InvalidProductException;
import com.endinventory.exception.OutOfStockException;
import com.endinventory.model.Product;
import com.endinventory.repository.FileRepository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class InventoryService {
    private final Map<String, Product> inventory = new LinkedHashMap<>();
    private final FileRepository repository;

    public InventoryService(String storageFilePath) {
        this.repository = new FileRepository(storageFilePath);
        for (Product p : repository.loadAll()) {
            inventory.put(p.getId(), p);
        }
    }

    public void addProduct(Product product) {
        if (inventory.containsKey(product.getId())) {
            throw new InvalidProductException("Bu ID ile kayıtlı bir ürün zaten var: " + product.getId());
        }
        inventory.put(product.getId(), product);
        saveChanges();
    }

    public Product getProductById(String id) {
        Product product = inventory.get(id);
        if (product == null) {
            throw new InvalidProductException("Ürün bulunamadı! ID: " + id);
        }
        return product;
    }

    public void sellProduct(String id, int quantity) throws OutOfStockException {
        Product product = getProductById(id);
        product.reduceStock(quantity);
        saveChanges();
    }

    public void applyCampaignDiscount(String id, double discountPercentage) {
        Product product = getProductById(id);
        product.applyDiscount(discountPercentage);
        saveChanges();
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(inventory.values());
    }

    public double calculateTotalInventoryValue() {
        return inventory.values().stream()
                .mapToDouble(p -> p.getPriceWithTax() * p.getStockQuantity())
                .sum();
    }

    public boolean isEmpty() {
        return inventory.isEmpty();
    }

    private void saveChanges() {
        repository.saveAll(getAllProducts());
    }
}