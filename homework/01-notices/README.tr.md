# İki teslimat kartı

[Ödevler](../README.tr.md) · [English](README.md)

Aynı ekranda iki teslimat kartı göstereceksin. Her kartın üstünde bir başlık var. İlk kart teslim alma noktasını, ikincisi teslim gününü ve bir hatırlatmayı gösteriyor. Başlığın görünümünü tek yerde değiştirdiğinde iki kartta da aynı değişikliği görmek istiyorsun.

## Başlamadan önce

[00](../../notes/tr/01-foundations.md#lesson-00) → [02a](../../notes/tr/01-foundations.md#lesson-02a) → [02b](../../notes/tr/01-foundations.md#lesson-02b)

## Kendi sürümünü yaz

[NoticePractice.kt](../../app/src/main/java/dev/lessons/compose/foundations/NoticePractice.kt) · [02p ▶](../../.run/02p-NoticePractice.run.xml)

02p dersini çalıştır ve dört metnin hangi sırayla göründüğünü yaz. `NoticePractice.kt` dosyasında başlık ve içerik alan bir `Notice` fonksiyonu oluştur. İlk kartta **Desk 4**, ikinci kartta **Friday** ve **Bring your ticket** görünsün. Her iki kartın başlığını da `Notice` içinde biçimlendir.

## Kabul ölçütleri

İlk kartın başlığı **Pickup**, ikincininki **Delivery** olmalı. İçerik her kartta başlığın altında görünmeli. İkinci kartın içeriği iki satır olmalı. Yalnızca teslimat hatırlatmasını değiştirdiğinde ilk kart aynı kalmalı.

<details>
<summary>İpucu</summary>

Önce `title: String` parametresi alan bir kart yaz. Ardından `content: @Composable () -> Unit` parametresini ekle. Başlığın altına `content()` çağrısını koy. Böylece her kartın kaç satır göstereceğini kartı çağırırken seçebilirsin.

</details>

[Çözüm ve emülatör çıktısı →](solution.tr.md)
