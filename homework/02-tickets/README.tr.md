# Dar ekranda bilet seçici

[Ödevler](../README.tr.md) · [English](README.md)

Bir müze bileti 12 kredi. Kullanıcı bir ile dört arasında bilet seçebilmeli. Etkinliğin adı uzun olsa bile iki düğme de ekrana sığmalı. Kullanıcı cihazı döndürdüğünde seçtiği bilet sayısı korunmalı.

## Başlamadan önce

[06a](../../notes/tr/03-state.md#lesson-06a) → [06b](../../notes/tr/03-state.md#lesson-06b) → [07c](../../notes/tr/04-layout.md#lesson-07c) → [07d](../../notes/tr/04-layout.md#lesson-07d)

## Kendi sürümünü yaz

[TicketPractice.kt](../../app/src/main/java/dev/lessons/compose/layout/TicketPractice.kt) · [07p ▶](../../.run/07p-TicketPractice.run.xml)

07p dersindeki satırla başla. Bilet sayısını üst bileşende sakla. Satıra hem güncel sayıyı hem de sayı değiştiğinde çağrılacak fonksiyonu ver. **Less** ve **More** düğmelerini ekle, toplam tutarı satırın altında göster. Önizlemeyi 280 dp genişlikte kontrol et.

## Kabul ölçütleri

Başlangıçta bir bilet ve 12 kredi görünmeli. **Less** düğmesi devre dışı olmalı. **More** düğmesine üç kez basınca dört bilet ve 48 kredi görünmeli, **More** devre dışı kalmalı. Cihazı döndürdüğünde dört bilet hâlâ seçili olmalı. **Less** düğmesine bir kez basınca toplam 36 krediye düşmeli. Dar önizlemede başlık kısalsa da iki düğmenin yazısı okunabilmeli.

<details>
<summary>İpucu</summary>

İki düğmenin de üst bileşendeki `quantity` değerini değiştirmesini sağla. `Row` içinde yalnızca başlığa `weight(1f)` ver. Başlığa kalan alanı bulmak için önce hangi öğelerin ölçülmesi gerektiğini çiz.

</details>

[Çözüm ve emülatör çıktısı →](solution.tr.md)
