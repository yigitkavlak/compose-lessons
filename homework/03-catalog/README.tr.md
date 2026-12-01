# Aranabilir favori kataloğu

[Ödevler](../README.tr.md) · [English](README.md)

Katalog arama, favoriye ekleme ve yalnızca favorileri gösterme özelliklerine sahip olacak. En zor durum son favorinin silinmesi: boş liste gösterilse de kullanıcı filtreyi kapatabilmeli.

## Başlamadan önce

[05](../../notes/tr/02-composition.md#lesson-05) → [06b](../../notes/tr/03-state.md#lesson-06b) → [08b](../../notes/tr/05-lists.md#lesson-08b) → [08c](../../notes/tr/05-lists.md#lesson-08c)

## Kendi sürümünü yaz

[CatalogPractice.kt](../../app/src/main/java/dev/lessons/compose/workshop/CatalogPractice.kt) · [09p ▶](../../.run/09p-CatalogPractice.run.xml)

09p'de üç ürünle başla. Ürünlere sabit kimlik ver. Sorguyu, favori kimliklerini ve filtreyi ekranın üstünde sakla. Önce aramayı, sonra favori seçimini, en son boş görünümü ekle. 09 çözümünü en sonda aç.

## Kabul ölçütleri

PEN araması yalnızca Pen gösterir. Bulunmayan bir sorguyu temizlemek üç ürünü geri getirir. Notebook'u favoriye al, filtrele ve son favoriyi kaldır: boş mesaj görünür, filtre çalışır. Filtreyi kapatınca üç ürün geri gelir. Dolu sorgu ve favori seçiliyken ekranı döndür, ikisinin de korunduğunu doğrula.

<details>
<summary>İpucu</summary>

Görünür listeyi üç girdiden türet. Filtre satırını visible.isEmpty() koşulunun dışına yerleştir. Favori eklerken mevcut diziyi yerinde değiştirmek yerine yeni değeri state alanına ata.

</details>

[Çözüm ve emülatör çıktısı →](solution.tr.md)
