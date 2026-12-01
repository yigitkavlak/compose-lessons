# Aranabilir favori kataloğu · Çözüm

[← Ödeve dön](README.tr.md) · [English](solution.md)

[CatalogWorkshop.kt](../../app/src/main/java/dev/lessons/compose/workshop/CatalogWorkshop.kt) · [09 ▶](../../.run/09-CatalogWorkshop.run.xml)

CatalogWorkshop önce adı sorguya uyanları ve gerekiyorsa favori olanları seçer. Boş sonuç kaynak kataloğu değiştirmez. Row.toggleable hem etiketin hem kutunun tek seçim denetimi olarak davranmasını sağlar. UI testleri büyük/küçük harf, boş arama sonucu, son favoriden kurtulma davranışlarını sınar. Döndürmeyi ayrıca cihazda dene. Filtre kapandığında liste hâlâ boşsa kaynak veriyi mi yoksa görünür sonucu mu değiştirdiğini incele.

## Emülatörde karşılaştır

PEN araması yalnızca Pen gösterir. Bulunmayan bir sorguyu temizlemek üç ürünü geri getirir. Notebook'u favoriye al, filtrele ve son favoriyi kaldır: boş mesaj görünür, filtre çalışır. Filtreyi kapatınca üç ürün geri gelir. Dolu sorgu ve favori seçiliyken ekranı döndür, ikisinin de korunduğunu doğrula.

![Son favori kaldırıldı. Boş mesajın üzerinde filtreye hâlâ erişilebiliyor.](../../screenshots/empty-catalog.png)

Son favori kaldırıldı. Boş mesajın üzerinde filtreye hâlâ erişilebiliyor.

## Kendi uygulamanı test et

Bağlı cihazla proje kökünden aşağıdaki komutu çalıştır. Başlangıç sürümü üzerinde testler önce başarısız olur. Hem arama hem son favori senaryosunu tamamladığında ikisi de geçmelidir.

```sh
./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.catalogTarget=practice
```

[CatalogWorkshopTest.kt](../../app/src/androidTest/java/dev/lessons/compose/CatalogWorkshopTest.kt)
