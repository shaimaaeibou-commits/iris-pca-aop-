# Iris Veri Seti Üzerinde PCA ve AOP Tabanlı İzleme / Performans Analizi

Bu proje, makine öğrenmesinde yaygın olarak kullanılan **Iris veri seti** üzerinde **Temel Bileşenler Analizi (Principal Component Analysis - PCA)** uygulanmasını ve bu sürecin **Aspect-Oriented Programming (AOP)** yaklaşımıyla izlenmesini, loglanmasını ve performans metriklerinin toplanmasını amaçlamaktadır.

## Proje Özeti ve Kapsam

Uygulama kapsamında gerçekleştirilen temel işlemler:
* **Veri Setinin Yüklenmesi ve Ön İşleme:** `iris.csv` dosyasından sayısal özelliklerin okunması, analiz öncesi hazırlanması ve veri setinin kapsamının (örnek sayısı, özellik sütunları ve hedef sınıflar) özetlenmesi.
* **PCA Analizi:** Çok boyutlu özellik uzayının temel bileşenlere (`PC1`, `PC2`) indirgenmesi ve açıklanan varyans oranlarının hesaplanması.
* **Sonuçların Görselleştirilmesi:** İndirgenen iki temel bileşen (`PC1` ve `PC2`) üzerinden sınıf dağılımlarının grafik olarak çizilmesi ve `iris_pca_sonuc.png` dosyasına kaydedilmesi.
* **AOP ile İzleme ve Analiz:**
  * Metod çağrılarının çalışma sürelerinin ölçülmesi
  * Girdi verisi doğrulama kontrollerinin yapılması
  * İşlem adımlarının loglanması
  * Hata yakalama ve yönetim mekanizmaları
  * Bellek ve çalışma süresi gibi performans metriklerinin toplanıp raporlanması

## Kullanılan Teknolojiler ve Kütüphaneler

* **Java** ve **Apache Maven**
* **Apache Commons Math 3** (PCA ve matris/istatistik hesaplamaları için)
* **JFreeChart** (PCA sonuç grafiğinin oluşturulması için)
* **AspectJ** (kesişen ilgi alanlarının/AOP kurallarının uygulanması için)

## Proje Yapısı

```text
iris-pca-aop/
├── pom.xml
├── iris_pca_sonuc.png
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── odev/
        │           ├── Main.java
        │           ├── IrisPCAProcessor.java
        │           ├── MonitoringAspect.java
        │           └── PerformanceMetric.java
        └── resources/
            └── iris.csv
