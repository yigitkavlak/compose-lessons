# Dar ekranda bilet seçici · Çözüm

[← Ödeve dön](README.tr.md) · [English](solution.md)

[TicketSolution.kt](../../app/src/main/java/dev/lessons/compose/layout/TicketSolution.kt) · [07s ▶](../../.run/07s-TicketSolution.run.xml)

TicketSolution sayıyı rememberSaveable ile saklar, toplamı quantity × 12 olarak okur. TicketRow mevcut miktarı gösterir ve onQuantityChange ile yeni bir sayı önerir. Ebeveyn güncellenince sayı ve toplam aynı girdiyi kullanır. İki sınırda enabled koşulu kullanıcı eylemini kapatır. Başlıktaki weight kalan eni, maxLines ve ellipsis bu ene sığacak görünümü belirler. Toplamı ayrıca saklarsan bir yazmayı unutmak iki değerin ayrışmasına yeter.

## Emülatörde karşılaştır

Başlangıçta 1 ve 12 kredi, Less pasif. Üç artıştan sonra 4 ve 48 kredi, More pasif. Cihazı döndür, 4 korunmalı. Bir azaltınca 3 ve 36 kredi görünmeli. Dar önizlemede uzun başlık kısalırken iki düğme de okunabilmeli.

![Dört bilette toplam 48 kredi ve More düğmesi pasif.](../../screenshots/ticket-selector.png)

Dört bilette toplam 48 kredi ve More düğmesi pasif.
