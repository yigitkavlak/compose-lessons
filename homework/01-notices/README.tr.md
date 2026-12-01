# İki teslimat kartı

[Ödevler](../README.tr.md) · [English](README.md)

Ders arkadaşın aynı ekran için iki kart çizdi. İkisinde de başlık üstte; ilkinde teslim noktası, ikincisinde gün ve hatırlatma var. Kartın nasıl göründüğünü tek yerde değiştirebilmek istiyorsun.

## Başlamadan önce

[00](../../notes/tr/01-foundations.md#lesson-00) → [02a](../../notes/tr/01-foundations.md#lesson-02a) → [02b](../../notes/tr/01-foundations.md#lesson-02b)

## Kendi sürümünü yaz

[NoticePractice.kt](../../app/src/main/java/dev/lessons/compose/foundations/NoticePractice.kt) · [02p ▶](../../.run/02p-NoticePractice.run.xml)

02p'yi çalıştır ve dört metnin sırasını kaydet. NoticePractice.kt içinde başlık ve içerik alan bir Notice oluştur. İlk çağrıda Desk 4, ikinci çağrıda Friday ve Bring your ticket göster. Başlık düzenini yalnızca Notice içinde belirle.

## Kabul ölçütleri

İki kartın başlıkları Pickup ve Delivery olmalı. Her kartta başlık gövdeden önce görünmeli. İkinci gövde iki satırdan oluşmalı. Sadece Delivery çağrısındaki hatırlatmayı değiştirince Pickup aynı kalmalı.

<details>
<summary>İpucu</summary>

Önce title: String ile tek kart yaz. Sonra metin sayısını değiştirebilmek için gövdeyi content: @Composable () -> Unit parametresine taşı. Parametreyi çocukların yerleşmesini istediğin yerde çağır.

</details>

[Çözüm ve emülatör çıktısı →](solution.tr.md)
