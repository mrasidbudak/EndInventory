package com.endinventory;

import com.endinventory.exception.InvalidProductException;
import com.endinventory.exception.OutOfStockException;
import com.endinventory.model.Book;
import com.endinventory.model.Electronic;
import com.endinventory.model.Product;
import com.endinventory.service.InventoryService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InventoryService service = new InventoryService("inventory_data.csv");
        Scanner scanner = new Scanner(System.in);

        // Dosya boşsa (ilk çalıştırmada) örnek başlangıç verilerini ekle
        if (service.isEmpty()) {
            service.addProduct(new Electronic("ELK-101", "MacBook Pro 14", 85000.0, 5, "Apple", 24));
            service.addProduct(new Electronic("ELK-102", "Mekanik Klavye", 2500.0, 12, "Keychron", 12));
            service.addProduct(new Book("KTP-201", "Clean Code", 650.0, 20, "Robert C. Martin", "978-0132350884"));
        }

        boolean running = true;
        System.out.println("=== EndInventory OOP Yönetim Sistemine Hoş Geldiniz ===");

        while (running) {
            System.out.println("\n1. Tüm Ürünleri Listele");
            System.out.println("2. Yeni Elektronik Ürün Ekle");
            System.out.println("3. Yeni Kitap Ekle");
            System.out.println("4. Ürün Satışı Yap (Stok Düş)");
            System.out.println("5. Ürüne İndirim Uygula");
            System.out.println("6. Toplam Envanter Değerini Göster");
            System.out.println("0. Çıkış");
            System.out.print("Seçiminiz: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        System.out.println("\n--- Güncel Envanter Listesi ---");
                        for (Product p : service.getAllProducts()) {
                            System.out.println(p);
                        }
                        break;

                    case "2":
                        System.out.print("Ürün ID (örn: ELK-103): ");
                        String eId = scanner.nextLine();
                        System.out.print("Ürün Adı: ");
                        String eName = scanner.nextLine();
                        System.out.print("Taban Fiyat (TL): ");
                        double ePrice = Double.parseDouble(scanner.nextLine());
                        System.out.print("Stok Adedi: ");
                        int eStock = Integer.parseInt(scanner.nextLine());
                        System.out.print("Marka: ");
                        String brand = scanner.nextLine();
                        System.out.print("Garanti Süresi (Ay): ");
                        int warranty = Integer.parseInt(scanner.nextLine());

                        service.addProduct(new Electronic(eId, eName, ePrice, eStock, brand, warranty));
                        System.out.println("Elektronik ürün başarıyla eklendi.");
                        break;

                    case "3":
                        System.out.print("Kitap ID (örn: KTP-202): ");
                        String bId = scanner.nextLine();
                        System.out.print("Kitap Adı: ");
                        String bName = scanner.nextLine();
                        System.out.print("Fiyat (TL): ");
                        double bPrice = Double.parseDouble(scanner.nextLine());
                        System.out.print("Stok Adedi: ");
                        int bStock = Integer.parseInt(scanner.nextLine());
                        System.out.print("Yazar: ");
                        String author = scanner.nextLine();
                        System.out.print("ISBN: ");
                        String isbn = scanner.nextLine();

                        service.addProduct(new Book(bId, bName, bPrice, bStock, author, isbn));
                        System.out.println("Kitap başarıyla eklendi.");
                        break;

                    case "4":
                        System.out.print("Satılacak Ürün ID: ");
                        String sellId = scanner.nextLine();
                        System.out.print("Satış Adedi: ");
                        int qty = Integer.parseInt(scanner.nextLine());

                        service.sellProduct(sellId, qty);
                        System.out.println("Satış tamamlandı, stok güncellendi.");
                        break;

                    case "5":
                        System.out.print("İndirim Uygulanacak Ürün ID: ");
                        String discId = scanner.nextLine();
                        System.out.print("İndirim Yüzdesi (örn: 15): ");
                        double percent = Double.parseDouble(scanner.nextLine());

                        service.applyCampaignDiscount(discId, percent);
                        System.out.println("İndirim uygulandı.");
                        break;

                    case "6":
                        System.out.printf("Toplam Envanter Değeri (KDV Dahil): %.2f TL%n",
                                service.calculateTotalInventoryValue());
                        break;

                    case "0":
                        running = false;
                        System.out.println("Sistemden çıkılıyor...");
                        break;

                    default:
                        System.out.println("Geçersiz seçim, tekrar deneyin.");
                }
            } catch (OutOfStockException | InvalidProductException e) {
                System.out.println("[HATA]: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("[HATA]: Lütfen geçerli bir sayısal değer girin.");
            }
        }
        scanner.close();
    }
}