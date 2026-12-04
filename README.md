# EndInventory — Java OOP Envanter Yönetim Sistemi

**EndInventory**, Saf Java (Core Java 21) kullanılarak **Nesne Yönelimli Programlama (OOP)** prensipleri ve katmanlı mimari yaklaşımıyla geliştirilmiş konsol tabanlı bir stok ve envanter takip sistemidir.

## Kullanılan Mimari ve OOP Prensipleri

* **Soyutlama (Abstraction):** `Product` soyut sınıfı ile tüm ürünlerin ortak davranışları tanımlanmış, kategoriye özgü detaylar alt sınıflara bırakılmıştır.
* **Kalıtım ve Çok Biçimlilik (Inheritance & Polymorphism):** `Electronic` ve `Book` sınıfları `Product` sınıfından türetilmiş; vergi hesaplama (`calculateTax`) ve kategori detayları her ürün tipi için özelleştirilmiştir.
* **Arayüzler (Interfaces):** `Taxable` ve `Discountable` arayüzleri ile finansal yetenekler sözleşme altına alınmıştır.
* **Kapsülleme (Encapsulation):** Sınıf alanları `private` tutularak veri bütünlüğü kontrollü metotlar ve doğrulamalarla korunmuştur.
* **Özel Hata Yönetimi (Custom Exceptions):** İş kuralları ihlalleri için `OutOfStockException` (Checked) ve `InvalidProductException` (Unchecked) sınıfları tasarlanmıştır.
* **Katmanlı Yapı & Kalıcılık:** `model`, `interfaces`, `service`, `repository` ve `exception` paketleri ayrıştırılmış; veriler CSV tabanlı dosya sistemi (`FileRepository`) ile kalıcı hale getirilmiştir.

## Kurulum ve Çalıştırma

```bash
# Projeyi klonlayın
git clone [https://github.com/KULLANICI_ADIN/EndInventory.git](https://github.com/KULLANICI_ADIN/EndInventory.git)
cd EndInventory

# Derleyin ve çalıştırın (Java 17+ gerektirir)
javac -d bin src/com/endinventory/**/*.java src/com/endinventory/*.java
java -cp bin com.endinventory.Main