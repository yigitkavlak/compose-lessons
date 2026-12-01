# Aranabilir favori kataloğu · Çözüm

[← Ödeve dön](README.tr.md) · [English](solution.md)

[CatalogWorkshop.kt](../../app/src/main/java/dev/lessons/compose/workshop/CatalogWorkshop.kt) · [09 ▶](../../.run/09-CatalogWorkshop.run.xml)

`CatalogWorkshop`, adı aranan metinle eşleşen ürünleri gösterir. Favori filtresi açıksa bu ürünler arasından yalnızca favorilerde olanları seçer. Sonuç listesinin boşalması kaynak kataloğu değiştirmez. `Row.toggleable` sayesinde satırdaki yazı ve kutu tek bir onay kutusu gibi davranır. Arayüz testleri aramanın büyük/küçük harfe duyarsız olduğunu ve kullanıcının boş sonuçtan çıkabildiğini denetler. Cihazı döndürmeyi ayrıca dene. Filtreyi kapattığında ürünler geri gelmiyorsa kaynak listeyi yanlışlıkla değiştirip değiştirmediğine bak.

## Emülatörde karşılaştır

Arama alanına **PEN** yazınca yalnızca **Pen** görünmeli. Hiçbir ürünle eşleşmeyen bir metin yazıp alanı temizlediğinde üç ürün de geri gelmeli. **Notebook** ürününü favorilere ekle, favori filtresini aç ve ürünü favorilerden çıkar. Boş liste mesajı görünmeli, filtre kullanılabilir durumda kalmalı. Filtreyi kapatınca üç ürün de geri gelmeli. Son olarak arama alanı doluyken ve bir ürün favorilerdeyken cihazı döndür. Hem metin hem de favori seçimi korunmalı.

![Son ürün favorilerden çıkarıldıktan sonra da filtre, boş liste mesajının üzerinde görünür.](../../screenshots/empty-catalog.png)

Son ürün favorilerden çıkarıldıktan sonra da filtre, boş liste mesajının üzerinde görünür.

## Kendi uygulamanı test et

Bir cihaz veya emülatör bağlıyken aşağıdaki komutu projenin ana klasöründe çalıştır. Başlangıç dosyasında arama ve favoriler henüz uygulanmadığı için testler başarısız olur. İki özelliği de eklediğinde her iki test de geçmeli.

```sh
./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.catalogTarget=practice
```

[CatalogWorkshopTest.kt](../../app/src/androidTest/java/dev/lessons/compose/CatalogWorkshopTest.kt)
