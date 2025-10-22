# 🚎✈️ Java Swing Rezervasyon Sistemi Mimarisi

Bu repo, İleri Nesne Yönelimli Programlama (AOOP) dersi kapsamında geliştirilmiş, otobüs ve uçak seferleri için tasarlanmış bir rezervasyon sisteminin temel *Factory*, *Strategy* ve *Observer* desenlerini içeren güçlü bir backend mimarisini sunmaktadır.

Uygulama, temel olarak öğrenci projelerinin odak noktası olan **bakım kolaylığı**, **esneklik** ve **gevşek bağlılık (loose coupling)** prensipleri üzerine kurulmuştur.

---

## ✨ Proje Özellikleri (Model ve İşlevsellik)

Projenin desteklediği temel işlevsellik ve veri yapıları:

* **İkili Kullanıcı Rolü:** Sistemi kullananları `Admin` (Yönetici) ve `Passenger` (Yolcu) olarak ayırır.
* **Seyahat Verisi (`Travel`):** Uçuş veya otobüs seferlerinin temel bilgilerini (kalkış, varış, saat, fiyat) tutar.
* **Dinamik Koltuk Düzeni Tipleri:**
    * Otobüsler için: `"2+1"` ve `"2+2"` düzenleri.
    * Uçaklar için: **Business, Premium, Economy** sınıfları için farklı koltuk numarası aralıkları.
* **UI Tutarlılığı:** Tüm arayüz renkleri (`COLOR_MAN`, `COLOR_WOMAN`, `COLOR_BUSINESS`, vb.) merkezi bir `Helper` sınıfı üzerinden yönetilir.

---

## 🏗️ Kullanılan Temel Tasarım Desenleri

Bu projenin en güçlü yönü, kullanılan tasarım desenleridir. Her bir desen, belirli bir mimari sorunu çözmek için uygulanmıştır.

### 1. 🏭 Factory (Fabrika) Deseni

Nesne oluşturma sorumluluğunu merkezileştirir ve somut sınıfların örneklendirilmesini (instantiation) istemci kodundan gizler.

| Sınıf | Sorumluluk |
| :--- | :--- |
| `UserFactory` | Giriş veya kayıt sırasında kullanıcının rolüne göre (`"ADMIN"` veya `"PASSENGER"`) doğru `User` nesnesini oluşturur. |
| `StrategyFactory` | Ulaşım aracı tipine (`"2+1"` otobüs) veya koltuk numarasına (Uçak sınıfı) göre uygun fiyatlandırma stratejisi (`PricingStrategy`) nesnesini oluşturur. |

### 2. 🧩 Strategy (Strateji) Deseni

Farklı fiyatlandırma algoritmalarını soyutlar ve çalışma zamanında bu algoritmaların değiştirilebilir olmasını sağlar.

| Bileşen | Amaç |
| :--- | :--- |
| `PricingStrategy` (Arayüz) | Tüm fiyatlandırma sınıfları için ortak sözleşmeyi (`calculatePrice`) tanımlar. |
| **Somut Stratejiler** | Otobüs için `BusTwoPlusOneStrategy` (tekli koltuk farkı ekler) ve uçak için `PlaneBusinessStrategy` (taban fiyatı çarpma) gibi benzersiz kuralları uygular. |

### 3. 🔔 Observer (Gözlemci) Deseni

Sistemdeki olaylara (event) gevşek bağlı bir şekilde tepki verilmesini sağlayan bir abonelik mekanizması oluşturur.

| Bileşen | İşlevi |
| :--- | :--- |
| `*Observable` Sınıfları | Olayın kaynağıdır (Örn: `PurchaseObservable`). Kayıtlı tüm gözlemcileri olayın gerçekleştiği hakkında bilgilendirir. |
| `*Logger` Sınıfları | Somut gözlemcilerdir (Örn: `PurchaseLogger`, `SeatLogger`). Gözlemlenen olay gerçekleştiğinde (bilet satın alındığında veya koltuk rezerve edildiğinde) bildirim alır ve konsola loglama yaparak tepki verir. |

---

## 📂 Proje Yapısı

Proje, her biri belirli bir mimari rolü üstlenen paketlere ayrılmıştır:
