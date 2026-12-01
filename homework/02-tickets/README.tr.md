# Dar ekranda bilet seçici

[Ödevler](../README.tr.md) · [English](README.md)

Bir müze bileti 12 kredi. Kullanıcı 1–4 bilet seçebilsin. Uzun etkinlik adı, miktar düğmelerinin ekrandan taşmasına yol açmasın. Ekran döndüğünde seçim korunsun.

## Başlamadan önce

[06a](../../notes/tr/03-state.md#lesson-06a) → [06b](../../notes/tr/03-state.md#lesson-06b) → [07c](../../notes/tr/04-layout.md#lesson-07c) → [07d](../../notes/tr/04-layout.md#lesson-07d)

## Kendi sürümünü yaz

[TicketPractice.kt](../../app/src/main/java/dev/lessons/compose/layout/TicketPractice.kt) · [07p ▶](../../.run/07p-TicketPractice.run.xml)

07p içindeki statik satırla başla. Ebeveyne kaydedilebilir bir miktar ekle. Alt satıra miktarı ve değişiklik callback'ini geçir. Less ve More ekle, toplamı altta göster. Preview genişliğini 280 dp yapıp kontrol et.

## Kabul ölçütleri

Başlangıçta 1 ve 12 kredi, Less pasif. Üç artıştan sonra 4 ve 48 kredi, More pasif. Cihazı döndür, 4 korunmalı. Bir azaltınca 3 ve 36 kredi görünmeli. Dar önizlemede uzun başlık kısalırken iki düğme de okunabilmeli.

<details>
<summary>İpucu</summary>

Önce iki düğmeyi de aynı sahibin quantity alanına bağla. Sonra Row içinde sadece başlığa weight(1f) ver. Hangi çocukların genişliği ölçüldükten sonra başlığa alan kaldığını çiz.

</details>

[Çözüm ve emülatör çıktısı →](solution.tr.md)
