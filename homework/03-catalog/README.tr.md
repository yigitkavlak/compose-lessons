# Aranabilir favori kataloğu

[Ödevler](../README.tr.md) · [English](README.md)

Kullanıcının ürün arayabildiği, ürünleri favorilerine ekleyebildiği ve yalnızca favorilerini listeleyebildiği bir katalog oluştur. Özellikle son favoriyi çıkardığı anı düşün. Liste boşalsa bile kullanıcı filtreyi kapatıp tüm ürünlere geri dönebilmeli.

## Başlamadan önce

[05](../../notes/tr/02-composition.md#lesson-05) → [06b](../../notes/tr/03-state.md#lesson-06b) → [08b](../../notes/tr/05-lists.md#lesson-08b) → [08c](../../notes/tr/05-lists.md#lesson-08c)

## Kendi sürümünü yaz

[CatalogPractice.kt](../../app/src/main/java/dev/lessons/compose/workshop/CatalogPractice.kt) · [09p ▶](../../.run/09p-CatalogPractice.run.xml)

09p dersindeki üç ürünle başla. Her ürüne sabit bir kimlik ver. Arama metnini, favori ürünlerin kimliklerini ve filtre seçimini ekranı yöneten bileşende sakla. Önce aramayı, sonra favori seçimini ekle. Son olarak hiç sonuç kalmadığında ne gösterileceğini belirle. Kendi çözümünü denedikten sonra 09 dersini aç.

## Kabul ölçütleri

Arama alanına **PEN** yazınca yalnızca **Pen** görünmeli. Hiçbir ürünle eşleşmeyen bir metin yazıp alanı temizlediğinde üç ürün de geri gelmeli. **Notebook** ürününü favorilere ekle, favori filtresini aç ve ürünü favorilerden çıkar. Boş liste mesajı görünmeli, filtre kullanılabilir durumda kalmalı. Filtreyi kapatınca üç ürün de geri gelmeli. Son olarak arama alanı doluyken ve bir ürün favorilerdeyken cihazı döndür. Hem metin hem de favori seçimi korunmalı.

<details>
<summary>İpucu</summary>

Görünen listeyi arama metnine, favori kimliklerine ve filtre seçimine göre hesapla. Filtre satırını `visible.isEmpty()` koşulunun dışında tut. Favoriler değiştiğinde `favoriteIds` değişkenine yeni bir dizi ata.

</details>

[Çözüm ve emülatör çıktısı →](solution.tr.md)
