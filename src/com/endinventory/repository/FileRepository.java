package com.endinventory.repository;

import com.endinventory.model.Book;
import com.endinventory.model.Electronic;
import com.endinventory.model.Product;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileRepository {
    private final String filePath;

    public FileRepository(String filePath) {
        this.filePath = filePath;
    }

    public void saveAll(List<Product> products) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Product p : products) {
                if (p instanceof Electronic e) {
                    writer.write(String.format("ELECTRONIC;%s;%s;%.2f;%d;%s;%d",
                            e.getId(), e.getName(), e.getBasePrice(), e.getStockQuantity(),
                            e.getBrand(), e.getWarrantyMonths()));
                } else if (p instanceof Book b) {
                    writer.write(String.format("BOOK;%s;%s;%.2f;%d;%s;%s",
                            b.getId(), b.getName(), b.getBasePrice(), b.getStockQuantity(),
                            b.getAuthor(), b.getIsbn()));
                }
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("[DOSYA HATASI]: Veriler kaydedilemedi -> " + e.getMessage());
        }
    }

    public List<Product> loadAll() {
        List<Product> products = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists()) {
            return products;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length < 7) continue;

                String type = parts[0];
                String id = parts[1];
                String name = parts[2];
                double price = Double.parseDouble(parts[3].replace(",", "."));
                int stock = Integer.parseInt(parts[4]);

                if ("ELECTRONIC".equals(type)) {
                    products.add(new Electronic(id, name, price, stock, parts[5], Integer.parseInt(parts[6])));
                } else if ("BOOK".equals(type)) {
                    products.add(new Book(id, name, price, stock, parts[5], parts[6]));
                }
            }
        } catch (Exception e) {
            System.out.println("[DOSYA HATASI]: Veriler okunurken hata oluştu -> " + e.getMessage());
        }
        return products;
    }
}